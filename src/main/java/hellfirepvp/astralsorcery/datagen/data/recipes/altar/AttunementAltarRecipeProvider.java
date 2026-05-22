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
import hellfirepvp.astralsorcery.common.item.ItemResonator;
import hellfirepvp.astralsorcery.common.lib.*;
import hellfirepvp.astralsorcery.common.registry.RegistryFluids;
import hellfirepvp.astralsorcery.common.registry.RegistryRecipeTypes;
import hellfirepvp.astralsorcery.common.util.NameUtil;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.tags.ItemTags;
import net.minecraftforge.common.Tags;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.function.Consumer;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: AttunementAltarRecipeProvider
 * Created by HellFirePvP
 * Date: 07.04.2020 / 19:54
 */
public class AttunementAltarRecipeProvider {

    public static void registerAltarRecipes(Consumer<FinishedRecipe> registrar) {
        registerRecipes(registrar);
    }

    private static void registerRecipes(Consumer<FinishedRecipe> registrar) {
        SimpleAltarRecipeBuilder.ofType(AltarRecipeTypeHandler.ALTAR_UPGRADE_CONSTELLATION)
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.ALTAR_CONSTELLATION.get()), AltarType.ATTUNEMENT)
                .setStarlightRequirement(0.7F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("S   S")
                        .patternLine(" A A ")
                        .patternLine(" MCM ")
                        .patternLine(" PIP ")
                        .patternLine("M   M")
                        .key('C', new CrystalIngredient(false, false))
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('I', TagsAS.Items.INGOTS_STARMETAL)
                        .key('A', ItemsAS.AQUAMARINE.get())
                        .key('M', BlocksAS.MARBLE_CHISELED.get())
                        .key('P', BlocksAS.MARBLE_PILLAR.get())
                )
                .addOutput(BlocksAS.ALTAR_CONSTELLATION.get())
                .build(registrar);

        ResourceLocation resonate = ForgeRegistries.ITEMS.getKey(ItemsAS.RESONATOR.get());
        SimpleAltarRecipeBuilder.ofType(AltarRecipeTypeHandler.NBT_COPY)
                .createRecipe(NameUtil.suffixPath(resonate, "_upgrade_domic"), AltarType.ATTUNEMENT)
                .modify(recipe -> recipe.addNBTCopyMatchIngredient(ItemsAS.RESONATOR.get()))
                .setStarlightRequirement(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("I   I")
                        .patternLine(" I I ")
                        .patternLine(" GRG ")
                        .patternLine(" S S ")
                        .patternLine("S   S")
                        .key('I', ItemsAS.ILLUMINATION_POWDER.get())
                        .key('G', ItemsAS.GLASS_LENS.get())
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('R', ItemsAS.RESONATOR.get())
                )
                .addOutput(ItemResonator.setCurrentUpgradeUnsafe(
                        ItemResonator.setUpgradeUnlocked(new ItemStack(ItemsAS.RESONATOR.get()),
                                ItemResonator.ResonatorUpgrade.STARLIGHT,
                                ItemResonator.ResonatorUpgrade.AREA_SIZE),
                        ItemResonator.ResonatorUpgrade.AREA_SIZE))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.TELESCOPE.get()), AltarType.ATTUNEMENT)
                .setStarlightRequirement(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine(" T ")
                        .patternLine("GPG")
                        .patternLine("SSS")
                        .key('T', ItemsAS.HAND_TELESCOPE.get())
                        .key('G', Tags.Items.INGOTS_GOLD)
                        .key('P', ItemTags.PLANKS)
                        .key('S', Tags.Items.RODS_WOODEN)
                )
                .addOutput(BlocksAS.TELESCOPE.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.CELESTIAL_GATEWAY.get()), AltarType.ATTUNEMENT)
                .setStarlightRequirement(0.7F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("S   S")
                        .patternLine("  N  ")
                        .patternLine(" LCL ")
                        .patternLine(" RSR ")
                        .patternLine("G   G")
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('G', Tags.Items.INGOTS_GOLD)
                        .key('R', BlocksAS.MARBLE_RUNED.get())
                        .key('C', new CrystalIngredient(false, false))
                        .key('L', ItemsAS.GLASS_LENS.get())
                        .key('N', ItemsAS.NOCTURNAL_POWDER.get())
                )
                .addOutput(BlocksAS.CELESTIAL_GATEWAY.get())
                .addAltarEffect(RegistryRecipeTypes.GATEWAY_EDGE.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.RITUAL_PEDESTAL.get()), AltarType.ATTUNEMENT)
                .setStarlightRequirement(0.7F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("G   G")
                        .patternLine(" MCM ")
                        .patternLine(" PLP ")
                        .patternLine(" RRR ")
                        .patternLine("P   P")
                        .key('C', new CrystalIngredient(false, false))
                        .key('L', RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                        .key('G', Tags.Items.INGOTS_GOLD)
                        .key('M', BlocksAS.MARBLE_CHISELED.get())
                        .key('P', BlocksAS.MARBLE_PILLAR.get())
                        .key('R', BlocksAS.MARBLE_RUNED.get())
                )
                .addOutput(BlocksAS.RITUAL_PEDESTAL.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.ofType(AltarRecipeTypeHandler.CRYSTAL_SET_COUNT)
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.LENS.get()), AltarType.ATTUNEMENT)
                .setStarlightRequirement(0.3F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("     ")
                        .patternLine(" ALA ")
                        .patternLine(" LCL ")
                        .patternLine(" WGW ")
                        .patternLine("R   R")
                        .key('C', new CrystalIngredient(false, false))
                        .key('A', ItemsAS.AQUAMARINE.get())
                        .key('L', ItemsAS.GLASS_LENS.get())
                        .key('W', BlocksAS.INFUSED_WOOD_ENGRAVED.get())
                        .key('G', Tags.Items.INGOTS_GOLD)
                        .key('R', BlocksAS.MARBLE_RUNED.get())
                )
                .addOutput(BlocksAS.LENS.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.ATTUNEMENT_ALTAR.get()), AltarType.ATTUNEMENT)
                .setStarlightRequirement(0.8F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("A   A")
                        .patternLine("  C  ")
                        .patternLine(" M M ")
                        .patternLine(" RSR ")
                        .patternLine("R   R")
                        .key('C', new CrystalIngredient(false, false))
                        .key('A', ItemsAS.AQUAMARINE.get())
                        .key('M', TagsAS.Items.INGOTS_STARMETAL)
                        .key('S', BlocksAS.SPECTRAL_RELAY.get())
                        .key('R', BlocksAS.MARBLE_RUNED.get())
                )
                .addOutput(BlocksAS.ATTUNEMENT_ALTAR.get())
                .addAltarEffect(RegistryRecipeTypes.ALTAR_DEFAULT_SPARKLE.get())
                .addAltarEffect(RegistryRecipeTypes.ALTAR_DEFAULT_LIGHTBEAM.get())
                .addAltarEffect(RegistryRecipeTypes.PILLAR_SPARKLE.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.PERK_SEAL.get()), AltarType.ATTUNEMENT)
                .setStarlightRequirement(0.1F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("N   N")
                        .patternLine("     ")
                        .patternLine(" SLS ")
                        .patternLine("     ")
                        .patternLine("N   N")
                        .key('N', ItemsAS.NOCTURNAL_POWDER.get())
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('L', ItemsAS.GLASS_LENS.get())
                )
                .addOutput(new ItemStack(ItemsAS.PERK_SEAL.get(), 4))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.KNOWLEDGE_SHARE.get()), AltarType.ATTUNEMENT)
                .setStarlightRequirement(0.7F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("I   I")
                        .patternLine("  F  ")
                        .patternLine(" SPS ")
                        .patternLine("  B  ")
                        .patternLine("I   I")
                        .key('I', ItemsAS.ILLUMINATION_POWDER.get())
                        .key('F', Tags.Items.FEATHERS)
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('P', ItemsAS.PARCHMENT.get())
                        .key('B', Tags.Items.DYES_BLACK)
                )
                .addOutput(ItemsAS.KNOWLEDGE_SHARE.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.GRAPPLE_WAND.get()), AltarType.ATTUNEMENT)
                .setStarlightRequirement(0.6F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("     ")
                        .patternLine("  SB ")
                        .patternLine(" BR  ")
                        .patternLine(" R   ")
                        .patternLine("R    ")
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('B', Tags.Items.DYES_BLUE)
                        .key('R', BlocksAS.MARBLE_RUNED.get())
                )
                .addOutput(ItemsAS.GRAPPLE_WAND.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.ARCHITECT_WAND.get()), AltarType.ATTUNEMENT)
                .setStarlightRequirement(0.6F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("     ")
                        .patternLine("  SP ")
                        .patternLine(" PRS ")
                        .patternLine(" R   ")
                        .patternLine("R    ")
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('P', Tags.Items.DYES_PURPLE)
                        .key('R', BlocksAS.MARBLE_RUNED.get())
                )
                .addOutput(ItemsAS.ARCHITECT_WAND.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.EXCHANGE_WAND.get()), AltarType.ATTUNEMENT)
                .setStarlightRequirement(0.6F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("     ")
                        .patternLine("  SD ")
                        .patternLine(" DR  ")
                        .patternLine(" R   ")
                        .patternLine("R    ")
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('D', Tags.Items.GEMS_DIAMOND)
                        .key('R', BlocksAS.MARBLE_RUNED.get())
                )
                .addOutput(ItemsAS.EXCHANGE_WAND.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.BLINK_WAND.get()), AltarType.ATTUNEMENT)
                .setStarlightRequirement(0.6F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("     ")
                        .patternLine("  E  ")
                        .patternLine(" ERS ")
                        .patternLine(" RD  ")
                        .patternLine("R    ")
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('D', Tags.Items.GEMS_DIAMOND)
                        .key('E', Tags.Items.ENDER_PEARLS)
                        .key('R', BlocksAS.MARBLE_RUNED.get())
                )
                .addOutput(ItemsAS.BLINK_WAND.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.LINKING_TOOL.get()), AltarType.ATTUNEMENT)
                .setStarlightRequirement(0.3F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("     ")
                        .patternLine(" SA  ")
                        .patternLine(" SCA ")
                        .patternLine(" LSS ")
                        .patternLine("L    ")
                        .key('C', new CrystalIngredient(false, false))
                        .key('S', Tags.Items.RODS_WOODEN)
                        .key('L', ItemTags.LOGS)
                        .key('A', ItemsAS.AQUAMARINE.get())
                )
                .addOutput(ItemsAS.LINKING_TOOL.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.SHIFTING_STAR.get()), AltarType.ATTUNEMENT)
                .setStarlightRequirement(0.8F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("A   A")
                        .patternLine(" S S ")
                        .patternLine(" ILI ")
                        .patternLine(" S S ")
                        .patternLine("A   A")
                        .key('L', RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                        .key('I', ItemsAS.ILLUMINATION_POWDER.get())
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('A', ItemsAS.AQUAMARINE.get())
                )
                .addOutput(ItemsAS.SHIFTING_STAR.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.CHISEL.get()), AltarType.ATTUNEMENT)
                .setStarlightRequirement(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("     ")
                        .patternLine("  GS ")
                        .patternLine("  PG ")
                        .patternLine(" P   ")
                        .patternLine("G    ")
                        .key('S', TagsAS.Items.INGOTS_STARMETAL)
                        .key('G', Tags.Items.NUGGETS_GOLD)
                        .key('P', BlocksAS.INFUSED_WOOD_PLANKS.get())
                )
                .addOutput(ItemsAS.CHISEL.get())
                .build(registrar);
    }
}
