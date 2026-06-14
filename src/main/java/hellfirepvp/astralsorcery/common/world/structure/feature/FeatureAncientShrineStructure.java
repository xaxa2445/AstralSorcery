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
import hellfirepvp.astralsorcery.common.world.TemplateStructureFeature;
import hellfirepvp.astralsorcery.common.world.structure.AncientShrineStructure;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;

import java.util.Optional;
/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: FeatureAncientShrineStructure
 * Created by HellFirePvP
 * Date: 18.11.2020 / 21:52
 */
public class FeatureAncientShrineStructure extends TemplateStructureFeature {

    public static final Codec<FeatureAncientShrineStructure> CODEC =
            simpleCodec(FeatureAncientShrineStructure::new);

    public FeatureAncientShrineStructure(StructureSettings settings) {
        super(settings);
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        return onTopOfChunkCenter(context, Heightmap.Types.WORLD_SURFACE_WG, builder -> {
            ChunkPos chunkPos = context.chunkPos();

            // 1. Obtenemos las coordenadas X y Z centrales del chunk
            int chunkX = chunkPos.getMiddleBlockX();
            int chunkZ = chunkPos.getMiddleBlockZ();

            int surfaceY = context.chunkGenerator().getBaseHeight(
                    chunkX,
                    chunkZ,
                    Heightmap.Types.WORLD_SURFACE_WG,
                    context.heightAccessor(),
                    context.randomState()
            );

            BlockPos surfacePos = new BlockPos(chunkX, surfaceY, chunkZ);

            // Añadimos tu pieza de estructura al generador
            // Usamos Rotation.NONE por defecto; puedes usar context.random() si quieres rotación aleatoria
            builder.addPiece(new AncientShrineStructure(
                    context.structureTemplateManager(),
                    surfacePos,
                    net.minecraft.world.level.block.Rotation.NONE
            ));
        });
    }

    @Override
    public StructureType<?> type() {
        return RegistryWorldGeneration.ANCIENT_SHRINE.get();
    }
}