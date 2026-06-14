/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.datagen.data.recipes.altar;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.base.Mods;
import hellfirepvp.astralsorcery.common.block.tile.altar.AltarType;
import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import hellfirepvp.astralsorcery.common.constellation.IMajorConstellation;
import hellfirepvp.astralsorcery.common.constellation.IWeakConstellation;
import hellfirepvp.astralsorcery.common.crafting.builder.SimpleAltarRecipeBuilder;
import hellfirepvp.astralsorcery.common.crafting.helper.ingredient.CrystalIngredient;
import hellfirepvp.astralsorcery.common.crafting.recipe.altar.AltarRecipeGrid;
import hellfirepvp.astralsorcery.common.crafting.recipe.altar.AltarRecipeTypeHandler;
import hellfirepvp.astralsorcery.common.crafting.recipe.altar.builtin.ConstellationBaseItemRecipe;
import hellfirepvp.astralsorcery.common.crafting.recipe.altar.builtin.ConstellationBaseNBTCopyRecipe;
import hellfirepvp.astralsorcery.common.item.ItemResonator;
import hellfirepvp.astralsorcery.common.lib.*;
import hellfirepvp.astralsorcery.common.registry.RegistryConstellations;
import hellfirepvp.astralsorcery.common.registry.RegistryFluids;
import hellfirepvp.astralsorcery.common.registry.RegistryRecipeTypes;
import hellfirepvp.astralsorcery.common.util.NameUtil;
import net.minecraft.data.recipes.FinishedRecipe; // IFinishedRecipe -> FinishedRecipe
import net.minecraft.resources.ResourceLocation; // net.minecraft.util -> net.minecraft.resources
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.Tags;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryManager;

import java.util.List;
import java.util.function.Consumer;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RadianceAltarRecipeProvider
 * Created by HellFirePvP
 * Date: 07.03.2020 / 20:57
 */
public class RadianceAltarRecipeProvider {

    public static void registerAltarRecipes(Consumer<FinishedRecipe> registrar) {
        registerRecipes(registrar);
        registerConstellationRecipes(registrar);
    }

    private static void registerRecipes(Consumer<FinishedRecipe> registrar) {
        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(ItemsAS.MANTLE.get()), AltarType.RADIANCE)
                .setStarlightRequirement(0.6F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("     ")
                        .patternLine("R C R")
                        .patternLine("RIAIR")
                        .patternLine("SI IS")
                        .patternLine("S   S")
                        .key('C', new CrystalIngredient(false, false))
                        .key('A', Items.LEATHER_CHESTPLATE)
                        .key('I', ItemsAS.ILLUMINATION_POWDER.get())
                        .key('R', ItemsAS.RESONATING_GEM.get())
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                )
                .addRelayInput(TagsAS.Items.INGOTS_STARMETAL)
                .addRelayInput(TagsAS.Items.DUSTS_STARDUST)
                .addRelayInput(Tags.Items.FEATHERS)
                .addRelayInput(Tags.Items.ENDER_PEARLS)
                .addOutput(ItemsAS.MANTLE.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.ofType(AltarRecipeTypeHandler.NBT_COPY)
                .createRecipe(NameUtil.suffixPath(ForgeRegistries.ITEMS.getKey(ItemsAS.RESONATOR.get()), "_upgrade_ichosic"), AltarType.RADIANCE)
                .modify(recipe -> recipe.addNBTCopyMatchIngredient(ItemsAS.RESONATOR.get()))
                .setFocusConstellation(RegistryConstellations.OCTANS.get())
                .setStarlightRequirement(0.8F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("  I  ")
                        .patternLine("S R S")
                        .patternLine(" SLS ")
                        .patternLine("  S  ")
                        .patternLine(" GGG ")
                        .key('R', ItemsAS.RESONATOR.get())
                        .key('L', RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('I', ItemsAS.ILLUMINATION_POWDER.get())
                        .key('G', ItemsAS.RESONATING_GEM.get())
                )
                .addOutput(ItemResonator.setCurrentUpgradeUnsafe(
                        ItemResonator.setUpgradeUnlocked(new ItemStack(ItemsAS.RESONATOR.get()),
                                ItemResonator.ResonatorUpgrade.STARLIGHT,
                                ItemResonator.ResonatorUpgrade.FLUID_FIELDS),
                        ItemResonator.ResonatorUpgrade.FLUID_FIELDS))
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.FOUNTAIN.get()), AltarType.RADIANCE)
                .setStarlightRequirement(0.5F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("WSSSW")
                        .patternLine("WMCMW")
                        .patternLine("WGRGW")
                        .patternLine(" MRM ")
                        .patternLine("     ")
                        .key('C', new CrystalIngredient(false, false))
                        .key('G', Tags.Items.INGOTS_GOLD)
                        .key('W', BlocksAS.INFUSED_WOOD_PLANKS.get())
                        .key('S', BlocksAS.BLACK_MARBLE_RAW.get())
                        .key('M', TagsAS.Items.INGOTS_STARMETAL)
                        .key('R', ItemsAS.RESONATING_GEM.get())
                )
                .addOutput(BlocksAS.FOUNTAIN.get())
                .addRelayInput(TagsAS.Items.FORGE_GEM_AQUAMARINE)
                .addRelayInput(TagsAS.Items.DUSTS_STARDUST)
                .addRelayInput(TagsAS.Items.FORGE_GEM_AQUAMARINE)
                .addRelayInput(TagsAS.Items.DUSTS_STARDUST)
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.FOUNTAIN_PRIME_LIQUID.get()), AltarType.RADIANCE)
                .setStarlightRequirement(0.7F)
                .setFocusConstellation(RegistryConstellations.OCTANS.get())
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("GSSSG")
                        .patternLine("RG GR")
                        .patternLine(" MLM ")
                        .patternLine(" R R ")
                        .patternLine(" RLR ")
                        .key('R', ItemsAS.RESONATING_GEM.get())
                        .key('G', Tags.Items.INGOTS_GOLD)
                        .key('M', TagsAS.Items.INGOTS_STARMETAL)
                        .key('L', ItemsAS.GLASS_LENS.get())
                        .key('S', BlocksAS.BLACK_MARBLE_RAW.get())
                )
                .addOutput(BlocksAS.FOUNTAIN_PRIME_LIQUID.get())
                .addRelayInput(TagsAS.Items.DUSTS_STARDUST)
                .addRelayInput(TagsAS.Items.DUSTS_STARDUST)
                .addRelayInput(TagsAS.Items.DUSTS_STARDUST)
                .addAltarEffect(RegistryRecipeTypes.LIQUID_BURST.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.FOUNTAIN_PRIME_VORTEX.get()), AltarType.RADIANCE)
                .setStarlightRequirement(0.7F)
                .setFocusConstellation(RegistryConstellations.VICIO.get())
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("GSSSG")
                        .patternLine(" GRG ")
                        .patternLine("M L M")
                        .patternLine("M   M")
                        .patternLine(" M M ")
                        .key('R', ItemsAS.RESONATING_GEM.get())
                        .key('G', Tags.Items.INGOTS_GOLD)
                        .key('M', TagsAS.Items.INGOTS_STARMETAL)
                        .key('L', ItemsAS.GLASS_LENS.get())
                        .key('S', BlocksAS.BLACK_MARBLE_RAW.get())
                )
                .addOutput(BlocksAS.FOUNTAIN_PRIME_VORTEX.get())
                .addRelayInput(ItemsAS.NOCTURNAL_POWDER.get())
                .addRelayInput(TagsAS.Items.DUSTS_STARDUST)
                .addRelayInput(ItemsAS.NOCTURNAL_POWDER.get())
                .addRelayInput(TagsAS.Items.DUSTS_STARDUST)
                .addAltarEffect(RegistryRecipeTypes.VORTEX_PLANE.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.CHALICE.get()), AltarType.RADIANCE)
                .setStarlightRequirement(0.5F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("     ")
                        .patternLine("R   R")
                        .patternLine("RGSGR")
                        .patternLine(" MSM ")
                        .patternLine(" GSG ")
                        .key('R', ItemsAS.RESONATING_GEM.get())
                        .key('G', Tags.Items.INGOTS_GOLD)
                        .key('S', BlocksAS.BLACK_MARBLE_RAW.get())
                        .key('M', TagsAS.Items.INGOTS_STARMETAL)
                )
                .addOutput(BlocksAS.CHALICE.get())
                .addRelayInput(ItemsAS.AQUAMARINE.get())
                .addRelayInput(ItemsAS.AQUAMARINE.get())
                .addRelayInput(ItemsAS.AQUAMARINE.get())
                .addRelayInput(ItemsAS.AQUAMARINE.get())
                .addRelayInput(ItemsAS.AQUAMARINE.get())
                .build(registrar);

        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.BLOCKS.getKey(BlocksAS.OBSERVATORY.get()), AltarType.RADIANCE)
                .setFocusConstellation(RegistryConstellations.LUCERNA.get())
                .setStarlightRequirement(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("  NRL")
                        .patternLine(" NRIR")
                        .patternLine("NRLRN")
                        .patternLine("G RN ")
                        .patternLine("GGG  ")
                        .key('N', Tags.Items.NUGGETS_GOLD)
                        .key('I', ItemsAS.INFUSED_GLASS.get())
                        .key('G', Tags.Items.INGOTS_GOLD)
                        .key('R', BlocksAS.MARBLE_RUNED.get())
                        .key('L', ItemsAS.GLASS_LENS.get())
                )
                .addOutput(BlocksAS.OBSERVATORY.get())
                .addRelayInput(ItemsAS.ILLUMINATION_POWDER.get())
                .addRelayInput(ItemsAS.NOCTURNAL_POWDER.get())
                .addRelayInput(ItemsAS.ILLUMINATION_POWDER.get())
                .addRelayInput(TagsAS.Items.DUSTS_STARDUST)
                .addRelayInput(ItemsAS.ILLUMINATION_POWDER.get())
                .addRelayInput(ItemsAS.NOCTURNAL_POWDER.get())
                .addRelayInput(ItemsAS.ILLUMINATION_POWDER.get())
                .addRelayInput(TagsAS.Items.DUSTS_STARDUST)
                .build(registrar);

        registerShiftingStarRecipe(registrar, RegistryConstellations.AEVITAS.get(), ItemsAS.SHIFTING_STAR_AEVITAS.get());
        registerShiftingStarRecipe(registrar, RegistryConstellations.ARMARA.get(), ItemsAS.SHIFTING_STAR_ARMARA.get());
        registerShiftingStarRecipe(registrar, RegistryConstellations.DISCIDIA.get(), ItemsAS.SHIFTING_STAR_DISCIDIA.get());
        registerShiftingStarRecipe(registrar, RegistryConstellations.VICIO.get(), ItemsAS.SHIFTING_STAR_EVORSIO.get());
        registerShiftingStarRecipe(registrar, RegistryConstellations.VICIO.get(), ItemsAS.SHIFTING_STAR_VICIO.get());
    }

    private static void registerShiftingStarRecipe(Consumer<FinishedRecipe> registrar, IMajorConstellation constellation, Item shiftingStarItem) {
        Ingredient signature = constellation.getConstellationSignatureItems().get(0);
        SimpleAltarRecipeBuilder.builder()
                .createRecipe(ForgeRegistries.ITEMS.getKey(shiftingStarItem), AltarType.RADIANCE)
                .setFocusConstellation(constellation)
                .setStarlightRequirement(0.6F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("  S  ")
                        .patternLine("  C  ")
                        .patternLine("SIBIS")
                        .patternLine("  C  ")
                        .patternLine("  S  ")
                        .key('B', ItemsAS.SHIFTING_STAR.get())
                        .key('I', TagsAS.Items.INGOTS_STARMETAL)
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                        .key('C', signature)
                )
                .addOutput(shiftingStarItem)
                .addRelayInput(signature)
                .addRelayInput(ItemsAS.ILLUMINATION_POWDER.get())
                .addRelayInput(TagsAS.Items.DUSTS_STARDUST)
                .addRelayInput(signature)
                .addRelayInput(ItemsAS.ILLUMINATION_POWDER.get())
                .addRelayInput(TagsAS.Items.DUSTS_STARDUST)
                .addAltarEffect(RegistryRecipeTypes.FOCUS_DUST_SWIRL.get())
                .addAltarEffect(RegistryRecipeTypes.FOCUS_EDGE.get())
                .addAltarEffect(RegistryRecipeTypes.ALTAR_FOCUS_SPARKLE.get())
                .build(registrar);
    }

    private static void registerConstellationRecipes(Consumer<FinishedRecipe> registrar) {
        java.util.List<hellfirepvp.astralsorcery.common.constellation.IConstellation> constellations = java.util.List.of(
                RegistryConstellations.AEVITAS.get(),
                RegistryConstellations.DISCIDIA.get(),
                RegistryConstellations.ARMARA.get(),
                RegistryConstellations.VICIO.get(),
                RegistryConstellations.EVORSIO.get(),
                RegistryConstellations.LUCERNA.get(),
                RegistryConstellations.MINERALIS.get(),
                RegistryConstellations.HOROLOGIUM.get(),
                RegistryConstellations.OCTANS.get(),
                RegistryConstellations.BOOTES.get(),
                RegistryConstellations.FORNAX.get(),
                RegistryConstellations.PELOTRIO.get(),
                RegistryConstellations.GELU.get(),
                RegistryConstellations.ULTERIA.get(),
                RegistryConstellations.ALCARA.get(),
                RegistryConstellations.VORUX.get()
        );
        constellations.forEach(cst -> {
            if (Mods.ASTRAL_SORCERY.owns(cst.getRegistryName())) {
                registerConstellationPaperRecipe(registrar, cst);
                if (cst instanceof IWeakConstellation) {
                    registerMantleRecipe(registrar, (IWeakConstellation) cst);
                }
            }
        });
    }

    private static void registerMantleRecipe(Consumer<FinishedRecipe> registrar, IWeakConstellation constellation) {
        List<Ingredient> signature = constellation.getConstellationSignatureItems();
        if (signature.isEmpty()) {
            throw new IllegalArgumentException("Cannot create a mantle recipe for constellation without signature items: " + constellation.getRegistryName());
        }
        Ingredient center = signature.get(0);


        SimpleAltarRecipeBuilder<ConstellationBaseNBTCopyRecipe> builder = SimpleAltarRecipeBuilder.ofType(AltarRecipeTypeHandler.CONSTELLATION_BASE_NBT_COPY)
                .createRecipe(AstralSorcery.key("mantle_" + constellation.getSimpleName()), AltarType.RADIANCE)
                .modify(recipe ->
                        recipe.setConstellation(constellation)
                                .addNBTCopyMatchIngredient(ItemsAS.MANTLE.get()))
                .setFocusConstellation(constellation)
                .multiplyDuration(1.2F)
                .setStarlightRequirement(0.8F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("  S  ")
                        .patternLine("  L  ")
                        .patternLine("SLMLS")
                        .patternLine("  L  ")
                        .patternLine("  S  ")
                        .key('L', center)
                        .key('M', ItemsAS.MANTLE.get())
                        .key('S', TagsAS.Items.DUSTS_STARDUST))
                .addOutput(ItemsAS.MANTLE.get());
        signature.forEach(builder::addRelayInput);
        builder.build(registrar);
    }

    private static void registerConstellationPaperRecipe(Consumer<FinishedRecipe> registrar, IConstellation constellation) {
        List<Ingredient> signature = constellation.getConstellationSignatureItems();
        if (signature.isEmpty()) {
            throw new IllegalArgumentException("Cannot create a constellation paper recipe for constellation without signature items: " + constellation.getRegistryName());
        }
        Ingredient center = signature.get(0);

        SimpleAltarRecipeBuilder<ConstellationBaseItemRecipe> builder = SimpleAltarRecipeBuilder.ofType(AltarRecipeTypeHandler.CONSTELLATION_ITEM_BASE)
                .createRecipe(AstralSorcery.key("constellation_paper_" + constellation.getSimpleName()), AltarType.RADIANCE)
                .modify(recipe -> recipe.setConstellation(constellation))
                .multiplyDuration(0.7F)
                .setStarlightRequirement(0.4F)
                .setInputs(AltarRecipeGrid.builder()
                        .patternLine("  L  ")
                        .patternLine("  F  ")
                        .patternLine("LSPSL")
                        .patternLine("  B  ")
                        .patternLine("  L  ")
                        .key('L', center)
                        .key('B', Tags.Items.DYES_BLACK)
                        .key('P', ItemsAS.PARCHMENT.get())
                        .key('F', Tags.Items.FEATHERS)
                        .key('S', TagsAS.Items.DUSTS_STARDUST)
                )
                .addOutput(ItemsAS.CONSTELLATION_PAPER.get());
        signature.forEach(builder::addRelayInput);
        builder.build(registrar);
    }

}
