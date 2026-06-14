/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.world.structure;

import hellfirepvp.astralsorcery.common.lib.WorldGenerationAS;
import hellfirepvp.astralsorcery.common.registry.RegistryWorldGeneration;
import hellfirepvp.astralsorcery.common.world.TemplateStructure;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.TemplateStructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: DesertShrineStructure
 * Created by HellFirePvP
 * Date: 18.11.2020 / 21:19
 */
public class DesertShrineStructure extends TemplateStructure { // <--- Herencia cambiada

    public DesertShrineStructure(StructureTemplateManager mgr, BlockPos pos, Rotation rotation) {
        super(RegistryWorldGeneration.DESERT_SHRINE_PIECE.get(),
                mgr,
                pos,
                WorldGenerationAS.Structures.KEY_DESERT_SHRINE,
                -11
        );
    }

    public DesertShrineStructure(StructurePieceSerializationContext ctx, CompoundTag tag) {
        super(RegistryWorldGeneration.DESERT_SHRINE_PIECE.get(), ctx.structureTemplateManager(), tag);
    }

    @Override
    public ResourceLocation getStructureName() {
        return WorldGenerationAS.Structures.KEY_DESERT_SHRINE;
    }
}