/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.loot.*;
import hellfirepvp.astralsorcery.common.loot.global.LootModifierPerkVoidTrash;
import hellfirepvp.astralsorcery.common.loot.global.LootModifierScorchingHeat;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import com.mojang.serialization.Codec;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static hellfirepvp.astralsorcery.common.lib.LootAS.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryLoot
 * Created by HellFirePvP
 * Date: 20.07.2019 / 21:48
 */
public class RegistryLoot {

    private RegistryLoot() {}

    public static final DeferredRegister<LootItemFunctionType> LOOT_FUNCTIONS =
            DeferredRegister.create(Registries.LOOT_FUNCTION_TYPE, AstralSorcery.MODID);

    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> LOOT_MODIFIERS =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, AstralSorcery.MODID);

    public static final RegistryObject<Codec<LootModifierScorchingHeat>> SCORCHING_HEAT =
            LOOT_MODIFIERS.register("scorching_heat", () -> LootModifierScorchingHeat.CODEC);

    public static final RegistryObject<Codec<LootModifierPerkVoidTrash>> PERK_VOID_TRASH =
            LOOT_MODIFIERS.register("perk_void_trash", () -> LootModifierPerkVoidTrash.CODEC);

    public static final RegistryObject<LootItemFunctionType> LINEAR_LUCK_BONUS =
            LOOT_FUNCTIONS.register("linear_luck_bonus", () -> new LootItemFunctionType(new LinearLuckBonus.Serializer()));

    public static final RegistryObject<LootItemFunctionType> RANDOM_CRYSTAL_PROPERTIES =
            LOOT_FUNCTIONS.register("random_crystal_property", () -> new LootItemFunctionType(new RandomCrystalProperty.Serializer()));

    public static final RegistryObject<LootItemFunctionType> COPY_CRYSTAL_PROPERTIES =
            LOOT_FUNCTIONS.register("copy_crystal_properties", () -> new LootItemFunctionType(new CopyCrystalProperties.Serializer()));

    public static final RegistryObject<LootItemFunctionType> COPY_CONSTELLATION =
            LOOT_FUNCTIONS.register("copy_constellation", () -> new LootItemFunctionType(new CopyConstellation.Serializer()));

    public static final RegistryObject<LootItemFunctionType> COPY_GATEWAY_COLOR =
            LOOT_FUNCTIONS.register("copy_gateway_color", () -> new LootItemFunctionType(new CopyGatewayColor.Serializer()));

    public static void register(IEventBus modEventBus) {
        LOOT_FUNCTIONS.register(modEventBus);
        LOOT_MODIFIERS.register(modEventBus);
    }

}
