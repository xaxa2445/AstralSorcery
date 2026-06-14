/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.lib;

import hellfirepvp.astralsorcery.AstralSorcery;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.Structure;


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

        public static final ResourceKey<Structure> ANCIENT_SHRINE_KEY = ResourceKey.create(Registries.STRUCTURE, KEY_ANCIENT_SHRINE);
        public static final ResourceKey<Structure> DESERT_SHRINE_KEY = ResourceKey.create(Registries.STRUCTURE, KEY_DESERT_SHRINE);
        public static final ResourceKey<Structure> SMALL_SHRINE_KEY = ResourceKey.create(Registries.STRUCTURE, KEY_SMALL_SHRINE);
    }

    public static final class Features {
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