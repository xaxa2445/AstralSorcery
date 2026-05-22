/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.datagen.data.recipes.altar;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.block.tile.altar.AltarType;
import hellfirepvp.astralsorcery.common.crafting.builder.SimpleAltarRecipeBuilder;
import hellfirepvp.astralsorcery.common.crafting.helper.ingredient.CrystalIngredient;
import hellfirepvp.astralsorcery.common.crafting.recipe.altar.AltarRecipeGrid;
import hellfirepvp.astralsorcery.common.crafting.recipe.altar.AltarRecipeTypeHandler;
import hellfirepvp.astralsorcery.common.item.ItemResonator;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.lib.ItemsAS;
import hellfirepvp.astralsorcery.common.registry.RegistryFluids;
import net.minecraft.data.recipes.FinishedRecipe; // IFinishedRecipe -> FinishedRecipe
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.tags.ItemTags;
import net.minecraftforge.common.Tags;
import net.minecraftforge.registries.ForgeRegistries; // Necesario para obtener las llaves

import java.util.function.Consumer;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: DiscoveryAltarRecipeProvider
 * Created by HellFirePvP
 * Date: 07.03.2020 / 18:10
 */
public class DiscoveryAltarRecipeProvider {

    public static void registerAltarRecipes(Consumer<FinishedRecipe> registrar) {
        registerRecipes(registrar);
        registerBuildingBlockRecipes(registrar);
    }

    private static void registerRecipes(Consumer<FinishedRecipe> registrar) {
        SimpleAltarRecipeBuilder.ofType(AltarRecipeTypeHandler.ALTAR_UPGRADE_ATTUNEMENT)
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.ALTAR_ATTUNEMENT.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.7F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("PCP")
                        .patternLine("ELE")
                        .patternLine("P P")
                        .key('C', new CrystalIngredient(false, false))
                        .key('L', RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                        .key('E', BlocksAS.MARBLE_CHISELED.get())
                        .key('P', BlocksAS.MARBLE_PILLAR.get())
                )
                .addOutput(BlocksAS.ALTAR_ATTUNEMENT.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.WAND.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" AE")
                        .patternLine(" MA")
                        .patternLine("M  ")
                        .key('A', ItemsAS.AQUAMARINE.get())
                        .key('E', Tags.Items.ENDER_PEARLS)
                        .key('M', BlocksAS.MARBLE_RAW.get())
                )
                .addOutput(ItemsAS.WAND.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.HAND_TELESCOPE.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.2F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" SL")
                        .patternLine("SGS")
                        .patternLine("PS ")
                        .key('S', Tags.Items.RODS_WOODEN)
                        .key('L', ItemsAS.GLASS_LENS.get())
                        .key('G', Tags.Items.INGOTS_GOLD)
                        .key('P', ItemTags.PLANKS)
                )
                .addOutput(ItemsAS.HAND_TELESCOPE.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.RESONATOR.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.15F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" A ")
                        .patternLine("MLM")
                        .patternLine("IGI")
                        .key('A', ItemsAS.AQUAMARINE.get())
                        .key('M', BlocksAS.MARBLE_RAW.get())
                        .key('L', RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                        .key('G', Tags.Items.INGOTS_GOLD)
                        .key('I', BlocksAS.INFUSED_WOOD.get())
                )
                .addOutput(ItemResonator.setCurrentUpgradeUnsafe(
                        ItemResonator.setUpgradeUnlocked(new ItemStack(ItemsAS.RESONATOR.get()),
                                ItemResonator.ResonatorUpgrade.STARLIGHT),
                        ItemResonator.ResonatorUpgrade.STARLIGHT))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.TOME.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" P ")
                        .patternLine("ABA")
                        .patternLine(" A ")
                        .key('A', ItemsAS.AQUAMARINE.get())
                        .key('B', Items.BOOK)
                        .key('P', ItemsAS.PARCHMENT.get())
                )
                .addOutput(ItemsAS.TOME.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.PARCHMENT.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" P ")
                        .patternLine("PAP")
                        .patternLine(" P ")
                        .key('A', ItemsAS.AQUAMARINE.get())
                        .key('P', Items.PAPER)
                )
                .addOutput(ItemsAS.PARCHMENT.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.GLASS_LENS.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.2F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" P ")
                        .patternLine("PAP")
                        .patternLine(" P ")
                        .key('A', Tags.Items.GLASS_PANES)
                        .key('P', ItemsAS.AQUAMARINE.get())
                )
                .addOutput(ItemsAS.GLASS_LENS.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.SPECTRAL_RELAY.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.2F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("NGN")
                        .patternLine("PMP")
                        .key('N', Tags.Items.NUGGETS_GOLD)
                        .key('G', ItemsAS.GLASS_LENS.get())
                        .key('P', ItemTags.PLANKS)
                        .key('M', BlocksAS.MARBLE_RAW.get())
                )
                .addOutput(BlocksAS.SPECTRAL_RELAY.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.WELL.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.2F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("R R")
                        .patternLine("CZC")
                        .patternLine("ARA")
                        .key('A', ItemsAS.AQUAMARINE.get())
                        .key('R', BlocksAS.MARBLE_RUNED.get())
                        .key('C', BlocksAS.MARBLE_CHISELED.get())
                        .key('Z', new CrystalIngredient(false, false))
                )
                .addOutput(BlocksAS.WELL.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.ILLUMINATOR.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.8F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("RIR")
                        .patternLine("A A")
                        .patternLine("RIR")
                        .key('A', ItemsAS.AQUAMARINE.get())
                        .key('R', BlocksAS.MARBLE_RUNED.get())
                        .key('I', ItemsAS.ILLUMINATION_POWDER.get())
                )
                .addOutput(BlocksAS.ILLUMINATOR.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.ILLUMINATION_POWDER.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.4F)
                .multiplyDuration(0.6F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" G ")
                        .patternLine("GAG")
                        .patternLine(" G ")
                        .key('A', ItemsAS.AQUAMARINE.get())
                        .key('G', Tags.Items.DUSTS_GLOWSTONE)
                )
                .addOutput(new ItemStack(ItemsAS.ILLUMINATION_POWDER.get(), 16))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.NOCTURNAL_POWDER.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.8F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" D ")
                        .patternLine("CPC")
                        .patternLine(" B ")
                        .key('C', ItemTags.COALS)
                        .key('B', Tags.Items.DYES_BLUE)
                        .key('D', Tags.Items.DYES_BLACK)
                        .key('P', ItemsAS.ILLUMINATION_POWDER.get())
                )
                .addOutput(new ItemStack(ItemsAS.NOCTURNAL_POWDER.get(), 4))
                .build(registrar);


        SimpleAltarRecipeBuilder.ofType(AltarRecipeTypeHandler.CONSTELLATION_CRYSTAL_MERGE)
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.CRYSTAL_AXE.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.5F)
                .multiplyDuration(1.75F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("CC")
                        .patternLine("CS")
                        .patternLine(" S")
                        .key('S', Tags.Items.RODS_WOODEN)
                        .key('C', new CrystalIngredient(false, false))
                )
                .addOutput(ItemsAS.CRYSTAL_AXE.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.ofType(AltarRecipeTypeHandler.CONSTELLATION_CRYSTAL_MERGE)
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.CRYSTAL_PICKAXE.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.5F)
                .multiplyDuration(1.75F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("CCC")
                        .patternLine(" S ")
                        .patternLine(" S ")
                        .key('S', Tags.Items.RODS_WOODEN)
                        .key('C', new CrystalIngredient(false, false))
                )
                .addOutput(ItemsAS.CRYSTAL_PICKAXE.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.ofType(AltarRecipeTypeHandler.CONSTELLATION_CRYSTAL_MERGE)
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.CRYSTAL_SHOVEL.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.5F)
                .multiplyDuration(1.75F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("C")
                        .patternLine("S")
                        .patternLine("S")
                        .key('S', Tags.Items.RODS_WOODEN)
                        .key('C', new CrystalIngredient(false, false))
                )
                .addOutput(ItemsAS.CRYSTAL_SHOVEL.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.ofType(AltarRecipeTypeHandler.CONSTELLATION_CRYSTAL_MERGE)
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.CRYSTAL_SWORD.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.5F)
                .multiplyDuration(1.75F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("C")
                        .patternLine("C")
                        .patternLine("S")
                        .key('S', Tags.Items.RODS_WOODEN)
                        .key('C', new CrystalIngredient(false, false))
                )
                .addOutput(ItemsAS.CRYSTAL_SWORD.get())
                .build(registrar);
    }

    private static void registerBuildingBlockRecipes(Consumer<FinishedRecipe> registrar) {
        /*****************************************************************************
         * Infused wood
         *****************************************************************************/
        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.INFUSED_WOOD_ARCH.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("PP")
                        .key('P', BlocksAS.INFUSED_WOOD_PLANKS.get())
                )
                .addOutput(new ItemStack(BlocksAS.INFUSED_WOOD_ARCH.get(), 2))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.INFUSED_WOOD_COLUMN.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("P")
                        .patternLine("P")
                        .key('P', BlocksAS.INFUSED_WOOD_PLANKS.get())
                )
                .addOutput(new ItemStack(BlocksAS.INFUSED_WOOD_COLUMN.get(), 2))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.INFUSED_WOOD_ENGRAVED.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" P ")
                        .patternLine("P P")
                        .patternLine(" P ")
                        .key('P', BlocksAS.INFUSED_WOOD_PLANKS.get())
                )
                .addOutput(new ItemStack(BlocksAS.INFUSED_WOOD_ENGRAVED.get(), 4))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.INFUSED_WOOD_ENRICHED.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" P ")
                        .patternLine("PAP")
                        .patternLine(" P ")
                        .key('P', BlocksAS.INFUSED_WOOD_PLANKS.get())
                        .key('A', ItemsAS.AQUAMARINE.get())
                )
                .addOutput(new ItemStack(BlocksAS.INFUSED_WOOD_ENRICHED.get(), 4))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.INFUSED_WOOD_PLANKS.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("L")
                        .key('L', BlocksAS.INFUSED_WOOD.get())
                )
                .addOutput(new ItemStack(BlocksAS.INFUSED_WOOD_PLANKS.get(), 4))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.INFUSED_WOOD_SLAB.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("PPP")
                        .key('P', BlocksAS.INFUSED_WOOD_PLANKS.get())
                )
                .addOutput(new ItemStack(BlocksAS.INFUSED_WOOD_SLAB.get(), 6))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.INFUSED_WOOD_STAIRS.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("P  ")
                        .patternLine("PP ")
                        .patternLine("PPP")
                        .key('P', BlocksAS.INFUSED_WOOD_PLANKS.get())
                )
                .addOutput(new ItemStack(BlocksAS.INFUSED_WOOD_STAIRS.get(), 8))
                .build(registrar);

        /*****************************************************************************
         * Marble
         *****************************************************************************/
        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.MARBLE_ARCH.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("MM")
                        .key('M', BlocksAS.MARBLE_RAW.get())
                )
                .addOutput(new ItemStack(BlocksAS.MARBLE_ARCH.get(), 2))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.MARBLE_PILLAR.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("M")
                        .patternLine("M")
                        .key('M', BlocksAS.MARBLE_RAW.get())
                )
                .addOutput(new ItemStack(BlocksAS.MARBLE_PILLAR.get(), 2))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.MARBLE_BRICKS.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("MM")
                        .patternLine("MM")
                        .key('M', BlocksAS.MARBLE_RAW.get())
                )
                .addOutput(new ItemStack(BlocksAS.MARBLE_BRICKS.get(), 4))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.MARBLE_CHISELED.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" M ")
                        .patternLine("M M")
                        .patternLine(" M ")
                        .key('M', BlocksAS.MARBLE_RAW.get())
                )
                .addOutput(new ItemStack(BlocksAS.MARBLE_CHISELED.get(), 4))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.MARBLE_ENGRAVED.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" M ")
                        .patternLine("MMM")
                        .patternLine(" M ")
                        .key('M', BlocksAS.MARBLE_RAW.get())
                )
                .addOutput(new ItemStack(BlocksAS.MARBLE_ENGRAVED.get(), 5))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.MARBLE_RUNED.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("MCM")
                        .key('M', BlocksAS.MARBLE_RAW.get())
                        .key('C', BlocksAS.MARBLE_CHISELED.get())
                )
                .addOutput(new ItemStack(BlocksAS.MARBLE_RUNED.get(), 3))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.MARBLE_SLAB.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("MMM")
                        .key('M', BlocksAS.MARBLE_RAW.get())
                )
                .addOutput(new ItemStack(BlocksAS.MARBLE_SLAB.get(), 6))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(AstralSorcery.key("marble_slabs_from_bricks"), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("MMM")
                        .key('M', BlocksAS.MARBLE_BRICKS.get())
                )
                .addOutput(new ItemStack(BlocksAS.MARBLE_SLAB.get(), 6))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.MARBLE_STAIRS.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("M  ")
                        .patternLine("MM ")
                        .patternLine("MMM")
                        .key('M', BlocksAS.MARBLE_RAW.get())
                )
                .addOutput(new ItemStack(BlocksAS.MARBLE_STAIRS.get(), 8))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(AstralSorcery.key("marble_stairs_from_bricks"), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("M  ")
                        .patternLine("MM ")
                        .patternLine("MMM")
                        .key('M', BlocksAS.MARBLE_BRICKS.get())
                )
                .addOutput(new ItemStack(BlocksAS.MARBLE_STAIRS.get(), 8))
                .build(registrar);

        /*****************************************************************************
         * Sooty Marble
         *****************************************************************************/
        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.BLACK_MARBLE_RAW.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("MMM")
                        .patternLine("MCM")
                        .patternLine("MMM")
                        .key('M', BlocksAS.MARBLE_RAW.get())
                        .key('C', ItemTags.COALS)
                )
                .addOutput(new ItemStack(BlocksAS.BLACK_MARBLE_RAW.get(), 8))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.BLACK_MARBLE_PILLAR.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("M")
                        .patternLine("M")
                        .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                )
                .addOutput(new ItemStack(BlocksAS.BLACK_MARBLE_PILLAR.get(), 2))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.BLACK_MARBLE_ARCH.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("MM")
                        .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                )
                .addOutput(new ItemStack(BlocksAS.BLACK_MARBLE_ARCH.get(), 2))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.BLACK_MARBLE_BRICKS.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("MM")
                        .patternLine("MM")
                        .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                )
                .addOutput(new ItemStack(BlocksAS.BLACK_MARBLE_BRICKS.get(), 4))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.BLACK_MARBLE_CHISELED.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" M ")
                        .patternLine("M M")
                        .patternLine(" M ")
                        .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                )
                .addOutput(new ItemStack(BlocksAS.BLACK_MARBLE_CHISELED.get(), 4))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.BLACK_MARBLE_ENGRAVED.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" M ")
                        .patternLine("MMM")
                        .patternLine(" M ")
                        .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                )
                .addOutput(new ItemStack(BlocksAS.BLACK_MARBLE_ENGRAVED.get(), 5))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.BLACK_MARBLE_RUNED.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("MCM")
                        .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                        .key('C', BlocksAS.BLACK_MARBLE_CHISELED.get())
                )
                .addOutput(new ItemStack(BlocksAS.BLACK_MARBLE_RUNED.get(), 3))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.BLACK_MARBLE_SLAB.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("MMM")
                        .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                )
                .addOutput(new ItemStack(BlocksAS.BLACK_MARBLE_SLAB.get(), 6))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.BLACK_MARBLE_STAIRS.get()), AltarType.DISCOVERY)
                .setStarlightRequirement(0.1F)
                .multiplyDuration(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("M  ")
                        .patternLine("MM ")
                        .patternLine("MMM")
                        .key('M', BlocksAS.BLACK_MARBLE_RAW.get())
                )
                .addOutput(new ItemStack(BlocksAS.BLACK_MARBLE_STAIRS.get(), 8))
                .build(registrar);
    }
}
