/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.crystal.CrystalAttributes;
import hellfirepvp.astralsorcery.common.crystal.CrystalProperty;
import hellfirepvp.astralsorcery.common.crystal.calc.PropertySource;
import hellfirepvp.astralsorcery.common.crystal.calc.PropertyUsage;
import hellfirepvp.astralsorcery.common.crystal.property.*;
import hellfirepvp.astralsorcery.common.crystal.source.Crystal;
import hellfirepvp.astralsorcery.common.crystal.source.Ritual;

import hellfirepvp.astralsorcery.common.perk.modifier.PerkAttributeModifier;
import hellfirepvp.astralsorcery.common.starlight.transmission.base.crystal.IndependentCrystalSource;
import hellfirepvp.astralsorcery.common.tile.TileCollectorCrystal;
import hellfirepvp.astralsorcery.common.tile.TileRitualPedestal;
import hellfirepvp.astralsorcery.common.tile.network.StarlightReceiverRitualPedestal;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;

import static hellfirepvp.astralsorcery.common.lib.CrystalPropertiesAS.*;
import static hellfirepvp.astralsorcery.common.lib.CrystalPropertiesAS.Properties.*;
import static hellfirepvp.astralsorcery.common.lib.CrystalPropertiesAS.Sources.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryCrystalProperties
 * Created by HellFirePvP
 * Date: 20.08.2019 / 21:51
 */
public class RegistryCrystalProperties {

    private RegistryCrystalProperties() {}

    public static final ResourceKey<Registry<CrystalProperty>> KEY_CRYSTAL_PROPERTIES =
            ResourceKey.createRegistryKey(AstralSorcery.key("crystal_properties"));
    public static final DeferredRegister<CrystalProperty> PROPERTIES_REGISTER =
            DeferredRegister.create(KEY_CRYSTAL_PROPERTIES, AstralSorcery.MODID);

    // B) Registro de Sets de Atributos complejos
    public static final ResourceKey<Registry<CrystalAttributes>> KEY_CRYSTAL_ATTRIBUTES =
            ResourceKey.createRegistryKey(AstralSorcery.key("crystal_attributes"));
    public static final DeferredRegister<CrystalAttributes> ATTRIBUTES_REGISTER =
            DeferredRegister.create(KEY_CRYSTAL_ATTRIBUTES, AstralSorcery.MODID);

    private static final List<CrystalProperty> EFFECTS = new ArrayList<>();

    public static void addProperty(CrystalProperty effect) {
        EFFECTS.add(effect);
    }

    public static Collection<CrystalProperty> getProperty() {
        return Collections.unmodifiableCollection(EFFECTS);
    }

    public static final RegistryObject<CrystalProperty> PROPERTY_SIZE = PROPERTIES_REGISTER.register("size", PropertySize::new);
    public static final RegistryObject<CrystalProperty> PROPERTY_PURITY = PROPERTIES_REGISTER.register("purity", PropertyPurity::new);
    public static final RegistryObject<CrystalProperty> PROPERTY_SHAPE = PROPERTIES_REGISTER.register("shape", PropertyShape::new);
    public static final RegistryObject<CrystalProperty> PROPERTY_TOOL_DURABILITY = PROPERTIES_REGISTER.register("tool_durability", PropertyToolDurability::new);
    public static final RegistryObject<CrystalProperty> PROPERTY_TOOL_EFFICIENCY = PROPERTIES_REGISTER.register("tool_efficiency", PropertyToolEfficiency::new);
    public static final RegistryObject<CrystalProperty> PROPERTY_RITUAL_EFFECT = PROPERTIES_REGISTER.register("ritual_effect", PropertyRitualEffect::new);
    public static final RegistryObject<CrystalProperty> PROPERTY_RITUAL_RANGE = PROPERTIES_REGISTER.register("ritual_range", PropertyRitualRange::new);
    public static final RegistryObject<CrystalProperty> PROPERTY_COLLECTOR_COLLECTION_RATE = PROPERTIES_REGISTER.register("collector_collection_rate", PropertyCollectionRate::new);

    // Propiedades de Constelaciones
    public static final RegistryObject<CrystalProperty> PROPERTY_CST_AEVITAS = PROPERTIES_REGISTER.register("cst_aevitas", () -> new PropertyConstellation("aevitas", RegistryConstellations.AEVITAS));
    public static final RegistryObject<CrystalProperty> PROPERTY_CST_DISCIDIA = PROPERTIES_REGISTER.register("cst_discidia", () -> new PropertyConstellation("discidia", RegistryConstellations.DISCIDIA));
    public static final RegistryObject<CrystalProperty> PROPERTY_CST_ARMARA = PROPERTIES_REGISTER.register("cst_armara", () -> new PropertyConstellation("armara", RegistryConstellations.ARMARA));
    public static final RegistryObject<CrystalProperty> PROPERTY_CST_VICIO = PROPERTIES_REGISTER.register("cst_vicio", () -> new PropertyConstellation("vicio", RegistryConstellations.VICIO));
    public static final RegistryObject<CrystalProperty> PROPERTY_CST_EVORSIO = PROPERTIES_REGISTER.register("cst_evorsio", () -> new PropertyConstellation("evorsio", RegistryConstellations.EVORSIO));
    public static final RegistryObject<CrystalProperty> PROPERTY_CST_LUCERNA = PROPERTIES_REGISTER.register("cst_lucerna", () -> new PropertyConstellation("lucerna", RegistryConstellations.LUCERNA));
    public static final RegistryObject<CrystalProperty> PROPERTY_CST_MINERALIS = PROPERTIES_REGISTER.register("cst_mineralis", () -> new PropertyConstellation("mineralis", RegistryConstellations.MINERALIS));
    public static final RegistryObject<CrystalProperty> PROPERTY_CST_OCTANS = PROPERTIES_REGISTER.register("cst_octans", () -> new PropertyConstellation("octans", RegistryConstellations.OCTANS));
    public static final RegistryObject<CrystalProperty> PROPERTY_CST_BOOTES = PROPERTIES_REGISTER.register("cst_bootes", () -> new PropertyConstellation("bootes", RegistryConstellations.BOOTES));
    public static final RegistryObject<CrystalProperty> PROPERTY_CST_HOROLOGIUM = PROPERTIES_REGISTER.register("cst_horologium", () -> new PropertyConstellation("horologium", RegistryConstellations.HOROLOGIUM));
    public static final RegistryObject<CrystalProperty> PROPERTY_CST_FORNAX = PROPERTIES_REGISTER.register("cst_fornax", () -> new PropertyConstellation("fornax", RegistryConstellations.FORNAX));
    public static final RegistryObject<CrystalProperty> PROPERTY_CST_PELOTRIO = PROPERTIES_REGISTER.register("cst_pelotrio", () -> new PropertyConstellation("pelotrio", RegistryConstellations.PELOTRIO));

    public static PropertySource<StarlightReceiverRitualPedestal, Ritual> SOURCE_RITUAL_PEDESTAL;
    public static PropertySource<TileRitualPedestal, Ritual> SOURCE_TILE_RITUAL_PEDESTAL;
    public static PropertySource<IndependentCrystalSource, Crystal> SOURCE_COLLECTOR_CRYSTAL;
    public static PropertySource<TileCollectorCrystal, Crystal> SOURCE_TILE_COLLECTOR_CRYSTAL;

    private static final List<CrystalAttributes> ATTRIBUTES = new ArrayList<>();

    public static void addAttribute(CrystalAttributes effect) {
        ATTRIBUTES.add(effect);
    }

    public static Collection<CrystalAttributes> getAttribute() {
        return Collections.unmodifiableCollection(ATTRIBUTES);
    }

    public static CrystalAttributes CREATIVE_CRYSTAL_TOOL_ATTRIBUTES;
    public static CrystalAttributes WORLDGEN_SHRINE_COLLECTOR_ATTRIBUTES;
    public static CrystalAttributes CREATIVE_ROCK_COLLECTOR_ATTRIBUTES;
    public static CrystalAttributes CREATIVE_CELESTIAL_COLLECTOR_ATTRIBUTES;
    public static CrystalAttributes LENS_PRISM_CREATIVE_ATTRIBUTES;

    public static void register(IEventBus modEventBus) {
        PROPERTIES_REGISTER.register(modEventBus);
        ATTRIBUTES_REGISTER.register(modEventBus);
    }

    public static void onCommonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            SOURCE_RITUAL_PEDESTAL = new PropertySource<StarlightReceiverRitualPedestal, Ritual>(AstralSorcery.key("ritual_network")) {
                @Override
                public Ritual createInstance(StarlightReceiverRitualPedestal obj) {
                    return new Ritual(this, obj.getChannelingType(), obj.getChannelingTrait());
                }
            };
            SOURCE_TILE_RITUAL_PEDESTAL = new PropertySource<TileRitualPedestal, Ritual>(AstralSorcery.key("ritual_tile")) {
                @Override
                public Ritual createInstance(TileRitualPedestal obj) {
                    return new Ritual(this, obj.getRitualConstellation(), obj.getRitualTrait());
                }
            };
            SOURCE_COLLECTOR_CRYSTAL = new PropertySource<IndependentCrystalSource, Crystal>(AstralSorcery.key("crystal_network")) {
                @Override
                public Crystal createInstance(IndependentCrystalSource obj) {
                    return new Crystal(this, obj.getStarlightType());
                }
            };
            SOURCE_TILE_COLLECTOR_CRYSTAL = new PropertySource<TileCollectorCrystal, Crystal>(AstralSorcery.key("crystal_tile")) {
                @Override
                public Crystal createInstance(TileCollectorCrystal obj) {
                    return new Crystal(this, obj.getAttunedConstellation());
                }
            };
            CREATIVE_CRYSTAL_TOOL_ATTRIBUTES = CrystalAttributes.Builder.newBuilder(false)
                    .addProperty(PROPERTY_SIZE.get(), 3).addProperty(PROPERTY_SHAPE.get(), 3)
                    .addProperty(PROPERTY_TOOL_DURABILITY.get(), 3).addProperty(PROPERTY_TOOL_EFFICIENCY.get(), 3).build();

            WORLDGEN_SHRINE_COLLECTOR_ATTRIBUTES = CrystalAttributes.Builder.newBuilder(false)
                    .addProperty(PROPERTY_SIZE.get(), 2).addProperty(PROPERTY_SHAPE.get(), 2)
                    .addProperty(PROPERTY_PURITY.get(), 2).addProperty(PROPERTY_COLLECTOR_COLLECTION_RATE.get(), 2).build();

            CREATIVE_ROCK_COLLECTOR_ATTRIBUTES = CrystalAttributes.Builder.newBuilder(false)
                    .addProperty(PROPERTY_SIZE.get(), 3).addProperty(PROPERTY_SHAPE.get(), 3)
                    .addProperty(PROPERTY_PURITY.get(), 2).addProperty(PROPERTY_COLLECTOR_COLLECTION_RATE.get(), 3).build();

            CREATIVE_CELESTIAL_COLLECTOR_ATTRIBUTES = CrystalAttributes.Builder.newBuilder(false)
                    .addProperty(PROPERTY_SIZE.get(), 3).addProperty(PROPERTY_SHAPE.get(), 3)
                    .addProperty(PROPERTY_PURITY.get(), 2).addProperty(PROPERTY_COLLECTOR_COLLECTION_RATE.get(), 3).build();

            LENS_PRISM_CREATIVE_ATTRIBUTES = CrystalAttributes.Builder.newBuilder(false)
                    .addProperty(PROPERTY_PURITY.get(), 2).addProperty(PROPERTY_SHAPE.get(), 3).build();
        });
    }
}
