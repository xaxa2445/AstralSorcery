/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.world.structure.feature;

import com.mojang.serialization.Codec;
import hellfirepvp.astralsorcery.common.registry.RegistryStructuresAS;
import hellfirepvp.astralsorcery.common.registry.RegistryWorldGeneration;
import hellfirepvp.astralsorcery.common.world.structure.DesertShrineStructure;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;

import java.util.Optional;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: FeatureDesertShrineStructure
 * Created by HellFirePvP
 * Date: 18.11.2020 / 22:01
 */
public class FeatureDesertShrineStructure extends Structure {

    public static final Codec<FeatureDesertShrineStructure> CODEC =
            simpleCodec(FeatureDesertShrineStructure::new);

    public FeatureDesertShrineStructure(StructureSettings settings) {
        super(settings);
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        return onTopOfChunkCenter(context, Heightmap.Types.WORLD_SURFACE_WG, builder -> {
            // Posición centrada en el chunk
            BlockPos pos = context.chunkPos().getMiddleBlockPosition(0);

            // Instanciamos tu estructura DesertShrinePiece
            // Rotation.NONE o context.random() para una rotación aleatoria
            builder.addPiece(new DesertShrineStructure(
                    context.structureTemplateManager(),
                    pos,
                    Rotation.NONE
            ));
        });
    }

    @Override
    public StructureType<?> type() {
        return RegistryWorldGeneration.DESERT_SHRINE.get();
    }
}