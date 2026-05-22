/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.crafting.custom.RecipeDyeableChangeColor;
import hellfirepvp.astralsorcery.common.crafting.serializer.*;
import hellfirepvp.astralsorcery.common.util.NameUtil;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegisterEvent;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import static hellfirepvp.astralsorcery.common.lib.RecipeSerializersAS.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryRecipeSerializers
 * Created by HellFirePvP
 * Date: 30.06.2019 / 23:32
 */
public class RegistryRecipeSerializers {

    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, AstralSorcery.MODID);

    private RegistryRecipeSerializers() {}

    public static final RegistryObject<RecipeSerializer<?>> WELL_LIQUEFACTION_SERIALIZER =
            RECIPE_SERIALIZERS.register("lightwell", WellRecipeSerializer::new);

    public static final RegistryObject<RecipeSerializer<?>> LIQUID_INFUSION_SERIALIZER =
            RECIPE_SERIALIZERS.register("infuser", LiquidInfusionSerializer::new);

    public static final RegistryObject<RecipeSerializer<?>> BLOCK_TRANSMUTATION_SERIALIZER =
            RECIPE_SERIALIZERS.register("block_transmutation", BlockTransmutationSerializer::new);

    public static final RegistryObject<RecipeSerializer<?>> ALTAR_RECIPE_SERIALIZER =
            RECIPE_SERIALIZERS.register("altar", SimpleAltarRecipeSerializer::new);

    public static final RegistryObject<RecipeSerializer<?>> LIQUID_INTERACTION_SERIALIZER =
            RECIPE_SERIALIZERS.register("liquid_interaction", LiquidInteractionSerializer::new);

    public static final RegistryObject<RecipeSerializer<?>> CUSTOM_CHANGE_WAND_COLOR_SERIALIZER =
            RECIPE_SERIALIZERS.register("change_wand_color", RecipeDyeableChangeColor.IlluminationWandColorSerializer::new);

    public static final RegistryObject<RecipeSerializer<?>> CUSTOM_CHANGE_GATEWAY_COLOR_SERIALIZER =
            RECIPE_SERIALIZERS.register("change_gateway_color", RecipeDyeableChangeColor.CelestialGatewayColorSerializer::new);

    public static void register(IEventBus modEventBus) {
        RECIPE_SERIALIZERS.register(modEventBus);
    }

}
