/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery;

import hellfirepvp.astralsorcery.client.ClientProxy;
import hellfirepvp.astralsorcery.common.CommonProxy;
import hellfirepvp.astralsorcery.common.auxiliary.tabs.AstralTab;
import hellfirepvp.astralsorcery.common.base.patreon.PatreonDataManager;
import hellfirepvp.astralsorcery.common.constellation.ConstellationRegistry;
import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import hellfirepvp.astralsorcery.common.constellation.effect.ConstellationEffectProvider;
import hellfirepvp.astralsorcery.common.constellation.engraving.EngravingEffect;
import hellfirepvp.astralsorcery.common.constellation.mantle.MantleEffect;
import hellfirepvp.astralsorcery.common.crafting.recipe.altar.effect.AltarRecipeEffect;
import hellfirepvp.astralsorcery.common.crystal.CrystalAttributes;
import hellfirepvp.astralsorcery.common.crystal.CrystalProperty;
import hellfirepvp.astralsorcery.common.crystal.calc.PropertyUsage;
import hellfirepvp.astralsorcery.common.fluid.ASFluidTypes;
import hellfirepvp.astralsorcery.common.lib.*;
import hellfirepvp.astralsorcery.common.perk.PerkConverter;
import hellfirepvp.astralsorcery.common.perk.modifier.PerkAttributeModifier;
import hellfirepvp.astralsorcery.common.perk.reader.PerkAttributeReader;
import hellfirepvp.astralsorcery.common.perk.type.PerkAttributeType;
import hellfirepvp.astralsorcery.common.registry.*;
import hellfirepvp.astralsorcery.common.registry.internal.RegistryMatchableStructure;
import hellfirepvp.astralsorcery.common.starlight.transmission.registry.SourceClassRegistry;
import hellfirepvp.astralsorcery.common.starlight.transmission.registry.TransmissionClassRegistry;
import hellfirepvp.astralsorcery.common.structure.types.StructureType;
import hellfirepvp.observerlib.api.util.PatternBlockArray;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation; // CORRECCIÓN: Nuevo paquete en 1.20.1
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.*;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.data.loading.DatagenModLoader; // Actualizado para 1.20.1
import net.minecraftforge.registries.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.annotation.Nullable;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: AstralSorcery
 * Created by HellFirePvP
 * Date: 19.04.2019 / 18:14
 */
@Mod(AstralSorcery.MODID)
public class AstralSorcery {

    public static final String MODID = "astralsorcery";
    public static final String NAME = "Astral Sorcery";

    public static Logger log = LogManager.getLogger(NAME);

    private static AstralSorcery instance;
    private static ModContainer modContainer;
    private final CommonProxy proxy;

    public AstralSorcery() {
        try {
        // 1. Guardar instancia
        instance = this;
        modContainer = ModLoadingContext.get().getActiveContainer(); // <-- ¡AÑADE ESTO AQUÍ!
        log.info("AstralSorcery() - constructor start");

        // 2. Configurar el Proxy (igual que en ObserverLib)
        this.proxy = DistExecutor.unsafeRunForDist(() -> ClientProxy::new, () -> CommonProxy::new);
        log.info("AstralSorcery() - created proxy: {}", this.proxy.getClass().getSimpleName());

        // 3. Inicializar y "Enchufar" los buses
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        log.info("AstralSorcery() - registering DeferredRegisters and init hooks on mod event bus");
        RegistryFluids.register(modBus);
        RegistryFluids.registerFluids();
        RegistrySounds.init();
        RegistryBlocks.init(modBus);
        RegistryItems.init(modBus);
        RegistryWorldGeneration.init(modBus);
        RegistryTileEntities.init(modBus);
        RegistryEntities.register(modBus);
        AstralTab.register(modBus);
        log.info("AstralSorcery() - registry registration complete");

        // Aquí es donde sucede la magia: el proxy se encarga de llamar
        // a los registros viejos en el momento adecuado.
        RegistryEffects.register(modBus);
        RegistryConstellations.register(modBus);
        RegistryConstellationEffects.register(modBus);
        RegistryMantleEffects.register(modBus);
        RegistryEngravingEffects.register(modBus);
        RegistryPerkAttributeTypes.register(modBus);
        RegistryPerkAttributeReaders.register(modBus);
        RegistryPerkConverters.register(modBus);
        RegistryPerkCustomModifiers.register(modBus);
        RegistryStructures.register(modBus);
        RegistryStructureTypes.register(modBus);
        RegistryCrystalProperties.register(modBus);
        RegistryLoot.register(modBus);
        RegistryCrystalPropertyUsages.register(modBus);
        modBus.addListener(RegistryCrystalProperties::onCommonSetup);
        RegistryRecipeTypes.init();
        RegistryRecipeSerializers.register(modBus);
        modBus.addListener(RegistryRecipeTypes::onRegisterRecipeTypes);
        RegistryRecipeTypes.register(modBus);
        RegistryMatchableStructure.register(modBus);
        RegistrySounds.SOUNDS.register(modBus);
        EnchantmentsAS.ENCHANTMENTS.register(modBus);
        ContainerTypesAS.CONTAINERS.register(modBus);
        modBus.addListener(this::onCommonSetup);
        modBus.addListener(RegistryPerkAttributeTypes::onCommonSetup);
        modBus.addListener(this::onNewRegistry);
        modBus.addListener(this::setup);
        modBus.addListener(this::clientSetup);
        this.proxy.attachLifecycle(modBus);
        log.info("AstralSorcery() - constructor finished");
        } catch (Throwable t) {
            // Esto va a forzar a Java a imprimir el error real en la consola antes del shutdown
            System.err.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            System.err.println("ERROR CRÍTICO DETECTADO EN EL CONSTRUCTOR DE ASTRAL SORCERY:");
            t.printStackTrace();
            System.err.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            throw new RuntimeException("Fallo forzado para debug", t);
        }
    }

    private void setup(final FMLCommonSetupEvent event) {
        log.info("AstralSorcery.setup() - called");

        // 1. Corremos la inicialización del proxy en el hilo de setup principal (EVITA EL NULL POINTER)
        log.info("Inicializando sistemas lógicos de Astral Sorcery...");
        this.proxy.initialize();

        log.info("Adjuntando manejadores de eventos...");
        this.proxy.attachEventHandlers(MinecraftForge.EVENT_BUS);

        // 2. Solo dejamos dentro de enqueueWork lo que obligatoriamente requiera procesamiento síncrono seguro (Thread-Safe con Minecraft)
        event.enqueueWork(() -> {
            log.info("AstralSorcery.setup() - running enqueued setup work");
            TransmissionClassRegistry.setupRegistry();
            SourceClassRegistry.setupRegistry();
            RegistryResearch.init();
            AstralSorcery.log.info("Registrando Signature Items de las constelaciones de forma segura...");
            RegistryConstellations.registerSignatureItems();
            log.info("AstralSorcery.setup() - enqueued setup work completed");
        });
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        log.info("AstralSorcery.clientSetup() - called");
        event.enqueueWork(() -> {
            log.info("AstralSorcery.clientSetup() - running enqueued client setup work");
            RegistryBlockRenderTypes.init();
            log.info("AstralSorcery.clientSetup() - client setup work completed");
        });
    }


    public static AstralSorcery getInstance() {
        return instance;
    }

    public static ModContainer getModContainer() {
        return modContainer;
    }

    public static CommonProxy getProxy() {
        return getInstance().proxy;
    }

    /**
     * Genera una ResourceLocation bajo el namespace del mod.
     * Este método es el que causaba el conflicto de tipos en las texturas.
     */
    public static ResourceLocation key(String path) {
        return new ResourceLocation(AstralSorcery.MODID, path);
    }

    public static boolean isDoingDataGeneration() {
        return DatagenModLoader.isRunningDataGen();
    }

    private void onNewRegistry(NewRegistryEvent event) {
        // 1. Constelaciones
        event.create(new RegistryBuilder<IConstellation>()
                .setName(RegistryConstellations.KEY_CONSTELLATIONS.location())
                .setDefaultKey(AstralSorcery.key("none"))
                .add(new IForgeRegistry.AddCallback<IConstellation>() {
                    @Override
                    public void onAdd(IForgeRegistryInternal<IConstellation> owner, RegistryManager registryManager, int id, ResourceKey<IConstellation> key, IConstellation obj, @Nullable IConstellation oldObj) {
                        if (obj != null) {
                            ConstellationRegistry.addConstellation(obj);
                            System.out.println("DEBUG: Constelación registrada: " + obj.getRegistryName());
                        }
                    }
                }));

        // 2. Efectos de Constelación
        event.create(new RegistryBuilder<ConstellationEffectProvider>()
                .setName(RegistryConstellationEffects.KEY_CONSTELLATION_EFFECTS.location())
                .setDefaultKey(AstralSorcery.key("none")));

        // 3. Efectos de Manto
        event.create(new RegistryBuilder<MantleEffect>()
                .setName(RegistryMantleEffects.KEY_CONSTELLATION_MANTLE_EFFECTS.location())
                .setDefaultKey(AstralSorcery.key("none")));

        // 4. Efectos de Grabado
        event.create(new RegistryBuilder<EngravingEffect>()
                .setName(RegistryEngravingEffects.KEY_CONSTELLATION_ENGRAVING_EFFECTS.location())
                .setDefaultKey(AstralSorcery.key("none")));

        // 5. Atributos de Perk
        event.create(new RegistryBuilder<PerkAttributeType>()
                .setName(RegistryPerkAttributeTypes.KEY_PERK_ATTRIBUTE_TYPES.location())
                .setDefaultKey(AstralSorcery.key("none")));
        // 6. Lectores de Perk
        event.create(new RegistryBuilder<PerkAttributeReader>()
                .setName(RegistryPerkAttributeReaders.KEY_PERK_ATTRIBUTE_READERS.location())
                .setDefaultKey(AstralSorcery.key("none")));

        // 7. Convertidores de Perk
        event.create(new RegistryBuilder<PerkConverter>()
                .setName(RegistryPerkConverters.KEY_PERK_ATTRIBUTE_CONVERTERS.location())
                .setDefaultKey(AstralSorcery.key("none")));

        // 8. Modificadores de Perk
        event.create(new RegistryBuilder<PerkAttributeModifier>()
                .setName(RegistryPerkCustomModifiers.KEY_PERK_ATTRIBUTE_MODIFIERS.location())
                .setDefaultKey(AstralSorcery.key("none")));

        // 9 y 10. Estructuras
        event.create(new RegistryBuilder<PatternBlockArray>()
                .setName(RegistryStructures.KEY_STRUCTURE.location())
                .setDefaultKey(AstralSorcery.key("none")));

        event.create(new RegistryBuilder<StructureType>()
                .setName(RegistryStructureTypes.KEY_STRUCTURE_TYPE.location())
                .setDefaultKey(AstralSorcery.key("none")));

        // 11. Propiedades de Cristal
        event.create(new RegistryBuilder<CrystalProperty>()
                .setName(RegistryCrystalProperties.KEY_CRYSTAL_PROPERTIES.location())
                .setDefaultKey(AstralSorcery.key("none")));

        // 12. Atributos de Cristal
        event.create(new RegistryBuilder<CrystalAttributes>()
                .setName(RegistryCrystalProperties.KEY_CRYSTAL_ATTRIBUTES.location())
                .setDefaultKey(AstralSorcery.key("none")));

        // 13. Uso de Propiedades
        event.create(new RegistryBuilder<PropertyUsage>()
                .setName(RegistryCrystalPropertyUsages.KEY_CRYSTAL_PROPERTY_USAGES.location())
                .setDefaultKey(AstralSorcery.key("none")));

        // 14. Efectos de Altar
        event.create(new RegistryBuilder<AltarRecipeEffect>()
                .setName(RegistryRecipeTypes.KEY_ALTAR_EFFECTS.location())
                .setDefaultKey(AstralSorcery.key("none")));
    }

    private void onCommonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            // Este es el puente que inyecta los datos reales en tu clase antigua
            RegistriesAS.REGISTRY_CONSTELLATIONS = RegistryManager.ACTIVE.getRegistry(RegistryConstellations.KEY_CONSTELLATIONS.location());
            RegistriesAS.REGISTRY_CONSTELLATION_EFFECT = RegistryManager.ACTIVE.getRegistry(RegistryConstellationEffects.KEY_CONSTELLATION_EFFECTS.location());
            RegistriesAS.REGISTRY_MANTLE_EFFECT = RegistryManager.ACTIVE.getRegistry(RegistryMantleEffects.KEY_CONSTELLATION_MANTLE_EFFECTS.location());
            RegistriesAS.REGISTRY_ENGRAVING_EFFECT = RegistryManager.ACTIVE.getRegistry(RegistryEngravingEffects.KEY_CONSTELLATION_ENGRAVING_EFFECTS.location());
            RegistriesAS.REGISTRY_STRUCTURE_TYPES = RegistryManager.ACTIVE.getRegistry(RegistryStructureTypes.KEY_STRUCTURE_TYPE.location());
            RegistriesAS.REGISTRY_PERK_ATTRIBUTE_TYPES = RegistryManager.ACTIVE.getRegistry(RegistryPerkAttributeTypes.KEY_PERK_ATTRIBUTE_TYPES.location());
            RegistriesAS.REGISTRY_PERK_ATTRIBUTE_CONVERTERS = RegistryManager.ACTIVE.getRegistry(RegistryPerkConverters.KEY_PERK_ATTRIBUTE_CONVERTERS.location());
            RegistriesAS.REGISTRY_PERK_CUSTOM_MODIFIERS = RegistryManager.ACTIVE.getRegistry(RegistryPerkCustomModifiers.KEY_PERK_ATTRIBUTE_MODIFIERS.location());
            RegistriesAS.REGISTRY_PERK_ATTRIBUTE_READERS = RegistryManager.ACTIVE.getRegistry(RegistryPerkAttributeReaders.KEY_PERK_ATTRIBUTE_READERS.location());
            RegistriesAS.REGISTRY_CRYSTAL_PROPERTIES = RegistryManager.ACTIVE.getRegistry(RegistryCrystalProperties.KEY_CRYSTAL_PROPERTIES.location());
            RegistriesAS.REGISTRY_CRYSTAL_USAGES = RegistryManager.ACTIVE.getRegistry(RegistryCrystalPropertyUsages.KEY_CRYSTAL_PROPERTY_USAGES.location());
            RegistriesAS.REGISTRY_ALTAR_EFFECTS = RegistryManager.ACTIVE.getRegistry(RegistryRecipeTypes.KEY_ALTAR_EFFECTS.location());

            System.out.println("DEBUG: RegistriesAS sincronizado exitosamente.");
        });
    }
}
