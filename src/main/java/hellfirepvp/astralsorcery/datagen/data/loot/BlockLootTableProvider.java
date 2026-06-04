/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.datagen.data.loot;

import hellfirepvp.astralsorcery.common.base.Mods;
import hellfirepvp.astralsorcery.common.block.tile.BlockCelestialCrystalCluster;
import hellfirepvp.astralsorcery.common.block.tile.BlockGemCrystalCluster;
import hellfirepvp.astralsorcery.common.lib.ItemsAS;
import hellfirepvp.astralsorcery.common.loot.*;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyExplosionDecay;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Set;
import java.util.stream.Collectors;

import static hellfirepvp.astralsorcery.common.lib.BlocksAS.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: BlockLootTableProvider
 * Created by HellFirePvP
 * Date: 06.03.2020 / 21:50
 */
public class BlockLootTableProvider extends BlockLootSubProvider {

    public BlockLootTableProvider() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        this.dropSelf(MARBLE_ARCH.get());
        this.dropSelf(MARBLE_BRICKS.get());
        this.dropSelf(MARBLE_CHISELED.get());
        this.dropSelf(MARBLE_ENGRAVED.get());
        this.dropSelf(MARBLE_PILLAR.get());
        this.dropSelf(MARBLE_RAW.get());
        this.dropSelf(MARBLE_RUNED.get());
        this.dropSelf(MARBLE_STAIRS.get());
        this.add(MARBLE_SLAB.get(), this::createSlabItemTable);
        this.dropSelf(BLACK_MARBLE_ARCH.get());
        this.dropSelf(BLACK_MARBLE_BRICKS.get());
        this.dropSelf(BLACK_MARBLE_CHISELED.get());
        this.dropSelf(BLACK_MARBLE_ENGRAVED.get());
        this.dropSelf(BLACK_MARBLE_PILLAR.get());
        this.dropSelf(BLACK_MARBLE_RAW.get());
        this.dropSelf(BLACK_MARBLE_RUNED.get());
        this.dropSelf(BLACK_MARBLE_STAIRS.get());
        this.add(BLACK_MARBLE_SLAB.get(), this::createSlabItemTable);
        this.dropSelf(INFUSED_WOOD.get());
        this.dropSelf(INFUSED_WOOD_ARCH.get());
        this.dropSelf(INFUSED_WOOD_COLUMN.get());
        this.dropSelf(INFUSED_WOOD_ENGRAVED.get());
        this.dropSelf(INFUSED_WOOD_ENRICHED.get());
        this.dropSelf(INFUSED_WOOD_INFUSED.get());
        this.dropSelf(INFUSED_WOOD_PLANKS.get());
        this.dropSelf(INFUSED_WOOD_STAIRS.get());
        this.add(INFUSED_WOOD_SLAB.get(), this::createSlabItemTable);

        this.add(AQUAMARINE_SAND_ORE.get(), (block) -> {
            return createSilkTouchDispatchTable(block,
                    this.applyExplosionDecay(block, LootItem.lootTableItem(ItemsAS.AQUAMARINE.get())
                            .apply(SetItemCountFunction.setCount(UniformGenerator.between(1F, 3F)))
                            .apply(LinearLuckBonus.builder()))
            );
        });
        this.add(ROCK_CRYSTAL_ORE.get(), (block) -> {
            return LootTable.lootTable()
                    .withPool(LootPool.lootPool()
                            .setRolls(UniformGenerator.between(2F, 5F))
                            .add(LootItem.lootTableItem(ItemsAS.ROCK_CRYSTAL.get())
                                    .apply(RandomCrystalProperty.builder())
                                    .apply(ApplyExplosionDecay.explosionDecay())
                            )
                    );
        });
        this.dropSelf(STARMETAL_ORE.get());
        this.dropSelf(STARMETAL.get());
        this.add(GLOW_FLOWER.get(), (block) -> {
            // 'droppingWithShears' ahora es 'createShearsDispatchTable'
            return createShearsDispatchTable(block,
                    // 'ItemLootEntry.builder' ahora es 'LootItem.lootTableItem'
                    this.applyExplosionDecay(block, LootItem.lootTableItem(Items.GLOWSTONE_DUST)
                            // 'SetCount' es 'SetItemCountFunction' y 'RandomValueRange' es 'UniformGenerator'
                            .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 4.0F)))
                            // 'LinearLuckBonus' se mantiene si es tu clase custom, pero se llama con .apply()
                            .apply(LinearLuckBonus.builder()))
            );
        });

        this.dropSelf(SPECTRAL_RELAY.get());
        this.dropSelf(ALTAR_DISCOVERY.get());
        this.dropSelf(ALTAR_ATTUNEMENT.get());
        this.dropSelf(ALTAR_CONSTELLATION.get());
        this.dropSelf(ALTAR_RADIANCE.get());
        this.dropSelf(ATTUNEMENT_ALTAR.get());

        this.add(CELESTIAL_CRYSTAL_CLUSTER.get(), (block) -> {
            return LootTable.lootTable() // LootTable.builder() -> LootTable.lootTable()
                    .apply(ApplyExplosionDecay.explosionDecay()) // acceptFunction -> apply
                    .apply(CopyCrystalProperties.builder())
                    .withPool(LootPool.lootPool() // addLootPool -> withPool
                            .setRolls(ConstantValue.exactly(1)) // ConstantRange -> ConstantValue
                            .add(LootItem.lootTableItem(ItemsAS.CELESTIAL_CRYSTAL.get()) // ItemLootEntry -> LootItem
                                    .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(CELESTIAL_CRYSTAL_CLUSTER.get()) // BlockStateProperty -> LootItemBlockStatePropertyCondition
                                            .setProperties(StatePropertiesPredicate.Builder.properties()
                                                    .hasProperty(BlockCelestialCrystalCluster.STAGE, 4))))
                    )
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1))
                            .add(LootItem.lootTableItem(ItemsAS.STARDUST.get())
                                    .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(CELESTIAL_CRYSTAL_CLUSTER.get())
                                            .setProperties(StatePropertiesPredicate.Builder.properties()
                                                    .hasProperty(BlockCelestialCrystalCluster.STAGE, 1))))
                    )
                    .withPool(LootPool.lootPool()
                            .setRolls(UniformGenerator.between(1.0F, 2.0F)) // RandomValueRange -> UniformGenerator
                            .add(LootItem.lootTableItem(ItemsAS.STARDUST.get())
                                    .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(CELESTIAL_CRYSTAL_CLUSTER.get())
                                            .setProperties(StatePropertiesPredicate.Builder.properties()
                                                    .hasProperty(BlockCelestialCrystalCluster.STAGE, 2))))
                    )
                    .withPool(LootPool.lootPool()
                            .setRolls(UniformGenerator.between(1.0F, 2.0F))
                            .add(LootItem.lootTableItem(ItemsAS.STARDUST.get())
                                    .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(CELESTIAL_CRYSTAL_CLUSTER.get())
                                            .setProperties(StatePropertiesPredicate.Builder.properties()
                                                    .hasProperty(BlockCelestialCrystalCluster.STAGE, 3))))
                    )
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(2))
                            .add(LootItem.lootTableItem(ItemsAS.STARDUST.get())
                                    .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(CELESTIAL_CRYSTAL_CLUSTER.get())
                                            .setProperties(StatePropertiesPredicate.Builder.properties()
                                                    .hasProperty(BlockCelestialCrystalCluster.STAGE, 4))))
                    );
        });
        this.add(GEM_CRYSTAL_CLUSTER.get(), (block) -> {
            return LootTable.lootTable()
                    .apply(ApplyExplosionDecay.explosionDecay())
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1))
                            .add(LootItem.lootTableItem(ItemsAS.PERK_GEM_DAY.get())
                                    .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(GEM_CRYSTAL_CLUSTER.get())
                                            .setProperties(StatePropertiesPredicate.Builder.properties()
                                                    .hasProperty(BlockGemCrystalCluster.STAGE, BlockGemCrystalCluster.GrowthStageType.STAGE_2_DAY))))
                    )
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1))
                            .add(LootItem.lootTableItem(ItemsAS.PERK_GEM_NIGHT.get())
                                    .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(GEM_CRYSTAL_CLUSTER.get())
                                            .setProperties(StatePropertiesPredicate.Builder.properties()
                                                    .hasProperty(BlockGemCrystalCluster.STAGE, BlockGemCrystalCluster.GrowthStageType.STAGE_2_NIGHT))))
                    )
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1))
                            .add(LootItem.lootTableItem(ItemsAS.PERK_GEM_SKY.get())
                                    .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(GEM_CRYSTAL_CLUSTER.get())
                                            .setProperties(StatePropertiesPredicate.Builder.properties()
                                                    .hasProperty(BlockGemCrystalCluster.STAGE, BlockGemCrystalCluster.GrowthStageType.STAGE_2_SKY))))
                    );
        });
        this.add(ROCK_COLLECTOR_CRYSTAL.get(), (block) ->
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(LootItem.lootTableItem(block)
                                        .apply(CopyCrystalProperties.builder())
                                        .apply(CopyConstellation.builder())))
        );
        this.add(CELESTIAL_COLLECTOR_CRYSTAL.get(), (block) ->
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(LootItem.lootTableItem(block)
                                        .apply(CopyCrystalProperties.builder())
                                        .apply(CopyConstellation.builder())))
        );
        this.add(LENS.get(), (block) ->
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(LootItem.lootTableItem(block)
                                        .apply(CopyCrystalProperties.builder())))
        );
        this.add(PRISM.get(), (block) ->
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(LootItem.lootTableItem(block)
                                        .apply(CopyCrystalProperties.builder())))
        );
        this.dropSelf(RITUAL_LINK.get());
        this.dropSelf(RITUAL_PEDESTAL.get());
        this.dropSelf(ILLUMINATOR.get());
        this.dropSelf(INFUSER.get());
        this.dropSelf(CHALICE.get());
        this.dropSelf(WELL.get());
        this.dropSelf(TELESCOPE.get());
        this.dropSelf(OBSERVATORY.get());
        this.dropSelf(REFRACTION_TABLE.get());
        this.dropSelf(TREE_BEACON.get());
        this.add(TREE_BEACON_COMPONENT.get(), (block) -> LootTable.lootTable());
        this.add(CELESTIAL_GATEWAY.get(), (block) ->
                createNameableBlockEntityTable(block)
                        .apply(CopyGatewayColor.builder())
        );
        this.dropSelf(FOUNTAIN.get());
        this.dropSelf(FOUNTAIN_PRIME_LIQUID.get());
        this.dropSelf(FOUNTAIN_PRIME_VORTEX.get());
        this.dropSelf(FOUNTAIN_PRIME_ORE.get());

        this.add(FLARE_LIGHT.get(), (block) -> LootTable.lootTable());
        this.add(TRANSLUCENT_BLOCK.get(), (block) -> LootTable.lootTable());
        this.add(VANISHING.get(), (block) -> LootTable.lootTable());
        this.add(STRUCTURAL.get(), (block) -> LootTable.lootTable());
        this.add(TREE_BEACON_COMPONENT.get(), (block) -> LootTable.lootTable());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ForgeRegistries.BLOCKS.getValues().stream()
                .filter(block -> {
                    ResourceLocation key = ForgeRegistries.BLOCKS.getKey(block);

                    return key != null
                            && Mods.ASTRAL_SORCERY.owns(key)
                            && block.asItem() != Items.AIR;
                })
                .collect(Collectors.toList());
    }
}
