/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import hellfirepvp.astralsorcery.common.constellation.effect.ConstellationEffectProvider;
import hellfirepvp.astralsorcery.common.constellation.engraving.EngravingEffect;

import hellfirepvp.astralsorcery.common.lib.EnchantmentsAS;
import hellfirepvp.astralsorcery.common.registry.RegistryPerkAttributeTypes;
import hellfirepvp.astralsorcery.common.perk.type.ModifierType;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static hellfirepvp.astralsorcery.common.lib.EngravingEffectsAS.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryEngravingEffects
 * Created by HellFirePvP
 * Date: 01.05.2020 / 12:30
 */
public class RegistryEngravingEffects {

    public static final ResourceKey<Registry<EngravingEffect>> KEY_CONSTELLATION_ENGRAVING_EFFECTS =
            ResourceKey.createRegistryKey(AstralSorcery.key("engraving_effects"));

    // 2. Creamos el DeferredRegister para los efectos de grabado
    public static final DeferredRegister<EngravingEffect> REGISTER =
            DeferredRegister.create(KEY_CONSTELLATION_ENGRAVING_EFFECTS, AstralSorcery.MODID);

    private static final List<EngravingEffect> EFFECTS = new ArrayList<>();

    public static void addEffect(EngravingEffect effect) {
        EFFECTS.add(effect);
    }

    public static Collection<EngravingEffect> getEffects() {
        return Collections.unmodifiableCollection(EFFECTS);
    }

    public static final RegistryObject <EngravingEffect> AEVITAS = REGISTER.register("aevitas", () ->
            new EngravingEffect(RegistryConstellations.AEVITAS.get())
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.REGENERATION, 0, 3))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.MENDING, 1, 1))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_HEALTH.get(), ModifierType.ADDITION, 1F, 3F)
                            .addApplicableType(EnchantmentCategory.WEARABLE)
                            .formatResultAsInteger())
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_ATTACK_LIFE_LEECH.get(), ModifierType.ADDITION, 2F, 4F)
                            .addApplicableType(EnchantmentCategory.WEAPON)
                            .addApplicableType(EnchantmentCategory.BOW)
                            .addApplicableType(EnchantmentCategory.CROSSBOW)
                            .addApplicableType(EnchantmentCategory.TRIDENT)
                            .formatResultAsInteger()));

    public static final RegistryObject<EngravingEffect> ARMARA = REGISTER.register("armara", () ->
            new EngravingEffect(RegistryConstellations.ARMARA.get())
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.DAMAGE_RESISTANCE, 0, 0))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.ALL_DAMAGE_PROTECTION, 2, 5))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_ARMOR.get(), ModifierType.STACKING_MULTIPLY, 1.05F, 1.1F)
                            .addApplicableType(EnchantmentCategory.WEARABLE))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_DODGE.get(), ModifierType.ADDITION, 5F, 10F)
                            .addApplicableType(EnchantmentCategory.WEAPON)
                            .addApplicableType(EnchantmentCategory.BOW)
                            .addApplicableType(EnchantmentCategory.CROSSBOW)
                            .addApplicableType(EnchantmentCategory.TRIDENT)
                            .formatResultAsInteger()));

    public static final RegistryObject<EngravingEffect> DISCIDIA = REGISTER.register("discidia", () ->
            new EngravingEffect(RegistryConstellations.DISCIDIA.get())
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.DAMAGE_BOOST, 0, 3))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.SHARPNESS, 3, 7))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.POWER_ARROWS, 3, 7))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.CHANNELING, 1, 1).setIgnoreCompatibility())
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_CRIT_CHANCE.get(), ModifierType.ADDITION, 3F, 6F)
                            .addApplicableType(EnchantmentCategory.WEARABLE))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_MELEE_DAMAGE.get(), ModifierType.STACKING_MULTIPLY, 1.05F, 1.2F)
                            .addApplicableType(EnchantmentCategory.WEAPON))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_PROJ_DAMAGE.get(), ModifierType.STACKING_MULTIPLY, 1.05F, 1.2F)
                            .addApplicableType(EnchantmentCategory.BOW)
                            .addApplicableType(EnchantmentCategory.CROSSBOW)));

    public static final RegistryObject<EngravingEffect> EVORSIO = REGISTER.register("evorsio", () ->
            new EngravingEffect(RegistryConstellations.EVORSIO.get())
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.DIG_SPEED, 1, 3))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.BLOCK_EFFICIENCY, 3, 6))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_HARVEST_SPEED.get(), ModifierType.ADDED_MULTIPLY, 0.1F, 0.25F)
                            .addApplicableType(EnchantmentCategory.DIGGER)));

    public static final RegistryObject<EngravingEffect> VICIO = REGISTER.register("vicio", () ->
            new EngravingEffect(RegistryConstellations.VICIO.get())
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.MOVEMENT_SPEED, 1, 3))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.FALL_PROTECTION, 1, 4))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.RIPTIDE, 1, 5))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_ATTACK_SPEED.get(), ModifierType.ADDED_MULTIPLY, 0.15F, 0.25F)
                            .addApplicableType(EnchantmentCategory.WEAPON)
                            .addApplicableType(EnchantmentCategory.DIGGER)
                            .addApplicableType(EnchantmentCategory.BOW)
                            .addApplicableType(EnchantmentCategory.CROSSBOW)
                            .addApplicableType(EnchantmentCategory.TRIDENT))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_MOVESPEED.get(), ModifierType.STACKING_MULTIPLY, 1.05F, 1.1F)
                            .addApplicableType(EnchantmentCategory.ARMOR_FEET)));

    public static final RegistryObject<EngravingEffect> BOOTES = REGISTER.register("bootes", () ->
            new EngravingEffect(RegistryConstellations.BOOTES.get())
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.SATURATION, 1, 5))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.SILK_TOUCH, 1, 1))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.LOYALTY, 2, 4))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_HEALTH.get(), ModifierType.ADDITION, 1F, 2F)
                            .addApplicableType(EnchantmentCategory.WEARABLE)
                            .formatResultAsInteger())
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_REACH.get(), ModifierType.ADDED_MULTIPLY, 0.05F, 0.1F)
                            .addApplicableType(EnchantmentCategory.DIGGER)
                            .addApplicableType(EnchantmentCategory.WEAPON)
                            .addApplicableType(EnchantmentCategory.TRIDENT)));

    public static final RegistryObject<EngravingEffect> FORNAX = REGISTER.register("fornax", () ->
            new EngravingEffect(RegistryConstellations.FORNAX.get())
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.FIRE_RESISTANCE, 0, 0))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.FIRE_ASPECT, 1, 3))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.FLAMING_ARROWS, 1, 2))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> EnchantmentsAS.SCORCHING_HEAT, 1, 1))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_CRIT_CHANCE.get(), ModifierType.ADDED_MULTIPLY, 0.1F, 0.2F)
                            .addApplicableType(EnchantmentCategory.WEAPON)
                            .addApplicableType(EnchantmentCategory.BOW)
                            .addApplicableType(EnchantmentCategory.CROSSBOW)
                            .addApplicableType(EnchantmentCategory.TRIDENT))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_CRIT_MULTIPLIER.get(), ModifierType.ADDED_MULTIPLY, 0.1F, 0.2F)
                            .addApplicableType(EnchantmentCategory.WEARABLE)));

    public static final RegistryObject<EngravingEffect> HOROLOGIUM = REGISTER.register("horologium", () ->
            new EngravingEffect(RegistryConstellations.HOROLOGIUM.get())
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.LUCK, 3, 5))
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.MOVEMENT_SPEED, 1, 2))
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.DIG_SPEED, 2, 3))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.BLOCK_FORTUNE, 4, 6))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.MOB_LOOTING, 3, 6))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_COOLDOWN_REDUCTION.get(), ModifierType.ADDED_MULTIPLY, 0.1F, 0.2F)
                            .addApplicableType(EnchantmentCategory.DIGGER)
                            .addApplicableType(EnchantmentCategory.TRIDENT)
                            .addApplicableType(EnchantmentCategory.BOW)
                            .addApplicableType(EnchantmentCategory.CROSSBOW)
                            .addApplicableType(EnchantmentCategory.FISHING_ROD)
                            .addApplicableType(EnchantmentCategory.WEAPON))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_PERK_EXP.get(), ModifierType.STACKING_MULTIPLY, 1.1F, 1.2F)
                            .addApplicableType(EnchantmentCategory.ARMOR_HEAD))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_PERK_EFFECT.get(), ModifierType.STACKING_MULTIPLY, 1.04F, 1.08F)
                            .addApplicableType(EnchantmentCategory.ARMOR_FEET)
                            .addApplicableType(EnchantmentCategory.ARMOR_CHEST)
                            .addApplicableType(EnchantmentCategory.ARMOR_LEGS)));

    public static final RegistryObject<EngravingEffect> LUCERNA = REGISTER.register("lucerna", () ->
            new EngravingEffect(RegistryConstellations.LUCERNA.get())
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.NIGHT_VISION, 0, 0))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> EnchantmentsAS.NIGHT_VISION, 1, 1))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_ALIGNMENT_CHARGE_MAXIMUM.get(), ModifierType.ADDED_MULTIPLY, 0.15F, 0.3F)
                            .addApplicableType(EnchantmentCategory.WEARABLE))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_ALIGNMENT_CHARGE_REGENERATION.get(), ModifierType.STACKING_MULTIPLY, 1.2F, 1.3F)
                            .addApplicableType(EnchantmentCategory.DIGGER)
                            .addApplicableType(EnchantmentCategory.WEAPON)
                            .addApplicableType(EnchantmentCategory.BOW)
                            .addApplicableType(EnchantmentCategory.CROSSBOW)
                            .addApplicableType(EnchantmentCategory.TRIDENT)));

    public static final RegistryObject<EngravingEffect> MINERALIS = REGISTER.register("mineralis", () ->
            new EngravingEffect(RegistryConstellations.MINERALIS.get())
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.DIG_SPEED, 0, 2))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.BLOCK_FORTUNE, 1, 3))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_HARVEST_SPEED.get(), ModifierType.ADDED_MULTIPLY, 0.1F, 0.2F)
                            .addApplicableType(EnchantmentCategory.WEARABLE))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_MINING_SIZE.get(), ModifierType.ADDITION, 1F, 1F)
                            .addApplicableType(EnchantmentCategory.DIGGER)
                            .formatResultAsInteger()));

    public static final RegistryObject<EngravingEffect> OCTANS = REGISTER.register("octans", () ->
            new EngravingEffect(RegistryConstellations.OCTANS.get())
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.WATER_BREATHING, 1, 3))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.RESPIRATION, 2, 4))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_SWIMSPEED.get(), ModifierType.ADDED_MULTIPLY, 0.05F, 0.08F)
                            .addApplicableType(EnchantmentCategory.WEARABLE)));

    public static final RegistryObject<EngravingEffect> PELOTRIO = REGISTER.register("pelotrio", () ->
            new EngravingEffect(RegistryConstellations.PELOTRIO.get())
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.ABSORPTION, 1, 4))
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.REGENERATION, 2, 4))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.FISHING_SPEED, 3, 5))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.INFINITY_ARROWS, 1, 1))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_POTION_DURATION.get(), ModifierType.ADDED_MULTIPLY, 0.15F, 0.2F)
                            .addApplicableType(EnchantmentCategory.WEARABLE))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_DODGE.get(), ModifierType.ADDED_MULTIPLY, 0.05F, 0.15F)
                            .addApplicableType(EnchantmentCategory.WEARABLE)));

    public static final RegistryObject<EngravingEffect> ALCARA = REGISTER.register("alcara", () ->
            new EngravingEffect(RegistryConstellations.ALCARA.get())
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.LUCK, 3, 6))
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.INVISIBILITY, 0, 1))
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.MOVEMENT_SPEED, 1, 2))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.SWEEPING_EDGE, 3, 6))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.FISHING_SPEED, 2, 5).setIgnoreCompatibility())
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.FISHING_LUCK, 3, 6).setIgnoreCompatibility())
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.SILK_TOUCH, 1, 1))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.QUICK_CHARGE, 1, 4))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_RAMPAGE_DURATION.get(), ModifierType.STACKING_MULTIPLY, 1.15F, 1.3F)
                            .addApplicableType(EnchantmentCategory.WEARABLE))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_BLEED_CHANCE.get(), ModifierType.STACKING_MULTIPLY, 1.2F, 1.4F)
                            .addApplicableType(EnchantmentCategory.WEAPON)
                            .addApplicableType(EnchantmentCategory.TRIDENT))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_PROJ_SPEED.get(), ModifierType.STACKING_MULTIPLY, 1.25F, 1.5F)
                            .addApplicableType(EnchantmentCategory.BOW)
                            .addApplicableType(EnchantmentCategory.CROSSBOW)));

    public static final RegistryObject<EngravingEffect> GELU = REGISTER.register("gelu", () ->
            new EngravingEffect(RegistryConstellations.GELU.get())
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.DAMAGE_RESISTANCE, 1, 2))
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.FIRE_RESISTANCE, 0, 0))
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.MOVEMENT_SLOWDOWN, 0, 1))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.FROST_WALKER, 1, 1))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.FALL_PROTECTION, 1, 1))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.UNBREAKING, 2, 4))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_ENCH_EFFECT.get(), ModifierType.ADDED_MULTIPLY, 0.05F, 0.1F)
                            .addApplicableType(EnchantmentCategory.WEARABLE))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_REACH.get(), ModifierType.ADDITION, 1F, 2F)
                            .addApplicableType(EnchantmentCategory.DIGGER)
                            .formatResultAsInteger())
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_CRIT_MULTIPLIER.get(), ModifierType.STACKING_MULTIPLY, 1.1F, 1.2F)
                            .addApplicableType(EnchantmentCategory.WEAPON)
                            .addApplicableType(EnchantmentCategory.TRIDENT)
                            .addApplicableType(EnchantmentCategory.BOW)
                            .addApplicableType(EnchantmentCategory.CROSSBOW)));

    public static final RegistryObject<EngravingEffect> ULTERIA = REGISTER.register("ulteria", () ->
            new EngravingEffect(RegistryConstellations.ULTERIA.get())
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.ABSORPTION, 0, 4))
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.REGENERATION, 1, 3))
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.WEAKNESS, 1, 2))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.UNBREAKING, 2, 3).setIgnoreCompatibility())
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.FIRE_PROTECTION, 4, 6).setIgnoreCompatibility())
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.BLAST_PROTECTION, 4, 6).setIgnoreCompatibility())
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.PROJECTILE_PROTECTION, 4, 6).setIgnoreCompatibility())
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.MULTISHOT, 1, 1))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_ALL_ELEMENTAL_RESIST.get(), ModifierType.ADDED_MULTIPLY, 0.05F, 0.15F)
                            .addApplicableType(EnchantmentCategory.WEARABLE))
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_THORNS.get(), ModifierType.ADDITION, 10F, 20F)
                            .addApplicableType(EnchantmentCategory.WEAPON)
                            .addApplicableType(EnchantmentCategory.TRIDENT)
                            .formatResultAsInteger())
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_DODGE.get(), ModifierType.ADDITION, 10F, 20F)
                            .addApplicableType(EnchantmentCategory.BOW)
                            .addApplicableType(EnchantmentCategory.CROSSBOW)
                            .formatResultAsInteger()));

    public static final RegistryObject<EngravingEffect> VORUX = REGISTER.register("vorux", () ->
            new EngravingEffect(RegistryConstellations.VORUX.get())
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.DAMAGE_BOOST, 2, 3))
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.DAMAGE_RESISTANCE, 0, 1))
                    .addEffect(new EngravingEffect.PotionEffect(() -> MobEffects.DIG_SLOWDOWN, 1, 3))
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.SMITE, 4, 7).setIgnoreCompatibility())
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.BANE_OF_ARTHROPODS, 4, 7).setIgnoreCompatibility())
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.SHARPNESS, 3, 4).setIgnoreCompatibility())
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.POWER_ARROWS, 3, 4).setIgnoreCompatibility())
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.CHANNELING, 3, 4).setIgnoreCompatibility())
                    .addEffect(new EngravingEffect.EnchantmentEffect(() -> Enchantments.PIERCING, 3, 6).setIgnoreCompatibility())
                    .addEffect(new EngravingEffect.ModifierEffect(() -> RegistryPerkAttributeTypes.ATTR_TYPE_MOVESPEED.get(), ModifierType.ADDED_MULTIPLY, 0.05F, 0.1F)
                            .addApplicableType(EnchantmentCategory.WEARABLE)));


    public static void register(IEventBus modEventBus) {
        REGISTER.register(modEventBus);
    }

}
