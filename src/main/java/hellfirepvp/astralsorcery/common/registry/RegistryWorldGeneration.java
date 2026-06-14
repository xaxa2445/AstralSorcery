/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.world.structure.AncientShrineStructure;
import hellfirepvp.astralsorcery.common.world.structure.DesertShrineStructure;
import hellfirepvp.astralsorcery.common.world.structure.SmallShrineStructure;
import hellfirepvp.astralsorcery.common.world.structure.feature.FeatureAncientShrineStructure;
import hellfirepvp.astralsorcery.common.world.structure.feature.FeatureDesertShrineStructure;
import hellfirepvp.astralsorcery.common.world.structure.feature.FeatureSmallShrineStructure;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryWorldGeneration
 * Created by HellFirePvP
 * Date: 18.11.2020 / 21:17
 */
public class RegistryWorldGeneration {

    // Registro de los TIPOS de estructura (CODEC)
    public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_TYPE, AstralSorcery.MODID);

    // Registro de las PIEZAS de estructura (el constructor de tus piezas)
    public static final DeferredRegister<StructurePieceType> STRUCTURE_PIECES =
            DeferredRegister.create(Registries.STRUCTURE_PIECE, AstralSorcery.MODID);

    public static void init(IEventBus bus) {
        STRUCTURE_TYPES.register(bus);
        STRUCTURE_PIECES.register(bus);
    }

    // Registro de las Piezas (Esto es lo que necesita tu clase AncientShrineStructure)
    public static final RegistryObject<StructurePieceType> ANCIENT_SHRINE_PIECE =
            STRUCTURE_PIECES.register("ancient_shrine", () ->
                    (context, tag) -> new AncientShrineStructure(context, tag));

    public static final RegistryObject<StructurePieceType> DESERT_SHRINE_PIECE =
            STRUCTURE_PIECES.register("desert_shrine", () ->
                    (context, tag) -> new DesertShrineStructure(context, tag));

    public static final RegistryObject<StructurePieceType> SMALL_SHRINE_PIECE =
            STRUCTURE_PIECES.register("small_shrine", () ->
                    (context, tag) -> new SmallShrineStructure(context, tag));

    // Registro de los Tipos
    public static final RegistryObject<StructureType<FeatureAncientShrineStructure>> ANCIENT_SHRINE =
            STRUCTURE_TYPES.register("ancient_shrine", () -> () -> FeatureAncientShrineStructure.CODEC);

    public static final RegistryObject<StructureType<FeatureDesertShrineStructure>> DESERT_SHRINE =
            STRUCTURE_TYPES.register("desert_shrine", () -> () -> FeatureDesertShrineStructure.CODEC);

    public static final RegistryObject<StructureType<FeatureSmallShrineStructure>> SMALL_SHRINE =
            STRUCTURE_TYPES.register("small_shrine", () -> () -> FeatureSmallShrineStructure.CODEC);


}