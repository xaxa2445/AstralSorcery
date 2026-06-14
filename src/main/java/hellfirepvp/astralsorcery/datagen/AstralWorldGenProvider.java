package hellfirepvp.astralsorcery.datagen;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.lib.WorldGenerationAS;
import hellfirepvp.astralsorcery.common.world.structure.feature.FeatureAncientShrineStructure;
import hellfirepvp.astralsorcery.common.world.structure.feature.FeatureDesertShrineStructure;
import hellfirepvp.astralsorcery.common.world.structure.feature.FeatureSmallShrineStructure;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.features.OreFeatures;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class AstralWorldGenProvider extends DatapackBuiltinEntriesProvider {

    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.STRUCTURE, context -> {
                // Obtenemos los biomas disponibles
                var biomeLookup = context.lookup(Registries.BIOME);

                Structure.StructureSettings settings = new Structure.StructureSettings(
                        biomeLookup.getOrThrow(BiomeTags.IS_OVERWORLD),
                        Map.of(),
                        GenerationStep.Decoration.SURFACE_STRUCTURES,
                        TerrainAdjustment.NONE
                );

                context.register(WorldGenerationAS.Structures.ANCIENT_SHRINE_KEY,
                        new FeatureAncientShrineStructure(settings));

                context.register(WorldGenerationAS.Structures.DESERT_SHRINE_KEY,
                        new FeatureDesertShrineStructure(settings));

                context.register(WorldGenerationAS.Structures.SMALL_SHRINE_KEY,
                        new FeatureSmallShrineStructure(settings));
            })
            .add(Registries.CONFIGURED_FEATURE, context -> {
                // 1. CONFIGURACIÓN DE CARACTERÍSTICAS

                // Mármol
                context.register(WorldGenerationAS.Features.MARBLE_KEY, new ConfiguredFeature<>(Feature.ORE,
                        new OreConfiguration(List.of(OreConfiguration.target(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES), BlocksAS.MARBLE_RAW.get().defaultBlockState())), 26)));

                // Arena de Aguamarina
                context.register(WorldGenerationAS.Features.AQUAMARINE_KEY, new ConfiguredFeature<>(Feature.ORE,
                        new OreConfiguration(List.of(OreConfiguration.target(new TagMatchTest(BlockTags.SAND), BlocksAS.AQUAMARINE_SAND_ORE.get().defaultBlockState())), 8)));

                // Cristal de Roca
                context.register(WorldGenerationAS.Features.ROCK_CRYSTAL_KEY, new ConfiguredFeature<>(Feature.ORE,
                        new OreConfiguration(List.of(OreConfiguration.target(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES), BlocksAS.ROCK_CRYSTAL_ORE.get().defaultBlockState())), 4)));

                // Flor Resplandeciente (Reemplazamos PlacementUtils por la inicialización nativa limpia)
                context.register(WorldGenerationAS.Features.GLOW_FLOWER_KEY, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                        new RandomPatchConfiguration(
                                12, // Tries
                                6,  // XZ spread
                                2,  // Y spread
                                new Holder.Direct<>(new PlacedFeature(
                                        new Holder.Direct<>(new ConfiguredFeature<>(Feature.SIMPLE_BLOCK,
                                                new SimpleBlockConfiguration(BlockStateProvider.simple(BlocksAS.GLOW_FLOWER.get().defaultBlockState())))),
                                        List.of() // Sin modificadores iniciales internos, emula perfectamente el inlinePlaced
                                ))
                        )));
            })
            .add(Registries.PLACED_FEATURE, context -> {
                // 2. COLOCACIÓN DE CARACTERÍSTICAS (Evitando usar clases auxiliares problemáticas)
                var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

                // Mármol
                context.register(WorldGenerationAS.Placements.MARBLE_PLACED, new PlacedFeature(
                        configuredFeatures.getOrThrow(WorldGenerationAS.Features.MARBLE_KEY),
                        List.of(
                                CountPlacement.of(7),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(64)),
                                BiomeFilter.biome()
                        )
                ));

                // Arena de Aguamarina (Reemplazamos la constante de PlacementUtils por su equivalente explícito)
                context.register(WorldGenerationAS.Placements.AQUAMARINE_PLACED, new PlacedFeature(
                        configuredFeatures.getOrThrow(WorldGenerationAS.Features.AQUAMARINE_KEY),
                        List.of(
                                CountPlacement.of(4),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE_WG),
                                BiomeFilter.biome()
                        )
                ));

                // Cristal de Roca
                context.register(WorldGenerationAS.Placements.ROCK_CRYSTAL_PLACED, new PlacedFeature(
                        configuredFeatures.getOrThrow(WorldGenerationAS.Features.ROCK_CRYSTAL_KEY),
                        List.of(
                                RarityFilter.onAverageOnceEvery(4),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(0), VerticalAnchor.absolute(20)),
                                BiomeFilter.biome()
                        )
                ));

                // Flor Resplandeciente (Reemplazamos la constante de PlacementUtils por su equivalente explícito)
                context.register(WorldGenerationAS.Placements.GLOW_FLOWER_PLACED, new PlacedFeature(
                        configuredFeatures.getOrThrow(WorldGenerationAS.Features.GLOW_FLOWER_KEY),
                        List.of(
                                RarityFilter.onAverageOnceEvery(16),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE_WG),
                                BiomeFilter.biome()
                        )
                ));
            });


    public AstralWorldGenProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(AstralSorcery.MODID));
    }
}