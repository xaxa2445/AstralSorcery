/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.world;

import hellfirepvp.astralsorcery.common.world.marker.MarkerManagerAS;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.TemplateStructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import java.util.Random;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: TemplateStructure
 * Created by HellFirePvP
 * Date: 18.11.2020 / 20:45
 */
public abstract class TemplateStructure extends TemplateStructurePiece {

    private int yOffset = 0;

    public TemplateStructure(StructurePieceType pieceType,
                             StructureTemplateManager templateManager,
                             BlockPos templatePosition,
                             ResourceLocation structureId) {
        super(
                pieceType,
                0,
                templateManager,
                structureId,
                structureId.toString(),
                makeSettings(),
                templatePosition
        );
        // En 1.20.1 la superclase ya guarda la posición, pero si necesitas el offset:
    }

    public TemplateStructure(StructurePieceType pieceType,
                             StructureTemplateManager templateManager,
                             CompoundTag tag) {
        super(
                pieceType,
                tag,
                templateManager,
                (id) -> makeSettings()
        );
        if (tag.contains("yOffset")) {
            this.yOffset = tag.getInt("yOffset");
        }
    }

    private static StructurePlaceSettings makeSettings() {
        return new StructurePlaceSettings()
                .setIgnoreEntities(true)
                .addProcessor(BlockIgnoreProcessor.STRUCTURE_BLOCK);
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        super.addAdditionalSaveData(context, tag);
        tag.putInt("yOffset", this.yOffset);
    }

    @SuppressWarnings("unchecked")
    public <T extends TemplateStructure> T setYOffset(int offset) {
        this.yOffset = offset;
        return (T) this;
    }

    public abstract ResourceLocation getStructureName();

    @Override
    public void postProcess(WorldGenLevel level,
                            StructureManager structureManager,
                            ChunkGenerator generator,
                            RandomSource random,
                            BoundingBox boundingBox,
                            ChunkPos chunkPos,
                            BlockPos centerPos) {

        // IMPORTANTE: En 1.20.1 es mejor aplicar el offset ANTES de llamar al super
        // para que el BoundingBox se calcule correctamente en el espacio del mundo.
        BlockPos originalPos = this.templatePosition;
        this.templatePosition = originalPos.offset(0, this.yOffset, 0);

        try {
            super.postProcess(level, structureManager, generator, random, boundingBox, chunkPos, centerPos);
        } finally {
            this.templatePosition = originalPos; // Restauramos para no romper el guardado
        }
    }

    @Override
    protected void handleDataMarker(String function,
                                    BlockPos pos,
                                    ServerLevelAccessor level,
                                    RandomSource random,
                                    BoundingBox box) {
        // No es necesario verificar box.isInside(pos) aquí, super ya lo hace,
        // pero lo mantenemos si MarkerManagerAS requiere lógica extra.
        MarkerManagerAS.handleMarker(function, pos, level, random, box);
    }
}