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
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: SmallShrineStructure
 * Created by HellFirePvP
 * Date: 18.11.2020 / 21:20
 */
public class SmallShrineStructure extends TemplateStructure {

    public SmallShrineStructure(StructureTemplateManager mgr, BlockPos pos, Rotation rotation) {
        super(RegistryWorldGeneration.SMALL_SHRINE_PIECE.get(),
                mgr,
                pos,
                WorldGenerationAS.Structures.KEY_SMALL_SHRINE,
                0
        );
    }

    public SmallShrineStructure(StructurePieceSerializationContext ctx, CompoundTag tag) {
        super(RegistryWorldGeneration.SMALL_SHRINE_PIECE.get(), ctx.structureTemplateManager(), tag);
    }

    @Override
    public ResourceLocation getStructureName() {
        return WorldGenerationAS.Structures.KEY_SMALL_SHRINE;
    }
}