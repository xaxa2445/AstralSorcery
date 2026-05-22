/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.perk.node.root;

import hellfirepvp.astralsorcery.common.data.research.PlayerProgress;
import hellfirepvp.astralsorcery.common.data.research.ResearchHelper;
import hellfirepvp.astralsorcery.common.data.research.ResearchManager;
import hellfirepvp.astralsorcery.common.event.AttributeEvent;

import hellfirepvp.astralsorcery.common.lib.PerkAttributeTypesAS;
import hellfirepvp.astralsorcery.common.perk.PerkAttributeHelper;
import hellfirepvp.astralsorcery.common.perk.node.RootPerk;
import hellfirepvp.astralsorcery.common.registry.RegistryConstellations;
import hellfirepvp.astralsorcery.common.registry.RegistryPerkAttributeTypes;
import hellfirepvp.astralsorcery.common.util.DiminishingMultiplier;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.level.BlockEvent; // Cambio de world a level
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.LogicalSide;

import javax.annotation.Nonnull;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RootEvorsio
 * Created by HellFirePvP
 * Date: 01.09.2019 / 10:46
 */
public class RootEvorsio extends RootPerk {

    public static final Config CONFIG = new Config("root.evorsio");

    public RootEvorsio(ResourceLocation name, float x, float y) {
        super(name, CONFIG, RegistryConstellations.EVORSIO.get(), x, y);
    }

    @Nonnull
    @Override
    protected DiminishingMultiplier createMultiplier() {
        return new DiminishingMultiplier(1_000, 0.1F, 0.005F, 0.15F);
    }

    @Override
    protected void attachListeners(LogicalSide side, IEventBus bus) {
        super.attachListeners(side, bus);

        bus.addListener(EventPriority.LOWEST, this::onBreak);
    }

    private void onBreak(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        LogicalSide side = this.getSide(player);

        if (!side.isServer()) {
            return;
        }

        PlayerProgress prog = ResearchHelper.getProgress(player, side);
        if (!prog.getPerkData().hasPerkEffect(this)) {
            return;
        }

        BlockState broken = event.getState();
        LevelAccessor world = event.getLevel();
        float gainedExp;
        try {
            gainedExp = broken.getDestroySpeed(world, event.getPos());
        } catch (Exception exc) {
            gainedExp = 0.5F;
        }
        if (gainedExp < 0) {
            return; //Unbreakable
        }

        gainedExp *= this.getExpMultiplier();
        gainedExp *= this.getDiminishingReturns(player);
        gainedExp *= PerkAttributeHelper.getOrCreateMap(player, side).getModifier(player, prog, RegistryPerkAttributeTypes.ATTR_TYPE_INC_PERK_EFFECT.get());
        gainedExp *= PerkAttributeHelper.getOrCreateMap(player, side).getModifier(player, prog, RegistryPerkAttributeTypes.ATTR_TYPE_INC_PERK_EXP.get());
        gainedExp = AttributeEvent.postProcessModded(player, RegistryPerkAttributeTypes.ATTR_TYPE_INC_PERK_EXP.get(), gainedExp);

        ResearchManager.modifyExp(player, gainedExp);
    }
}
