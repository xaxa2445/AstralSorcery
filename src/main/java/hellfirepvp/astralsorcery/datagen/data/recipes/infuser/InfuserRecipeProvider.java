/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.datagen.data.recipes.infuser;

import hellfirepvp.astralsorcery.common.crafting.builder.LiquidInfusionBuilder;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.lib.ItemsAS;
import hellfirepvp.astralsorcery.common.registry.RegistryFluids;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.Tags;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.function.Consumer;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: InfuserRecipeProvider
 * Created by HellFirePvP
 * Date: 07.03.2020 / 21:36
 */
public class InfuserRecipeProvider {

    public static void registerInfuserRecipes(Consumer<FinishedRecipe> registrar) {
        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(ItemsAS.AQUAMARINE.get()))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(ItemsAS.AQUAMARINE.get())
                .setOutput(ItemsAS.RESONATING_GEM.get())
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.GLASS_PANE))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Tags.Items.GLASS_PANES)
                .setOutput(ItemsAS.GLASS_LENS.get())
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.BLOCKS.getKey(Blocks.NETHER_GOLD_ORE))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Blocks.NETHER_GOLD_ORE)
                .setOutput(new ItemStack(Items.GOLD_NUGGET, 21))
                .multiplyDuration(0.6F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.BLOCKS.getKey(Blocks.ANCIENT_DEBRIS))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Blocks.ANCIENT_DEBRIS)
                .setOutput(new ItemStack(Items.NETHERITE_SCRAP, 2))
                .multiplyDuration(0.6F)
                .setFluidConsumptionChance(0.2F)
                .setConsumeMultipleFluids(true)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.SAND))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Tags.Items.SAND)
                .setOutput(Items.CLAY)
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.BLOCKS.getKey(Blocks.DIRT))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Blocks.DIRT)
                .setOutput(Items.GRASS_BLOCK)
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.GUNPOWDER))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Tags.Items.GUNPOWDER)
                .setOutput(Items.GLOWSTONE_DUST)
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.ENDER_PEARL))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Tags.Items.ENDER_PEARLS)
                .setOutput(Items.ENDER_EYE)
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.REDSTONE))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Tags.Items.DUSTS_REDSTONE)
                .setOutput(Items.GUNPOWDER)
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.BONE))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Tags.Items.BONES)
                .setOutput(new ItemStack(Items.BONE_MEAL, 4))
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.BLAZE_ROD))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Tags.Items.RODS_BLAZE)
                .setOutput(new ItemStack(Items.BLAZE_POWDER, 4))
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.SLIME_BALL))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Tags.Items.SLIMEBALLS)
                .setOutput(Items.MAGMA_CREAM)
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.CARROT))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Tags.Items.CROPS_CARROT)
                .setOutput(Items.GOLDEN_CARROT)
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.MELON_SLICE))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Items.MELON_SLICE)
                .setOutput(Items.GLISTERING_MELON_SLICE)
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.IRON_ORE))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Tags.Items.ORES_IRON)
                .setOutput(new ItemStack(Items.IRON_INGOT, 3))
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.GOLD_ORE))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Blocks.GOLD_ORE)
                .setOutput(new ItemStack(Items.GOLD_INGOT, 3))
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.LAPIS_ORE))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Tags.Items.ORES_LAPIS)
                .setOutput(Items.LAPIS_BLOCK)
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.REDSTONE_ORE))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Tags.Items.ORES_REDSTONE)
                .setOutput(Items.REDSTONE_BLOCK)
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.DIAMOND_ORE))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Tags.Items.ORES_DIAMOND)
                .setOutput(new ItemStack(Items.DIAMOND, 5))
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.EMERALD_ORE))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Tags.Items.ORES_EMERALD)
                .setOutput(new ItemStack(Items.EMERALD, 5))
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(Items.GLASS))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(Tags.Items.GLASS)
                .setOutput(Items.ICE)
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.BLOCKS.getKey(BlocksAS.INFUSED_WOOD.get()))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(BlocksAS.INFUSED_WOOD.get())
                .setOutput(BlocksAS.INFUSED_WOOD_INFUSED.get())
                .multiplyDuration(0.5F)
                .setFluidConsumptionChance(0.1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(ItemsAS.CRYSTAL_AXE.get()))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(ItemsAS.CRYSTAL_AXE.get())
                .setOutput(ItemsAS.INFUSED_CRYSTAL_AXE.get())
                .setConsumeMultipleFluids(true)
                .setAcceptChaliceInput(false)
                .setCopyNBTToOutputs(true)
                .setFluidConsumptionChance(1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(ItemsAS.CRYSTAL_PICKAXE.get()))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(ItemsAS.CRYSTAL_PICKAXE.get())
                .setOutput(ItemsAS.INFUSED_CRYSTAL_PICKAXE.get())
                .setConsumeMultipleFluids(true)
                .setAcceptChaliceInput(false)
                .setCopyNBTToOutputs(true)
                .setFluidConsumptionChance(1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(ItemsAS.CRYSTAL_SHOVEL.get()))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(ItemsAS.CRYSTAL_SHOVEL.get())
                .setOutput(ItemsAS.INFUSED_CRYSTAL_SHOVEL.get())
                .setConsumeMultipleFluids(true)
                .setAcceptChaliceInput(false)
                .setCopyNBTToOutputs(true)
                .setFluidConsumptionChance(1F)
                .build(registrar);

        LiquidInfusionBuilder.builder(ForgeRegistries.ITEMS.getKey(ItemsAS.CRYSTAL_SWORD.get()))
                .setLiquidInput(RegistryFluids.LIQUID_STARLIGHT_SOURCE.get())
                .setItemInput(ItemsAS.CRYSTAL_SWORD.get())
                .setOutput(ItemsAS.INFUSED_CRYSTAL_SWORD.get())
                .setConsumeMultipleFluids(true)
                .setAcceptChaliceInput(false)
                .setCopyNBTToOutputs(true)
                .setFluidConsumptionChance(1F)
                .build(registrar);
    }
}
