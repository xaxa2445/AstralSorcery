/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.lib;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.crafting.custom.RecipeDyeableChangeColor;
import hellfirepvp.astralsorcery.common.crafting.serializer.*;
import hellfirepvp.astralsorcery.common.registry.RegistryRecipeSerializers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RecipeSerializersAS
 * Created by HellFirePvP
 * Date: 30.06.2019 / 23:32
 */
public class RecipeSerializersAS {

    private RecipeSerializersAS() {}

    public static final ResourceLocation WELL_LIQUEFACTION = AstralSorcery.key("lightwell");
    public static final ResourceLocation LIQUID_INFUSION = AstralSorcery.key("infuser");
    public static final ResourceLocation BLOCK_TRANSMUTATION = AstralSorcery.key("block_transmutation");
    public static final ResourceLocation SIMPLE_ALTAR_CRAFTING = AstralSorcery.key("altar");
    public static final ResourceLocation LIQUID_INTERACTION = AstralSorcery.key("liquid_interaction");

    public static final ResourceLocation CUSTOM_CHANGE_WAND_COLOR = AstralSorcery.key("change_wand_color");
    public static final ResourceLocation CUSTOM_CHANGE_GATEWAY_COLOR = AstralSorcery.key("change_gateway_color");

    public static RecipeSerializer<?> WELL_LIQUEFACTION_SERIALIZER() {
        return RegistryRecipeSerializers.WELL_LIQUEFACTION_SERIALIZER.get();
    }

    public static RecipeSerializer<?> LIQUID_INFUSION_SERIALIZER() {
        return RegistryRecipeSerializers.LIQUID_INFUSION_SERIALIZER.get();
    }

    public static RecipeSerializer<?> BLOCK_TRANSMUTATION_SERIALIZER() {
        return RegistryRecipeSerializers.BLOCK_TRANSMUTATION_SERIALIZER.get();
    }

    public static RecipeSerializer<?> ALTAR_RECIPE_SERIALIZER() {
        return RegistryRecipeSerializers.ALTAR_RECIPE_SERIALIZER.get();
    }

    public static RecipeSerializer<?> LIQUID_INTERACTION_SERIALIZER() {
        return RegistryRecipeSerializers.LIQUID_INTERACTION_SERIALIZER.get();
    }

    public static RecipeSerializer<?> CUSTOM_CHANGE_WAND_COLOR_SERIALIZER() {
        return RegistryRecipeSerializers.CUSTOM_CHANGE_WAND_COLOR_SERIALIZER.get();
    }

    public static RecipeSerializer<?> CUSTOM_CHANGE_GATEWAY_COLOR_SERIALIZER() {
        return RegistryRecipeSerializers.CUSTOM_CHANGE_GATEWAY_COLOR_SERIALIZER.get();
    }

}
