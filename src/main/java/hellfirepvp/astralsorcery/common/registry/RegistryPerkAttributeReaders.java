/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.base.Mods;
import hellfirepvp.astralsorcery.common.perk.reader.*;
import hellfirepvp.astralsorcery.common.perk.type.PerkAttributeType;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static hellfirepvp.astralsorcery.common.lib.PerkAttributeTypesAS.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryPerkAttributeReaders
 * Created by HellFirePvP
 * Date: 25.08.2019 / 17:18
 */
public class RegistryPerkAttributeReaders {

    public static final ResourceKey<Registry<PerkAttributeReader>> KEY_PERK_ATTRIBUTE_READERS =
            ResourceKey.createRegistryKey(AstralSorcery.key("perk_attribute_readers"));

    // 2. Creamos el DeferredRegister maestro
    public static final DeferredRegister<PerkAttributeReader> REGISTER =
            DeferredRegister.create(KEY_PERK_ATTRIBUTE_READERS, AstralSorcery.MODID);

    private static final List<PerkAttributeReader> EFFECTS = new ArrayList<>();

    public static void addReader(PerkAttributeReader effect) {
        EFFECTS.add(effect);
    }

    public static Collection<PerkAttributeReader> getReader() {
        return Collections.unmodifiableCollection(EFFECTS);
    }

    public static final RegistryObject<PerkAttributeReader> MELEE_DAMAGE = REGISTER.register("melee_damage", () ->
            new ReaderVanillaAttribute("melee_damage", RegistryPerkAttributeTypes.ATTR_TYPE_MELEE_DAMAGE::get, Attributes.ATTACK_DAMAGE)
                    .formatAsDecimal());

    public static final RegistryObject<PerkAttributeReader> MAX_HEALTH = REGISTER.register("max_health", () ->
            new ReaderVanillaAttribute("max_health", RegistryPerkAttributeTypes.ATTR_TYPE_HEALTH::get, Attributes.MAX_HEALTH));

    public static final RegistryObject<PerkAttributeReader> MOVESPEED = REGISTER.register("movespeed", () ->
            new ReaderVanillaAttribute("movespeed", RegistryPerkAttributeTypes.ATTR_TYPE_MOVESPEED::get, Attributes.MOVEMENT_SPEED)
                    .formatAsDecimal());

    public static final RegistryObject<PerkAttributeReader> SWIMSPEED = REGISTER.register("swimspeed", () ->
            new ReaderVanillaAttribute("swimspeed", RegistryPerkAttributeTypes.ATTR_TYPE_SWIMSPEED::get, ForgeMod.SWIM_SPEED.get())
                    .formatAsDecimal());

    public static final RegistryObject<PerkAttributeReader> ARMOR = REGISTER.register("armor", () ->
            new ReaderVanillaAttribute("armor", RegistryPerkAttributeTypes.ATTR_TYPE_ARMOR::get, Attributes.ARMOR));

    public static final RegistryObject<PerkAttributeReader> ARMORTOUGHNESS = REGISTER.register("armortoughness", () ->
            new ReaderVanillaAttribute("armortoughness", RegistryPerkAttributeTypes.ATTR_TYPE_ARMOR_TOUGHNESS::get, Attributes.ARMOR_TOUGHNESS));

    public static final RegistryObject<PerkAttributeReader> ATTACKSPEED = REGISTER.register("attackspeed", () ->
            new ReaderVanillaAttribute("attackspeed", RegistryPerkAttributeTypes.ATTR_TYPE_ATTACK_SPEED::get, Attributes.ATTACK_SPEED)
                    .formatAsDecimal());

    public static final RegistryObject<PerkAttributeReader> REACH = REGISTER.register("reach", () ->
            new ReaderVanillaAttribute("reach", RegistryPerkAttributeTypes.ATTR_TYPE_REACH::get, ForgeMod.BLOCK_REACH.get())
                    .formatAsDecimal());

    public static final RegistryObject<PerkAttributeReader> LUCK = REGISTER.register("luck", () ->
            new ReaderVanillaAttribute("luck", RegistryPerkAttributeTypes.ATTR_TYPE_LUCK::get, Attributes.LUCK)
                    .formatAsDecimal());

    public static final RegistryObject<PerkAttributeReader> ALIGNMENT_CHARGE_MAXIMUM = REGISTER.register("chargecap", () ->
            new ReaderFlatAttribute("chargecap", RegistryPerkAttributeTypes.ATTR_TYPE_ALIGNMENT_CHARGE_MAXIMUM::get, 1000.0)
                    .formatAsDecimal());

    public static final RegistryObject<PerkAttributeReader> MINING_SIZE = REGISTER.register("miningsize", () ->
            new ReaderFlatAttribute("miningsize", RegistryPerkAttributeTypes.ATTR_TYPE_MINING_SIZE::get, 0.0));

    public static final RegistryObject<PerkAttributeReader> INC_PERK_EFFECT = REGISTER.register("perkeffect", () ->
            new ReaderPercentageAttribute("perkeffect", RegistryPerkAttributeTypes.ATTR_TYPE_INC_PERK_EFFECT::get));

    public static final RegistryObject<PerkAttributeReader> INC_PERK_EXP = REGISTER.register("expgain", () ->
            new ReaderPercentageAttribute("expgain", RegistryPerkAttributeTypes.ATTR_TYPE_INC_PERK_EXP::get));

    public static final RegistryObject<PerkAttributeReader> INC_CRIT_MULTIPLIER = REGISTER.register("critmulti", () ->
            new ReaderPercentageAttribute("critmulti", RegistryPerkAttributeTypes.ATTR_TYPE_INC_CRIT_MULTIPLIER::get));

    public static final RegistryObject<PerkAttributeReader> INC_ALL_ELEMENTAL_RESIST = REGISTER.register("allres", () ->
            new ReaderPercentageAttribute("allres", RegistryPerkAttributeTypes.ATTR_TYPE_INC_ALL_ELEMENTAL_RESIST::get));

    public static final RegistryObject<PerkAttributeReader> PROJ_DAMAGE = REGISTER.register("projectileattackdamage", () ->
            new ReaderPercentageAttribute("projectileattackdamage", RegistryPerkAttributeTypes.ATTR_TYPE_PROJ_DAMAGE::get));

    public static final RegistryObject<PerkAttributeReader> PROJ_SPEED = REGISTER.register("projectilespeed", () ->
            new ReaderPercentageAttribute("projectilespeed", RegistryPerkAttributeTypes.ATTR_TYPE_PROJ_SPEED::get));

    public static final RegistryObject<PerkAttributeReader> POTION_DURATION = REGISTER.register("potionduration", () ->
            new ReaderPercentageAttribute("potionduration", RegistryPerkAttributeTypes.ATTR_TYPE_POTION_DURATION::get));

    public static final RegistryObject<PerkAttributeReader> INC_ENCH_EFFECT = REGISTER.register("dynenchantmenteffect", () ->
            new ReaderPercentageAttribute("dynenchantmenteffect", RegistryPerkAttributeTypes.ATTR_TYPE_INC_ENCH_EFFECT::get));

    public static final RegistryObject<PerkAttributeReader> INC_DODGE = REGISTER.register("dodge", () ->
            new ReaderPercentageAttribute("dodge", RegistryPerkAttributeTypes.ATTR_TYPE_INC_DODGE::get));

    public static final RegistryObject<PerkAttributeReader> INC_CRIT_CHANCE = REGISTER.register("critchance", () ->
            new ReaderPercentageAttribute("critchance", RegistryPerkAttributeTypes.ATTR_TYPE_INC_CRIT_CHANCE::get));

    public static final RegistryObject<PerkAttributeReader> COOLDOWN_REDUCTION = REGISTER.register("cooldown_reduction", () ->
            new ReaderPercentageAttribute("cooldown_reduction", RegistryPerkAttributeTypes.ATTR_TYPE_COOLDOWN_REDUCTION::get));

    // Lectores Aditivos Planos (ReaderAddedPercentage)

    public static final RegistryObject<PerkAttributeReader> ALIGNMENT_CHARGE_REGENERATION = REGISTER.register("chargeregeneration", () ->
            new ReaderAddedPercentage("chargeregeneration", RegistryPerkAttributeTypes.ATTR_TYPE_ALIGNMENT_CHARGE_REGENERATION::get));

    public static final RegistryObject<PerkAttributeReader> LIFE_RECOVERY = REGISTER.register("liferecovery", () ->
            new ReaderAddedPercentage("liferecovery", RegistryPerkAttributeTypes.ATTR_TYPE_LIFE_RECOVERY::get));

    public static final RegistryObject<PerkAttributeReader> ATTACK_LIFE_LEECH = REGISTER.register("lifeleech", () ->
            new ReaderAddedPercentage("lifeleech", RegistryPerkAttributeTypes.ATTR_TYPE_ATTACK_LIFE_LEECH::get));

    public static final RegistryObject<PerkAttributeReader> INC_THORNS = REGISTER.register("thorns", () ->
            new ReaderAddedPercentage("thorns", RegistryPerkAttributeTypes.ATTR_TYPE_INC_THORNS::get));


    public static final RegistryObject<PerkAttributeReader> INC_HARVEST_SPEED = REGISTER.register("harvestspeed", () ->
            new ReaderBreakSpeed("harvestspeed", RegistryPerkAttributeTypes.ATTR_TYPE_INC_HARVEST_SPEED::get));


    public static void register(IEventBus modEventBus) {
        REGISTER.register(modEventBus);
    }
}
