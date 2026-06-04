/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.lib;

import com.mojang.serialization.Codec;
import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.registry.RegistryWorldGeneration;
import hellfirepvp.astralsorcery.common.world.FeatureGenerationConfig;
import hellfirepvp.astralsorcery.common.world.StructureGenerationConfig;
import hellfirepvp.astralsorcery.common.world.feature.ReplaceBlockFeature;
import hellfirepvp.astralsorcery.common.world.feature.RockCrystalFeature;
import hellfirepvp.astralsorcery.common.world.placement.ChancePlacement;
import hellfirepvp.astralsorcery.common.world.placement.RiverbedPlacement;
import hellfirepvp.astralsorcery.common.world.placement.WorldFilteredPlacement;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;

import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.Arrays;
import java.util.Collections;


/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: WorldGenerationAS
 * Created by HellFirePvP
 * Date: 23.07.2019 / 20:22
 */
public class WorldGenerationAS {
    public static final class Structures {
        public static final ResourceLocation KEY_ANCIENT_SHRINE = AstralSorcery.key("ancient_shrine");
        public static final ResourceLocation KEY_DESERT_SHRINE = AstralSorcery.key("desert_shrine");
        public static final ResourceLocation KEY_SMALL_SHRINE = AstralSorcery.key("small_shrine");

        // Estas son las llaves que usaremos para el registro en el Datapack (RegistrySetBuilder)
        public static final ResourceKey<Structure> ANCIENT_SHRINE_KEY = ResourceKey.create(net.minecraft.core.registries.Registries.STRUCTURE, KEY_ANCIENT_SHRINE);
        public static final ResourceKey<Structure> DESERT_SHRINE_KEY = ResourceKey.create(net.minecraft.core.registries.Registries.STRUCTURE, KEY_DESERT_SHRINE);
        public static final ResourceKey<Structure> SMALL_SHRINE_KEY = ResourceKey.create(net.minecraft.core.registries.Registries.STRUCTURE, KEY_SMALL_SHRINE);
    }

    public static final class Features {
        // Estas son las llaves para los ConfiguredFeatures (lo que hace el bloque)
        public static final ResourceKey<ConfiguredFeature<?, ?>> MARBLE_KEY =
                ResourceKey.create(Registries.CONFIGURED_FEATURE, AstralSorcery.key("marble_raw"));

        public static final ResourceKey<ConfiguredFeature<?, ?>> AQUAMARINE_KEY =
                ResourceKey.create(Registries.CONFIGURED_FEATURE, AstralSorcery.key("aquamarine_sand_ore"));

        public static final ResourceKey<ConfiguredFeature<?, ?>> ROCK_CRYSTAL_KEY =
                ResourceKey.create(Registries.CONFIGURED_FEATURE, AstralSorcery.key("rock_crystal_ore"));

        public static final ResourceKey<ConfiguredFeature<?, ?>> GLOW_FLOWER_KEY =
                ResourceKey.create(Registries.CONFIGURED_FEATURE, AstralSorcery.key("glow_flower"));
    }

    public static final class Placements {
        // Estas son las llaves para los PlacedFeatures (dónde y cuánto aparece)
        public static final ResourceKey<PlacedFeature> MARBLE_PLACED =
                ResourceKey.create(Registries.PLACED_FEATURE, AstralSorcery.key("marble_raw"));

        public static final ResourceKey<PlacedFeature> AQUAMARINE_PLACED =
                ResourceKey.create(Registries.PLACED_FEATURE, AstralSorcery.key("aquamarine_sand_ore"));

        public static final ResourceKey<PlacedFeature> ROCK_CRYSTAL_PLACED =
                ResourceKey.create(Registries.PLACED_FEATURE, AstralSorcery.key("rock_crystal_ore"));

        public static final ResourceKey<PlacedFeature> GLOW_FLOWER_PLACED =
                ResourceKey.create(Registries.PLACED_FEATURE, AstralSorcery.key("glow_flower"));
    }
}