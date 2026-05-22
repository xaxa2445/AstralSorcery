/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.crystal.property;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import hellfirepvp.astralsorcery.common.constellation.IWeakConstellation;
import hellfirepvp.astralsorcery.common.crystal.CrystalProperty;
import hellfirepvp.astralsorcery.common.crystal.source.AttunedSourceInstance;
import hellfirepvp.astralsorcery.common.crystal.source.Crystal;
import hellfirepvp.astralsorcery.common.crystal.source.Ritual;
import hellfirepvp.astralsorcery.common.data.research.PlayerProgress;
import hellfirepvp.astralsorcery.common.data.research.ResearchProgression;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Supplier;

import static hellfirepvp.astralsorcery.common.registry.RegistryCrystalProperties.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PropertyConstellation
 * Created by HellFirePvP
 * Date: 02.02.2019 / 17:22
 */
public class PropertyConstellation extends CrystalProperty {

    private final Supplier<IConstellation> cst;

    public PropertyConstellation(String cstName, Supplier<? extends IConstellation> cst) {
        super(AstralSorcery.key("constellation." + cstName));
        this.cst = (Supplier<IConstellation>)cst;
        this.setRequiredResearch(ResearchProgression.ATTUNEMENT);

        this.addUsage(ctx -> (ctx.isSource(SOURCE_COLLECTOR_CRYSTAL) || ctx.isSource(SOURCE_TILE_COLLECTOR_CRYSTAL)) &&
                cst.get().equals(((AttunedSourceInstance) ctx.getSource()).getAttunedConstellation()));
        this.addModifier((value, originalValue, propertyLevel, context) -> {
            if (context.isSource(SOURCE_COLLECTOR_CRYSTAL) || context.isSource(SOURCE_TILE_COLLECTOR_CRYSTAL)) {
                Crystal crystal = context.getSource();
                if (crystal != null && cst.get().equals(crystal.getAttunedConstellation())) {
                    return value * (1.0 + (0.3 * propertyLevel));
                }
            }
            return value;
        });
        this.addUsage(ctx -> (ctx.isSource(SOURCE_RITUAL_PEDESTAL) || ctx.isSource(SOURCE_TILE_RITUAL_PEDESTAL)) &&
                cst.get().equals(((AttunedSourceInstance) ctx.getSource()).getAttunedConstellation()));
        this.addModifier((value, originalValue, propertyLevel, context) -> {
            if (context.isSource(SOURCE_RITUAL_PEDESTAL) || context.isSource(SOURCE_TILE_RITUAL_PEDESTAL)) {
                Ritual ritual = context.getSource();
                if (ritual != null && cst.equals(ritual.getAttunedConstellation())) {
                    return value * (1.0 + (0.35 * propertyLevel));
                }
            }
            return value;
        });
    }

    public IConstellation getConstellation() {
        return cst.get();
    }

    @Override
    public int getMaxTier() {
        return 2;
    }

    @Override
    public boolean canSee(PlayerProgress progress) {
        return super.canSee(progress) && progress.hasConstellationDiscovered(this.getConstellation());
    }
}
