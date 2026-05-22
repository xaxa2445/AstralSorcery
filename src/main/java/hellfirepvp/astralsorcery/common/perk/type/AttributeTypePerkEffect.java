/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.perk.type;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.lib.PerkAttributeTypesAS;
import hellfirepvp.astralsorcery.common.lib.RegistriesAS;
import hellfirepvp.astralsorcery.common.perk.source.ModifierSource;
import hellfirepvp.astralsorcery.common.perk.type.vanilla.VanillaAttributeType;
import hellfirepvp.astralsorcery.common.registry.RegistryPerkAttributeTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.fml.LogicalSide;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: AttributeTypePerkEffect
 * Created by HellFirePvP
 * Date: 25.08.2019 / 17:12
 */
public class AttributeTypePerkEffect extends PerkAttributeType {

    public AttributeTypePerkEffect() {
        super(AstralSorcery.key("perkeffect"), true);
    }

    @Override
    public void onApply(Player player, LogicalSide side, ModifierSource source) {
        super.onApply(player, side, source);

        // Reemplazamos el viejo registro por el Stream del DeferredRegister
        RegistryPerkAttributeTypes.REGISTER.getEntries().stream()
                .map(net.minecraftforge.registries.RegistryObject::get) // Extraemos el PerkAttributeType
                .filter(t -> t instanceof VanillaAttributeType)
                .forEach(t -> ((VanillaAttributeType) t).refreshAttribute(player));
    }

    @Override
    public void onRemove(Player player, LogicalSide side, boolean removedCompletely, ModifierSource source) {
        super.onRemove(player, side, removedCompletely, source);

        // Aplicamos exactamente la misma lógica de refresco al remover el perk
        RegistryPerkAttributeTypes.REGISTER.getEntries().stream()
                .map(net.minecraftforge.registries.RegistryObject::get) // Extraemos el PerkAttributeType
                .filter(t -> t instanceof VanillaAttributeType)
                .forEach(t -> ((VanillaAttributeType) t).refreshAttribute(player));
    }

}
