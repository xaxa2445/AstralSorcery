/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.data.config.registry;

import com.google.common.collect.Lists;
import hellfirepvp.astralsorcery.common.data.config.base.ConfigDataAdapter;
import hellfirepvp.astralsorcery.common.data.config.registry.sets.PerkAttributeEntry;
import hellfirepvp.astralsorcery.common.lib.PerkAttributeTypesAS;
import hellfirepvp.astralsorcery.common.registry.RegistryPerkAttributeTypes;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Predicate;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: WeightedPerkAttributeRegistry
 * Created by HellFirePvP
 * Date: 01.09.2019 / 19:22
 */
public class WeightedPerkAttributeRegistry extends ConfigDataAdapter<PerkAttributeEntry> {

    public static final WeightedPerkAttributeRegistry INSTANCE = new WeightedPerkAttributeRegistry();

    private WeightedPerkAttributeRegistry() {}

    @Override
    public List<PerkAttributeEntry> getDefaultValues() {
        return Lists.newArrayList(
                new PerkAttributeEntry(RegistryPerkAttributeTypes.ATTR_TYPE_HEALTH.get(),                        2),
                new PerkAttributeEntry(RegistryPerkAttributeTypes.ATTR_TYPE_MOVESPEED.get(),                     8),
                new PerkAttributeEntry(RegistryPerkAttributeTypes.ATTR_TYPE_ARMOR.get(),                         8),
                new PerkAttributeEntry(RegistryPerkAttributeTypes.ATTR_TYPE_REACH.get(),                         4),
                new PerkAttributeEntry(RegistryPerkAttributeTypes.ATTR_TYPE_ATTACK_SPEED.get(),                  2),
                new PerkAttributeEntry(RegistryPerkAttributeTypes.ATTR_TYPE_MELEE_DAMAGE.get(),                  8),
                new PerkAttributeEntry(RegistryPerkAttributeTypes.ATTR_TYPE_PROJ_DAMAGE.get(),                   8),
                new PerkAttributeEntry(RegistryPerkAttributeTypes.ATTR_TYPE_INC_HARVEST_SPEED.get(),             2),
                new PerkAttributeEntry(RegistryPerkAttributeTypes.ATTR_TYPE_INC_CRIT_CHANCE.get(),               4),
                new PerkAttributeEntry(RegistryPerkAttributeTypes.ATTR_TYPE_INC_CRIT_MULTIPLIER.get(),           4),
                new PerkAttributeEntry(RegistryPerkAttributeTypes.ATTR_TYPE_INC_ALL_ELEMENTAL_RESIST.get(),      2),
                new PerkAttributeEntry(RegistryPerkAttributeTypes.ATTR_TYPE_INC_DODGE.get(),                     2),
                new PerkAttributeEntry(RegistryPerkAttributeTypes.ATTR_TYPE_LIFE_RECOVERY.get(),                 2),
                new PerkAttributeEntry(RegistryPerkAttributeTypes.ATTR_TYPE_ALIGNMENT_CHARGE_MAXIMUM.get(),      3),
                new PerkAttributeEntry(RegistryPerkAttributeTypes.ATTR_TYPE_ALIGNMENT_CHARGE_REGENERATION.get(), 3),
                new PerkAttributeEntry(RegistryPerkAttributeTypes.ATTR_TYPE_INC_PERK_EXP.get(),                  1)
        );
    }

    @Override
    public String getSectionName() {
        return "gem_attributes";
    }

    @Override
    public String getCommentDescription() {
        return "Format: '<attributeRegistryName>;<integerWeight>' Defines the attributes Perk Gems can roll.";
    }

    @Override
    public String getTranslationKey() {
        return translationKey("data");
    }

    @Override
    public Predicate<Object> getValidator() {
        return obj -> obj instanceof String && PerkAttributeEntry.deserialize((String) obj) != null;
    }

    @Nullable
    @Override
    public PerkAttributeEntry deserialize(String string) throws IllegalArgumentException {
        return PerkAttributeEntry.deserialize(string);
    }
}
