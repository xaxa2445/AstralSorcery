/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.structure.*;
import hellfirepvp.observerlib.ObserverLib;
import hellfirepvp.observerlib.api.ObserverProvider;
import hellfirepvp.observerlib.api.structure.MatchableStructure;
import hellfirepvp.observerlib.api.util.PatternBlockArray;
import hellfirepvp.observerlib.common.change.ObserverProviderStructure;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryStructures
 * Created by HellFirePvP
 * Date: 09.07.2019 / 19:36
 */
public class RegistryStructures {

    private RegistryStructures() {}

    // 1. Llave de Recurso para el registro de estructuras personalizadas (ObserverLib)
    public static final ResourceKey<Registry<PatternBlockArray>> KEY_STRUCTURE =
            ResourceKey.createRegistryKey(AstralSorcery.key("structures"));

    // 2. Llave de Recurso para el registro de proveedores observadores (ObserverLib)
    public static final ResourceKey<Registry<ObserverProvider>> KEY_OBSERVER_PROVIDERS =
            ResourceKey.createRegistryKey(ObserverLib.key("observer_providers"));

    public static final DeferredRegister<PatternBlockArray> STRUCTURE_REGISTER =
            DeferredRegister.create(KEY_STRUCTURE, AstralSorcery.MODID);

    public static final DeferredRegister<ObserverProvider> PROVIDER_REGISTER =
            DeferredRegister.create(KEY_OBSERVER_PROVIDERS, AstralSorcery.MODID);

    public static final RegistryObject<PatternBlockArray> EMPTY =
            register("empty", () -> new PatternBlockArray(AstralSorcery.key("empty")));

    public static final RegistryObject<PatternBlockArray> STRUCT_ALTAR_ATTUNEMENT =
            register("altar_attunement", PatternAltarAttunement::new);

    public static final RegistryObject<PatternBlockArray> STRUCT_ALTAR_CONSTELLATION =
            register("altar_constellation", PatternAltarConstellation::new);

    public static final RegistryObject<PatternBlockArray> STRUCT_ALTAR_TRAIT =
            register("altar_trait", PatternAltarTrait::new);

    public static final RegistryObject<PatternBlockArray> STRUCT_RITUAL_PEDESTAL =
            register("ritual_pedestal", PatternRitualPedestal::new);

    public static final RegistryObject<PatternBlockArray> STRUCT_INFUSER =
            register("infuser", PatternInfuser::new);

    public static final RegistryObject<PatternBlockArray> STRUCT_ENHANCED_COLLECTOR_CRYSTAL =
            register("enhanced_collector_crystal", PatternEnhancedCollectorCrystal::new);

    public static final RegistryObject<PatternBlockArray> STRUCT_SPECTRAL_RELAY =
            register("spectral_relay", PatternSpectralRelay::new);

    public static final RegistryObject<PatternBlockArray> STRUCT_ATTUNEMENT_ALTAR =
            register("attunement_altar", PatternAttunementAltar::new);

    public static final RegistryObject<PatternBlockArray> STRUCT_CELESTIAL_GATEWAY =
            register("celestial_gateway", PatternCelestialGateway::new);

    public static final RegistryObject<PatternBlockArray> STRUCT_SINGULARITY =
            register("singularity", PatternSingularity::new);

    public static final RegistryObject<PatternBlockArray> STRUCT_FOUNTAIN =
            register("fountain", PatternFountain::new);


    /**
     * Helper interno que automatiza el doble registro simultáneo para la 1.20.1.
     * Registra la estructura en el registro de estructuras y genera/registra automáticamente
     * su ObserverProviderStructure correspondiente con el mismo ID exacto.
     */
    private static <T extends PatternBlockArray> RegistryObject<PatternBlockArray> register(String name, java.util.function.Supplier<T> structureSupplier) {
        // 1. Registramos el bloque del patrón estructural
        RegistryObject<PatternBlockArray> registeredStruct = STRUCTURE_REGISTER.register(name, structureSupplier);

        // 2. Registramos en paralelo su proveedor observador usando el mismo identificador
        PROVIDER_REGISTER.register(name, () -> new ObserverProviderStructure(AstralSorcery.key(name)));

        return registeredStruct;
    }

    public static void register(IEventBus modEventBus) {
        STRUCTURE_REGISTER.register(modEventBus);
        PROVIDER_REGISTER.register(modEventBus);
    }
}
