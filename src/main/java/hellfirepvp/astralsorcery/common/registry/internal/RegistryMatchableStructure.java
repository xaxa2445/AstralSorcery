package hellfirepvp.astralsorcery.common.registry.internal;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.structure.*; // Tus clases de estructuras
import hellfirepvp.observerlib.api.structure.MatchableStructure;
import hellfirepvp.observerlib.common.registry.RegistryStructures;
import hellfirepvp.observerlib.api.util.PatternBlockArray;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class RegistryMatchableStructure {

    private static final ResourceKey<Registry<MatchableStructure>> OBSERVER_REGISTRY_KEY =
            ResourceKey.createRegistryKey(RegistryStructures.REGISTRY_NAME);

    // 2. Registro diferido mapeado a ObserverLib bajo el Namespace de Astral Sorcery
    private static final DeferredRegister<MatchableStructure> STRUCTURES =
            DeferredRegister.create(OBSERVER_REGISTRY_KEY, AstralSorcery.MODID);

    // 3. Registro formal de todos los patrones de estructuras de Astral Sorcery
    public static final RegistryObject<MatchableStructure> EMPTY = STRUCTURES.register("empty",
            () -> new PatternBlockArray(AstralSorcery.key("empty")));

    public static final RegistryObject<MatchableStructure> STRUCT_ALTAR_ATTUNEMENT = STRUCTURES.register("altar_attunement",
            PatternAltarAttunement::new);

    public static final RegistryObject<MatchableStructure> STRUCT_ALTAR_CONSTELLATION = STRUCTURES.register("altar_constellation",
            PatternAltarConstellation::new);

    public static final RegistryObject<MatchableStructure> STRUCT_ALTAR_TRAIT = STRUCTURES.register("altar_trait",
            PatternAltarTrait::new);

    public static final RegistryObject<MatchableStructure> STRUCT_RITUAL_PEDESTAL = STRUCTURES.register("ritual_pedestal",
            PatternRitualPedestal::new);

    public static final RegistryObject<MatchableStructure> STRUCT_INFUSER = STRUCTURES.register("infuser",
            PatternInfuser::new);

    public static final RegistryObject<MatchableStructure> STRUCT_ENHANCED_COLLECTOR_CRYSTAL = STRUCTURES.register("enhanced_collector_crystal",
            PatternEnhancedCollectorCrystal::new);

    public static final RegistryObject<MatchableStructure> STRUCT_SPECTRAL_RELAY = STRUCTURES.register("spectral_relay",
            PatternSpectralRelay::new);

    public static final RegistryObject<MatchableStructure> STRUCT_ATTUNEMENT_ALTAR = STRUCTURES.register("attunement_altar",
            PatternAttunementAltar::new);

    public static final RegistryObject<MatchableStructure> STRUCT_CELESTIAL_GATEWAY = STRUCTURES.register("celestial_gateway",
            PatternCelestialGateway::new);

    public static final RegistryObject<MatchableStructure> STRUCT_SINGULARITY = STRUCTURES.register("singularity",
            PatternSingularity::new);

    public static final RegistryObject<MatchableStructure> STRUCT_FOUNTAIN = STRUCTURES.register("fountain",
            PatternFountain::new);

    // 4. Método de enganche al bus de eventos del mod (llamar en el constructor de tu clase principal)
    public static void register(IEventBus modBus) {
        STRUCTURES.register(modBus);
    }
}
