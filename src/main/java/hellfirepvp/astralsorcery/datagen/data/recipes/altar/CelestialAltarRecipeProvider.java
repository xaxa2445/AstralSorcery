/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.datagen.data.recipes.altar;

import hellfirepvp.astralsorcery.common.block.tile.altar.AltarType;
import hellfirepvp.astralsorcery.common.crafting.builder.SimpleAltarRecipeBuilder;
import hellfirepvp.astralsorcery.common.crafting.helper.ingredient.CrystalIngredient;
import hellfirepvp.astralsorcery.common.crafting.recipe.altar.AltarRecipeGrid;
import hellfirepvp.astralsorcery.common.crafting.recipe.altar.AltarRecipeTypeHandler;
import hellfirepvp.astralsorcery.common.lib.*;
import hellfirepvp.astralsorcery.common.registry.RegistryFluids;
import hellfirepvp.astralsorcery.common.registry.RegistryRecipeTypes;
import hellfirepvp.astralsorcery.common.util.NameUtil;
import net.minecraft.data.recipes.FinishedRecipe; // IFinishedRecipe -> FinishedRecipe
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.tags.ItemTags;
import net.minecraftforge.common.Tags;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.function.Consumer;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: CelestialAltarRecipeProvider
 * Created by HellFirePvP
 * Date: 07.04.2020 / 20:52
 */
public class CelestialAltarRecipeProvider {

    public static void registerAltarRecipes(Consumer<FinishedRecipe> registrar) {
        registerRecipes(registrar);
        registerColoredLensRecipes(registrar);
    }

    private static void registerRecipes(Consumer<FinishedRecipe> registrar) {
        SimpleAltarRecipeBuilder.ofType(AltarRecipeTypeHandler.ALTAR_UPGRADE_TRAIT)
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.ALTAR_RADIANCE.get()), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.8F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("RM MR")
                        .patternLine("ARLRA")
                        .patternLine("  C  ")
                        .patternLine("AR RA")
                        .patternLine("RM MR")
                        .key('C', new CrystalIngredient(false, true))
                        .key('L', ItemsAS.GLASS_LENS.get())
                        .key('A', ItemsAS.RESONATING_GEM.get())
                        .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                        .key('R', BlocksAS.MARBLE_RUNED.get())
                )
                .addOutput(BlocksAS.ALTAR_RADIANCE.get())
                .addAltarEffect(RegistryRecipeTypes.PILLAR_SPARKLE.get()) //doesn't work?
                //misses lots of blue/white random sparkles!
                .addAltarEffect(RegistryRecipeTypes.LUMINESCENCE_FLARE.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.TREE_BEACON.get()), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.6F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("     ")
                        .patternLine(" LRL ")
                        .patternLine(" LSL ")
                        .patternLine(" LFL ")
                        .patternLine("MM MM")
                        .key('R', ItemsAS.RESONATING_GEM.get())
                        .key('L', ItemTags.LEAVES)
                        .key('S', ItemTags.SAPLINGS)
                        .key('F', RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                        .key('M', BlocksAS.MARBLE_RUNED.get())
                )
                .addOutput(BlocksAS.TREE_BEACON.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.REFRACTION_TABLE.get()), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.7F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("D   D")
                        .patternLine("PR RP")
                        .patternLine(" S S ")
                        .patternLine("PBBBP")
                        .patternLine("M   M")
                        .key('S', TagsAS.Items.INGOTS_STARMETAL)
                        .key('R', ItemsAS.RESONATING_GEM.get())
                        .key('M', BlocksAS.MARBLE_RUNED.get())
                        .key('B', BlocksAS.BLACK_MARBLE_RUNED.get())
                        .key('D', Tags.Items.DYES)
                        .key('P', BlocksAS.INFUSED_WOOD_COLUMN.get())
                )
                .addOutput(BlocksAS.REFRACTION_TABLE.get())
                .addAltarEffect(RegistryRecipeTypes.ALTAR_RANDOM_SPARKLE.get())
                .addAltarEffect(RegistryRecipeTypes.ALTAR_DEFAULT_LIGHTBEAM.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.INFUSED_GLASS.get()), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.6F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("S   S")
                        .patternLine("S   S")
                        .patternLine(" GLG ")
                        .patternLine("S   S")
                        .patternLine("S   S")
                        .key('L', TagsAS.Items.COLORED_LENS)
                        .key('G', ItemsAS.GLASS_LENS.get())
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                )
                .addOutput(ItemsAS.INFUSED_GLASS.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.ofType(AltarRecipeTypeHandler.CONSTELLATION_CRYSTAL_AVERAGE)
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.PRISM.get()), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" A A ")
                        .patternLine("GPSPG")
                        .patternLine(" LCL ")
                        .patternLine("EPSPE")
                        .patternLine("RR RR")
                        .key('C', new CrystalIngredient(false, false))
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('A', ItemsAS.RESONATING_GEM.get())
                        .key('L', ItemsAS.GLASS_LENS.get())
                        .key('P', Tags.Items.GLASS_PANES)
                        .key('G', Tags.Items.INGOTS_GOLD)
                        .key('R', BlocksAS.MARBLE_RUNED.get())
                        .key('E', BlocksAS.INFUSED_WOOD_ENGRAVED.get())
                )
                .addOutput(BlocksAS.PRISM.get())
                .build(registrar);

        ResourceLocation amuletKey = ForgeRegistries.ITEMS.getKey(ItemsAS.ENCHANTMENT_AMULET.get());
        SimpleAltarRecipeBuilder.builder()
                .createRecipe(NameUtil.suffixPath(amuletKey, "_init"), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.7F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("     ")
                        .patternLine(" GTG ")
                        .patternLine(" SZS ")
                        .patternLine("S E S")
                        .patternLine(" S S ")
                        .key('G', Tags.Items.INGOTS_GOLD)
                        .key('T', Tags.Items.STRING)
                        .key('E', Items.ENDER_EYE)
                        .key('Z', ItemsAS.SHIFTING_STAR.get())
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                )
                .addOutput(ItemsAS.ENCHANTMENT_AMULET.get())
                .addAltarEffect(RegistryRecipeTypes.LARGE_DUST_SWIRL.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(NameUtil.suffixPath(amuletKey, "_reroll"), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.7F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("     ")
                        .patternLine("  R  ")
                        .patternLine("  A  ")
                        .patternLine("SSLSS")
                        .patternLine("     ")
                        .key('L', RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                        .key('A', ItemsAS.ENCHANTMENT_AMULET.get())
                        .key('R', ItemsAS.RESONATING_GEM.get())
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                )
                .addOutput(ItemsAS.ENCHANTMENT_AMULET.get())
                .addAltarEffect(RegistryRecipeTypes.LARGE_DUST_SWIRL.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.RITUAL_LINK.get()), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" N N ")
                        .patternLine(" NGN ")
                        .patternLine(" LAL ")
                        .patternLine(" PSP ")
                        .patternLine(" P P ")
                        .key('L', ItemsAS.GLASS_LENS.get())
                        .key('P', Tags.Items.GLASS_PANES)
                        .key('G', Tags.Items.INGOTS_GOLD)
                        .key('N', Tags.Items.NUGGETS_GOLD)
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('A', ItemsAS.RESONATING_GEM.get())
                )
                .addOutput(new ItemStack(BlocksAS.RITUAL_LINK.get(), 2))
                .build(registrar);

        SimpleAltarRecipeBuilder.ofType(AltarRecipeTypeHandler.CONSTELLATION_COPY_CRYSTAL)
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.ROCK_COLLECTOR_CRYSTAL.get()), AltarType.CONSTELLATION)
                .modify(recipe -> recipe.setConstellationSlot(12))
                .setStarlightRequirement(0.65F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("SI IS")
                        .patternLine("R   R")
                        .patternLine("  C  ")
                        .patternLine("R   R")
                        .patternLine("SI IS")
                        .key('C', new CrystalIngredient(true, false, false, false))
                        .key('R', ItemsAS.RESONATING_GEM.get())
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('I', ItemsAS.ILLUMINATION_POWDER.get())
                )
                .addOutput(BlocksAS.ROCK_COLLECTOR_CRYSTAL.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.ofType(AltarRecipeTypeHandler.CONSTELLATION_COPY_CRYSTAL)
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.CELESTIAL_COLLECTOR_CRYSTAL.get()), AltarType.CONSTELLATION)
                .modify(recipe -> recipe.setConstellationSlot(12))
                .setStarlightRequirement(0.65F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("SI IS")
                        .patternLine("R   R")
                        .patternLine("  C  ")
                        .patternLine("R   R")
                        .patternLine("SI IS")
                        .key('C', new CrystalIngredient(true, true, false, true))
                        .key('R', ItemsAS.RESONATING_GEM.get())
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('I', ItemsAS.ILLUMINATION_POWDER.get())
                )
                .addOutput(BlocksAS.CELESTIAL_COLLECTOR_CRYSTAL.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.ILLUMINATION_WAND.get()), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.7F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("   I ")
                        .patternLine("  ISI")
                        .patternLine("  RI ")
                        .patternLine(" R   ")
                        .patternLine("R    ")
                        .key('R', BlocksAS.MARBLE_RUNED.get())
                        .key('I', ItemsAS.ILLUMINATION_POWDER.get())
                        .key('S', ItemsAS.SHIFTING_STAR.get())
                )
                .addOutput(ItemsAS.ILLUMINATION_WAND.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.INFUSER.get()), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.3F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("     ")
                        .patternLine("PASAP")
                        .patternLine(" GLG ")
                        .patternLine("PRRRP")
                        .patternLine("PG GP")
                        .key('P', BlocksAS.MARBLE_PILLAR.get())
                        .key('R', BlocksAS.MARBLE_RUNED.get())
                        .key('A', ItemsAS.AQUAMARINE.get())
                        .key('G', Tags.Items.INGOTS_GOLD)
                        .key('L', RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                        .key('S', TagsAS.Items.INGOTS_STARMETAL)
                )
                .addOutput(BlocksAS.INFUSER.get())
                .build(registrar);
    }

    private static void registerColoredLensRecipes(Consumer<FinishedRecipe> registrar) {
        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.COLORED_LENS_SPECTRAL.get()), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.5F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("S   S")
                        .patternLine("  R  ")
                        .patternLine(" ILI ")
                        .patternLine("  R  ")
                        .patternLine("S   S")
                        .key('L', ItemsAS.GLASS_LENS.get())
                        .key('I', ItemsAS.ILLUMINATION_POWDER.get())
                        .key('R', ItemsAS.RESONATING_GEM.get())
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                )
                .addOutput(ItemsAS.COLORED_LENS_SPECTRAL.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.COLORED_LENS_FIRE.get()), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.5F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("B   B")
                        .patternLine("B A B")
                        .patternLine("  L  ")
                        .patternLine("B A B")
                        .patternLine("B   B")
                        .key('L', ItemsAS.GLASS_LENS.get())
                        .key('B', Items.BLAZE_POWDER)
                        .key('A', ItemsAS.AQUAMARINE.get())
                )
                .addOutput(ItemsAS.COLORED_LENS_FIRE.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.COLORED_LENS_BREAK.get()), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.5F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("A   A")
                        .patternLine("  D  ")
                        .patternLine("  L  ")
                        .patternLine("G P G")
                        .patternLine("     ")
                        .key('L', ItemsAS.GLASS_LENS.get())
                        .key('A', ItemsAS.AQUAMARINE.get())
                        .key('G', Tags.Items.INGOTS_GOLD)
                        .key('P', Items.IRON_PICKAXE)
                        .key('D', Tags.Items.GEMS_DIAMOND)
                )
                .addOutput(ItemsAS.COLORED_LENS_BREAK.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.COLORED_LENS_DAMAGE.get()), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.5F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("     ")
                        .patternLine("I D I")
                        .patternLine(" ILI ")
                        .patternLine(" F F ")
                        .patternLine("A   A")
                        .key('L', ItemsAS.GLASS_LENS.get())
                        .key('A', ItemsAS.AQUAMARINE.get())
                        .key('I', Tags.Items.INGOTS_IRON)
                        .key('D', Tags.Items.GEMS_DIAMOND)
                        .key('F', Items.FLINT)
                )
                .addOutput(ItemsAS.COLORED_LENS_DAMAGE.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.COLORED_LENS_GROWTH.get()), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.5F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("AK KA")
                        .patternLine("  A  ")
                        .patternLine(" CLC ")
                        .patternLine("     ")
                        .patternLine("AS SA")
                        .key('L', ItemsAS.GLASS_LENS.get())
                        .key('A', ItemsAS.AQUAMARINE.get())
                        .key('C', Tags.Items.CROPS_CARROT)
                        .key('K', Items.SUGAR_CANE)
                        .key('S', Tags.Items.SEEDS)
                )
                .addOutput(ItemsAS.COLORED_LENS_GROWTH.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.COLORED_LENS_PUSH.get()), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.5F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("G   G")
                        .patternLine("AF FA")
                        .patternLine("  L  ")
                        .patternLine("     ")
                        .patternLine("G   G")
                        .key('L', ItemsAS.GLASS_LENS.get())
                        .key('A', ItemsAS.AQUAMARINE.get())
                        .key('F', Tags.Items.FEATHERS)
                        .key('G', Tags.Items.DUSTS_GLOWSTONE)
                )
                .addOutput(ItemsAS.COLORED_LENS_PUSH.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.COLORED_LENS_REGENERATION.get()), AltarType.CONSTELLATION)
                .setStarlightRequirement(0.5F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("A   A")
                        .patternLine("  T  ")
                        .patternLine("  L  ")
                        .patternLine("S D S")
                        .patternLine("     ")
                        .key('L', ItemsAS.GLASS_LENS.get())
                        .key('A', ItemsAS.AQUAMARINE.get())
                        .key('D', Tags.Items.GEMS_DIAMOND)
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('T', Items.GHAST_TEAR)
                )
                .addOutput(ItemsAS.COLORED_LENS_REGENERATION.get())
                .build(registrar);
    }
}
