/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.constellation.engraving.EngravingEffect;
import hellfirepvp.astralsorcery.common.perk.PerkAttributeLimiter;
import hellfirepvp.astralsorcery.common.perk.type.*;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static hellfirepvp.astralsorcery.common.lib.PerkAttributeTypesAS.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryPerkAttributeTypes
 * Created by HellFirePvP
 * Date: 08.08.2019 / 16:58
 */
public class RegistryPerkAttributeTypes {

    public static final ResourceKey<Registry<PerkAttributeType>> KEY_PERK_ATTRIBUTE_TYPES =
            ResourceKey.createRegistryKey(AstralSorcery.key("perk_attribute_types"));

    // 2. Creamos el DeferredRegister maestro
    public static final DeferredRegister<PerkAttributeType> REGISTER =
            DeferredRegister.create(KEY_PERK_ATTRIBUTE_TYPES, AstralSorcery.MODID);

    private static final List<PerkAttributeType> EFFECTS = new ArrayList<>();

    public static void addAttribute(PerkAttributeType effect) {
        EFFECTS.add(effect);
    }

    public static Collection<PerkAttributeType> getAttributes() {
        return Collections.unmodifiableCollection(EFFECTS);
    }

    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_INC_ALL_ELEMENTAL_RESIST = REGISTER.register("allres", AttributeTypeAllElementalResist::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_ARMOR = REGISTER.register("armor", AttributeTypeArmor::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_ARMOR_TOUGHNESS = REGISTER.register("armortoughness", AttributeTypeArmorToughness::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_PROJ_SPEED = REGISTER.register("projectilespeed", AttributeTypeArrowSpeed::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_ATTACK_SPEED = REGISTER.register("attackspeed", AttributeTypeAttackSpeed::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_INC_HARVEST_SPEED = REGISTER.register("harvestspeed", AttributeTypeBreakSpeed::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_INC_CRIT_CHANCE = REGISTER.register("critchance", AttributeTypeCritChance::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_INC_CRIT_MULTIPLIER = REGISTER.register("critmulti", AttributeTypeCritMultiplier::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_INC_DODGE = REGISTER.register("dodge", AttributeTypeDodge::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_INC_ENCH_EFFECT = REGISTER.register("dynenchantmenteffect", AttributeTypeEnchantmentEffectiveness::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_ATTACK_LIFE_LEECH = REGISTER.register("lifeleech", AttributeTypeLifeLeech::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_LIFE_RECOVERY = REGISTER.register("liferecovery", AttributeTypeLifeRecovery::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_HEALTH = REGISTER.register("maxhealth", AttributeTypeMaxHealth::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_REACH = REGISTER.register("reach", AttributeTypeMaxReach::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_MELEE_DAMAGE = REGISTER.register("meleeattackdamage", AttributeTypeMeleeAttackDamage::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_MOVESPEED = REGISTER.register("movespeed", AttributeTypeMovementSpeed::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_INC_PERK_EFFECT = REGISTER.register("perkeffect", AttributeTypePerkEffect::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_POTION_DURATION = REGISTER.register("potionduration", AttributeTypePotionDuration::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_PROJ_DAMAGE = REGISTER.register("projectileattackdamage", AttributeTypeProjectileAttackDamage::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_SWIMSPEED = REGISTER.register("swimspeed", AttributeTypeSwimSpeed::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_INC_THORNS = REGISTER.register("thorns", AttributeTypeThorns::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_ALIGNMENT_CHARGE_MAXIMUM = REGISTER.register("chargecap", AttributeTypeChargeMaximum::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_MINING_SIZE = REGISTER.register("miningsize", AttributeTypeMiningSize::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_COOLDOWN_REDUCTION = REGISTER.register("cooldown_reduction", AttributeTypeCooldown::new);
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_LUCK = REGISTER.register("luck", AttributeTypeLuck::new);

    // 4. Atributos por defecto (Mapeados usando las funciones nativas)
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_BLEED_DURATION = REGISTER.register("bleedduration", () -> PerkAttributeType.makeDefault(AstralSorcery.key("bleedduration"), false));
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_BLEED_CHANCE = REGISTER.register("bleedchance", () -> PerkAttributeType.makeDefault(AstralSorcery.key("bleedchance"), false));
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_BLEED_STACKS = REGISTER.register("bleedamount", () -> PerkAttributeType.makeDefault(AstralSorcery.key("bleedamount"), false));
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_RAMPAGE_DURATION = REGISTER.register("rampageduration", () -> PerkAttributeType.makeDefault(AstralSorcery.key("rampageduration"), false));
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_INC_THORNS_RANGED = REGISTER.register("rangedthorns", () -> PerkAttributeType.makeDefault(AstralSorcery.key("rangedthorns"), false));
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_ARC_CHAINS = REGISTER.register("archops", () -> PerkAttributeType.makeDefault(AstralSorcery.key("archops"), false));
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_ALIGNMENT_CHARGE_REGENERATION = REGISTER.register("chargeregeneration", () -> PerkAttributeType.makeDefault(AstralSorcery.key("chargeregeneration"), true));
    public static final RegistryObject<PerkAttributeType> ATTR_TYPE_INC_PERK_EXP = REGISTER.register("expgain", () -> PerkAttributeType.makeDefault(AstralSorcery.key("expgain"), true));

    public static void onCommonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            PerkAttributeLimiter.limit(ATTR_TYPE_INC_DODGE.get(), () -> 0.0, () -> 0.75);
            PerkAttributeLimiter.limit(ATTR_TYPE_INC_ALL_ELEMENTAL_RESIST.get(), () -> 0.0, () -> 0.6);
            PerkAttributeLimiter.limit(ATTR_TYPE_ATTACK_LIFE_LEECH.get(), () -> 0.0, () -> 0.2);
            PerkAttributeLimiter.limit(ATTR_TYPE_COOLDOWN_REDUCTION.get(), () -> 0.0, () -> 0.8);
        });
    }

    public static void register(IEventBus modEventBus) {
        REGISTER.register(modEventBus);
    }
}
