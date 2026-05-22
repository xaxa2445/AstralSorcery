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
import net.minecraft.nbt.CompoundTag; // 1.20.1: CompoundNBT -> CompoundTag
import net.minecraft.resources.ResourceLocation; // 1.20.1: util -> resources
import net.minecraft.core.BlockPos; // 1.20.1: util.math -> core
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager; // 1.20.1: TemplateManager -> StructureTemplateManager

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: SmallShrineStructure
 * Created by HellFirePvP
 * Date: 18.11.2020 / 21:20
 */
public class SmallShrineStructure extends TemplateStructure {

    public SmallShrineStructure(net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager mgr, BlockPos templatePosition) {
        super(
                RegistryWorldGeneration.SMALL_SHRINE_PIECE.get(),
                mgr,
                templatePosition,
                hellfirepvp.astralsorcery.common.lib.WorldGenerationAS.Structures.KEY_SMALL_SHRINE
        );
    }

    // EL CAMBIO CLAVE: Cambiar StructureTemplateManager por StructurePieceSerializationContext
    public SmallShrineStructure(StructurePieceSerializationContext context, CompoundTag nbt) {
        super(
                RegistryWorldGeneration.SMALL_SHRINE_PIECE.get(),
                context.structureTemplateManager(), // Extraemos el manager del contexto
                nbt
        );
    }

    @Override
    public ResourceLocation getStructureName() {
        return WorldGenerationAS.Structures.KEY_SMALL_SHRINE;
    }
}
