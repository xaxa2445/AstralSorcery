/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.world.placement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import hellfirepvp.astralsorcery.common.lib.WorldGenerationAS;
import hellfirepvp.astralsorcery.common.world.placement.config.ChanceConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

import java.util.Random;
import java.util.stream.Stream;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ChancePlacement
 * Created by HellFirePvP
 * Date: 19.11.2020 / 22:45
 */
public class ChancePlacement extends PlacementModifier {

    public static final Codec<ChancePlacement> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.FLOAT.fieldOf("chance").forGetter(p -> p.chance)
            ).apply(instance, ChancePlacement::new)
    );

    private final float chance;

    public ChancePlacement(float chance) {
        this.chance = chance;
    }


    public ChancePlacement withChance(float chance) {
        return this; // O una nueva instancia si guardas el estado aquí
    }

    @Override
    public Stream<BlockPos> getPositions(PlacementContext context, RandomSource random, BlockPos pos) {
        // Lógica: Si el número aleatorio (0.0 a 1.0) es menor a la probabilidad, pasa.
        return random.nextFloat() < this.chance ? Stream.of(pos) : Stream.empty();
    }

    @Override
    public PlacementModifierType<?> type() {
        // Esto dará error si no tienes el registro hecho
        return WorldGenerationAS.CHANCE_FILTER.get();
    }
}
