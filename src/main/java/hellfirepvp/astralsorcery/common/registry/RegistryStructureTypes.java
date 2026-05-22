/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.lib.StructuresAS;
import hellfirepvp.astralsorcery.common.structure.types.StructureType;
import hellfirepvp.observerlib.api.util.BlockArray;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

import static hellfirepvp.astralsorcery.common.lib.StructureTypesAS.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryStructureTypes
 * Created by HellFirePvP
 * Date: 30.05.2019 / 15:12
 */
public class RegistryStructureTypes {

    private RegistryStructureTypes() {}

    public static final ResourceKey<Registry<StructureType>> KEY_STRUCTURE_TYPE =
            ResourceKey.createRegistryKey(AstralSorcery.key("structure_types"));

    // 2. El DeferredRegister maestro enganchado al bus de Forge
    public static final DeferredRegister<StructureType> REGISTER =
            DeferredRegister.create(KEY_STRUCTURE_TYPE, AstralSorcery.MODID);

    public static final RegistryObject<StructureType> EMPTY =
            REGISTER.register("empty", () ->
                    new StructureType(AstralSorcery.key("empty"), RegistryStructures.EMPTY::get));

    public static final RegistryObject<StructureType> PTYPE_ALTAR_ATTUNEMENT =
            REGISTER.register("pattern_altar_attunement", () ->
                    new StructureType(AstralSorcery.key("pattern_altar_attunement"), RegistryStructures.STRUCT_ALTAR_ATTUNEMENT::get));

    public static final RegistryObject<StructureType> PTYPE_ALTAR_CONSTELLATION =
            REGISTER.register("pattern_altar_constellation", () ->
                    new StructureType(AstralSorcery.key("pattern_altar_constellation"), RegistryStructures.STRUCT_ALTAR_CONSTELLATION::get));

    public static final RegistryObject<StructureType> PTYPE_ALTAR_TRAIT =
            REGISTER.register("pattern_altar_trait", () ->
                    new StructureType(AstralSorcery.key("pattern_altar_trait"), RegistryStructures.STRUCT_ALTAR_TRAIT::get));

    public static final RegistryObject<StructureType> PTYPE_RITUAL_PEDESTAL =
            REGISTER.register("pattern_ritual_pedestal", () ->
                    new StructureType(AstralSorcery.key("pattern_ritual_pedestal"), RegistryStructures.STRUCT_RITUAL_PEDESTAL::get));

    public static final RegistryObject<StructureType> PTYPE_INFUSER =
            REGISTER.register("pattern_infuser", () ->
                    new StructureType(AstralSorcery.key("pattern_infuser"), RegistryStructures.STRUCT_INFUSER::get));

    public static final RegistryObject<StructureType> PTYPE_ENHANCED_COLLECTOR_CRYSTAL =
            REGISTER.register("pattern_enhanced_collector_crystal", () ->
                    new StructureType(AstralSorcery.key("pattern_enhanced_collector_crystal"), RegistryStructures.STRUCT_ENHANCED_COLLECTOR_CRYSTAL::get));

    public static final RegistryObject<StructureType> PTYPE_SPECTRAL_RELAY =
            REGISTER.register("pattern_spectral_relay", () ->
                    new StructureType(AstralSorcery.key("pattern_spectral_relay"), RegistryStructures.STRUCT_SPECTRAL_RELAY::get));

    public static final RegistryObject<StructureType> PTYPE_ATTUNEMENT_ALTAR =
            REGISTER.register("pattern_attunement_altar", () ->
                    new StructureType(AstralSorcery.key("pattern_attunement_altar"), RegistryStructures.STRUCT_ATTUNEMENT_ALTAR::get));

    public static final RegistryObject<StructureType> PTYPE_CELESTIAL_GATEWAY =
            REGISTER.register("pattern_celestial_gateway", () ->
                    new StructureType(AstralSorcery.key("pattern_celestial_gateway"), RegistryStructures.STRUCT_CELESTIAL_GATEWAY::get));

    public static final RegistryObject<StructureType> PTYPE_SINGULARITY =
            REGISTER.register("pattern_singularity", () ->
                    new StructureType(AstralSorcery.key("pattern_singularity"), RegistryStructures.STRUCT_SINGULARITY::get));

    public static final RegistryObject<StructureType> PTYPE_FOUNTAIN =
            REGISTER.register("pattern_fountain", () ->
                    new StructureType(AstralSorcery.key("pattern_fountain"), RegistryStructures.STRUCT_FOUNTAIN::get));

    public static void register(IEventBus modEventBus) {
        REGISTER.register(modEventBus);
    }

}
