/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.datagen.data.recipes.vanilla;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.lib.ItemsAS;
import hellfirepvp.astralsorcery.common.lib.RecipeSerializersAS;
import hellfirepvp.astralsorcery.datagen.data.recipes.builder.ResultCookingRecipeBuilder;
import hellfirepvp.astralsorcery.datagen.data.recipes.builder.SimpleShapedRecipeBuilder;
import hellfirepvp.astralsorcery.datagen.data.recipes.builder.SimpleShapelessRecipeBuilder;
import hellfirepvp.astralsorcery.datagen.data.recipes.builder.StoneCuttingRecipeBuilder;
import net.minecraft.data.recipes.SpecialRecipeBuilder;
import net.minecraft.data.recipes.FinishedRecipe; // IFinishedRecipe -> FinishedRecipe
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.tags.ItemTags;
import net.minecraftforge.common.Tags;

import java.util.function.Consumer;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: VanillaTypedRecipeProvider
 * Created by HellFirePvP
 * Date: 07.03.2020 / 18:09
 */
public class VanillaTypedRecipeProvider {

    public static void registerStoneCutterRecipes(Consumer<FinishedRecipe> registrar) {
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.MARBLE_RAW.get()), BlocksAS.MARBLE_ARCH.get())
                .build(registrar);
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.MARBLE_RAW.get()), BlocksAS.MARBLE_BRICKS.get())
                .build(registrar);
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.MARBLE_RAW.get()), BlocksAS.MARBLE_CHISELED.get())
                .build(registrar);
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.MARBLE_RAW.get()), BlocksAS.MARBLE_ENGRAVED.get())
                .build(registrar);
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.MARBLE_RAW.get()), BlocksAS.MARBLE_PILLAR.get())
                .build(registrar);
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.MARBLE_RAW.get()), BlocksAS.MARBLE_RUNED.get())
                .build(registrar);
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.MARBLE_RAW.get()), BlocksAS.MARBLE_SLAB.get(), 2)
                .build(registrar);
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.MARBLE_RAW.get()), BlocksAS.MARBLE_STAIRS.get())
                .build(registrar);
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.MARBLE_BRICKS.get()), BlocksAS.MARBLE_SLAB.get(), 2)
                .build(registrar, AstralSorcery.key("marble_slab_from_bricks"));
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.MARBLE_BRICKS.get()), BlocksAS.MARBLE_STAIRS.get())
                .build(registrar, AstralSorcery.key("marble_stairs_from_bricks"));

        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.BLACK_MARBLE_RAW.get()), BlocksAS.BLACK_MARBLE_ARCH.get())
                .build(registrar);
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.BLACK_MARBLE_RAW.get()), BlocksAS.BLACK_MARBLE_BRICKS.get())
                .build(registrar);
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.BLACK_MARBLE_RAW.get()), BlocksAS.BLACK_MARBLE_CHISELED.get())
                .build(registrar);
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.BLACK_MARBLE_RAW.get()), BlocksAS.BLACK_MARBLE_ENGRAVED.get())
                .build(registrar);
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.BLACK_MARBLE_RAW.get()), BlocksAS.BLACK_MARBLE_PILLAR.get())
                .build(registrar);
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.BLACK_MARBLE_RAW.get()), BlocksAS.BLACK_MARBLE_RUNED.get())
                .build(registrar);
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.BLACK_MARBLE_RAW.get()), BlocksAS.BLACK_MARBLE_SLAB.get(), 2)
                .build(registrar);
        StoneCuttingRecipeBuilder.stoneCuttingRecipe(Ingredient.of(BlocksAS.BLACK_MARBLE_RAW.get()), BlocksAS.BLACK_MARBLE_STAIRS.get())
                .build(registrar);
    }

    public static void registerShapedRecipes(Consumer<FinishedRecipe> registrar) {
        SimpleShapedRecipeBuilder.shapedRecipe(ItemsAS.TOME.get())
                .patternLine(" P ")
                .patternLine("ABA")
                .patternLine(" A ")
                .key('A', ItemsAS.AQUAMARINE.get())
                .key('B', Items.BOOK)
                .key('P', ItemsAS.PARCHMENT.get())
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(ItemsAS.PARCHMENT.get(), 4)
                .patternLine(" P ")
                .patternLine("PAP")
                .patternLine(" P ")
                .key('A', ItemsAS.AQUAMARINE.get())
                .key('P', Items.PAPER)
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(ItemsAS.WAND.get())
                .patternLine(" AE")
                .patternLine(" MA")
                .patternLine("M  ")
                .key('A', ItemsAS.AQUAMARINE.get())
                .key('M', BlocksAS.MARBLE_RAW.get())
                .key('E', Tags.Items.ENDER_PEARLS)
                .build(registrar);

        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.MARBLE_ARCH.get(), 2)
                .patternLine("MM")
                .key('M', BlocksAS.MARBLE_RAW.get())
                .subDirectory("marble")
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.MARBLE_BRICKS.get(), 4)
                .patternLine("MM")
                .patternLine("MM")
                .key('M', BlocksAS.MARBLE_RAW.get())
                .subDirectory("marble")
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.MARBLE_CHISELED.get(), 4)
                .patternLine(" M ")
                .patternLine("M M")
                .patternLine(" M ")
                .key('M', BlocksAS.MARBLE_RAW.get())
                .subDirectory("marble")
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.MARBLE_ENGRAVED.get(), 5)
                .patternLine(" M ")
                .patternLine("MMM")
                .patternLine(" M ")
                .key('M', BlocksAS.MARBLE_RAW.get())
                .subDirectory("marble")
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.MARBLE_PILLAR.get(), 2)
                .patternLine("M")
                .patternLine("M")
                .key('M', BlocksAS.MARBLE_RAW.get())
                .subDirectory("marble")
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.MARBLE_RUNED.get(), 3)
                .patternLine("MCM")
                .key('M', BlocksAS.MARBLE_RAW.get())
                .key('C', BlocksAS.MARBLE_CHISELED.get())
                .subDirectory("marble")
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.MARBLE_SLAB.get(), 6)
                .patternLine("MMM")
                .key('M', BlocksAS.MARBLE_RAW.get())
                .subDirectory("marble")
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.MARBLE_SLAB.get(), 6)
                .patternLine("MMM")
                .key('M', BlocksAS.MARBLE_BRICKS.get())
                .subDirectory("marble")
                .build(registrar, AstralSorcery.key("marble_slab_from_bricks"));
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.MARBLE_STAIRS.get(), 8)
                .patternLine("M  ")
                .patternLine("MM ")
                .patternLine("MMM")
                .key('M', BlocksAS.MARBLE_RAW.get())
                .subDirectory("marble")
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.MARBLE_STAIRS.get(), 8)
                .patternLine("M  ")
                .patternLine("MM ")
                .patternLine("MMM")
                .key('M', BlocksAS.MARBLE_BRICKS.get())
                .subDirectory("marble")
                .build(registrar, AstralSorcery.key("marble_stairs_from_bricks"));

        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.BLACK_MARBLE_RAW.get(), 8)
                .patternLine("MMM")
                .patternLine("MCM")
                .patternLine("MMM")
                .key('M', BlocksAS.MARBLE_RAW.get())
                .key('C', ItemTags.COALS)
                .subDirectory("black_marble")
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.BLACK_MARBLE_ARCH.get(), 2)
                .patternLine("MM")
                .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                .subDirectory("black_marble")
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.BLACK_MARBLE_BRICKS.get(), 4)
                .patternLine("MM")
                .patternLine("MM")
                .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                .subDirectory("black_marble")
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.BLACK_MARBLE_CHISELED.get(), 4)
                .patternLine(" M ")
                .patternLine("M M")
                .patternLine(" M ")
                .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                .subDirectory("black_marble")
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.BLACK_MARBLE_ENGRAVED.get(), 5)
                .patternLine(" M ")
                .patternLine("MMM")
                .patternLine(" M ")
                .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                .subDirectory("black_marble")
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.BLACK_MARBLE_PILLAR.get(), 2)
                .patternLine("M")
                .patternLine("M")
                .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                .subDirectory("black_marble")
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.BLACK_MARBLE_RUNED.get(), 3)
                .patternLine("MCM")
                .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                .key('C', BlocksAS.BLACK_MARBLE_CHISELED.get())
                .subDirectory("black_marble")
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.BLACK_MARBLE_SLAB.get(), 6)
                .patternLine("MMM")
                .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                .subDirectory("black_marble")
                .build(registrar);
        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.BLACK_MARBLE_STAIRS.get(), 8)
                .patternLine("M  ")
                .patternLine("MM ")
                .patternLine("MMM")
                .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                .subDirectory("black_marble")
                .build(registrar);

        SimpleShapedRecipeBuilder.shapedRecipe(BlocksAS.STARMETAL.get())
                .patternLine("III")
                .patternLine("III")
                .patternLine("III")
                .key('I', ItemsAS.STARMETAL_INGOT.get())
                .build(registrar);
        SimpleShapelessRecipeBuilder.shapelessRecipe(ItemsAS.STARMETAL_INGOT.get(), 9)
                .addIngredient(BlocksAS.STARMETAL.get())
                .build(registrar);
    }

    public static void registerCookingRecipes(Consumer<FinishedRecipe> registrar) {
        ResultCookingRecipeBuilder.smeltingRecipe(Ingredient.of(BlocksAS.STARMETAL_ORE.get()), new ItemStack(ItemsAS.STARMETAL_INGOT.get()), 1.8F, 200)
                .build(registrar);
        ResultCookingRecipeBuilder.smeltingRecipe(Ingredient.of(BlocksAS.AQUAMARINE_SAND_ORE.get()), new ItemStack(ItemsAS.AQUAMARINE.get(), 4), 1.8F, 200)
                .build(registrar);

        ResultCookingRecipeBuilder.blastingRecipe(Ingredient.of(BlocksAS.STARMETAL_ORE.get()), new ItemStack(ItemsAS.STARMETAL_INGOT.get()), 2.5F, 80)
                .build(registrar);
        ResultCookingRecipeBuilder.blastingRecipe(Ingredient.of(BlocksAS.AQUAMARINE_SAND_ORE.get()), new ItemStack(ItemsAS.AQUAMARINE.get(), 3), 0.2F, 40)
                .build(registrar);
    }

    public static void registerCustomRecipes(Consumer<FinishedRecipe> registrar) {
        SpecialRecipeBuilder.special((net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer<?>) RecipeSerializersAS.CUSTOM_CHANGE_WAND_COLOR_SERIALIZER())
                .save(registrar, RecipeSerializersAS.CUSTOM_CHANGE_WAND_COLOR.toString());

        SpecialRecipeBuilder.special((net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer<?>) RecipeSerializersAS.CUSTOM_CHANGE_GATEWAY_COLOR_SERIALIZER())
                .save(registrar, RecipeSerializersAS.CUSTOM_CHANGE_GATEWAY_COLOR.toString());
    }
}
