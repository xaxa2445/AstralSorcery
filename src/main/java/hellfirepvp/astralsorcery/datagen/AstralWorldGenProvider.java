package hellfirepvp.astralsorcery.datagen;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.lib.WorldGenerationAS;
import hellfirepvp.astralsorcery.common.world.structure.feature.FeatureAncientShrineStructure;
import hellfirepvp.astralsorcery.common.world.structure.feature.FeatureDesertShrineStructure;
import hellfirepvp.astralsorcery.common.world.structure.feature.FeatureSmallShrineStructure;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.features.OreFeatures;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.VerticalAnchor;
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
                        biomeLookup.getOrThrow(BiomeTags.IS_OVERWORLD), // Usamos un Tag de biomas para el HolderSet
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
                // Registros de tus minerales y flores
                // Usamos .get() para acceder al bloque desde tus RegistryObjects
                context.register(WorldGenerationAS.Features.MARBLE_KEY, new ConfiguredFeature(Feature.ORE,
                        new OreConfiguration(List.of(OreConfiguration.target(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES), BlocksAS.MARBLE_RAW.get().defaultBlockState())), 26)));

                context.register(WorldGenerationAS.Features.AQUAMARINE_KEY, new ConfiguredFeature(Feature.ORE,
                        new OreConfiguration(List.of(OreConfiguration.target(new TagMatchTest(BlockTags.SAND), BlocksAS.AQUAMARINE_SAND_ORE.get().defaultBlockState())), 8)));

                context.register(WorldGenerationAS.Features.ROCK_CRYSTAL_KEY, new ConfiguredFeature(Feature.ORE,
                        new OreConfiguration(List.of(OreConfiguration.target(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES), BlocksAS.ROCK_CRYSTAL_ORE.get().defaultBlockState())), 4)));

                context.register(WorldGenerationAS.Features.GLOW_FLOWER_KEY, new ConfiguredFeature(Feature.RANDOM_PATCH,
                        new RandomPatchConfiguration(12, 6, 2, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                                new SimpleBlockConfiguration(BlockStateProvider.simple(BlocksAS.GLOW_FLOWER.get().defaultBlockState()))))));
            })
            .add(Registries.PLACED_FEATURE, context -> {
                // Aquí conectas las features de arriba con su colocación en el mundo.
                // Ejemplo para mármol:
                var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

                context.register(WorldGenerationAS.Placements.MARBLE_PLACED, new PlacedFeature(
                        configuredFeatures.getOrThrow(WorldGenerationAS.Features.MARBLE_KEY),
                        List.of(CountPlacement.of(10), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(64)), BiomeFilter.biome())
                ));

                context.register(WorldGenerationAS.Placements.AQUAMARINE_PLACED, new PlacedFeature(
                        configuredFeatures.getOrThrow(WorldGenerationAS.Features.AQUAMARINE_KEY),
                        List.of(CountPlacement.of(10), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(64)), BiomeFilter.biome())
                ));

                context.register(WorldGenerationAS.Placements.ROCK_CRYSTAL_PLACED, new PlacedFeature(
                        configuredFeatures.getOrThrow(WorldGenerationAS.Features.ROCK_CRYSTAL_KEY),
                        List.of(CountPlacement.of(10), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(64)), BiomeFilter.biome())
                ));

                context.register(WorldGenerationAS.Placements.GLOW_FLOWER_PLACED, new PlacedFeature(
                        configuredFeatures.getOrThrow(WorldGenerationAS.Features.GLOW_FLOWER_KEY),
                        List.of(CountPlacement.of(10), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(64)), BiomeFilter.biome())
                ));

            });


    public AstralWorldGenProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(AstralSorcery.MODID));
    }
}