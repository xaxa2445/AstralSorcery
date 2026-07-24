/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.crystal.calc.PropertyUsage;
import hellfirepvp.astralsorcery.common.perk.modifier.PerkAttributeModifier;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryCrystalPropertyUsages
 * Created by HellFirePvP
 * Date: 20.08.2019 / 21:51
 */
public class RegistryCrystalPropertyUsages {

    // Clave de registro personalizada para las utilidades de propiedades de los cristales
    public static final ResourceKey<Registry<PropertyUsage>> KEY_CRYSTAL_PROPERTY_USAGES =
            ResourceKey.createRegistryKey(AstralSorcery.key("crystal_property_usages"));

    // El DeferredRegister centralizado apuntando a nuestra clave personalizada
    public static final DeferredRegister<PropertyUsage> USAGES_REGISTER =
            DeferredRegister.create(KEY_CRYSTAL_PROPERTY_USAGES, AstralSorcery.MODID);

    // =========================================================================
    // REGISTRO DE VARIABLES MODERNAS (Hilos de lectura y escritura unificados)
    // =========================================================================

    public static final RegistryObject<PropertyUsage> USE_RITUAL_EFFECT =
            USAGES_REGISTER.register("ritual.effect", () -> new PropertyUsage(AstralSorcery.key("ritual.effect")));

    public static final RegistryObject<PropertyUsage> USE_RITUAL_RANGE =
            USAGES_REGISTER.register("ritual.range", () -> new PropertyUsage(AstralSorcery.key("ritual.range")));

    public static final RegistryObject<PropertyUsage> USE_COLLECTOR_CRYSTAL =
            USAGES_REGISTER.register("collector", () -> new PropertyUsage(AstralSorcery.key("collector")));

    public static final RegistryObject<PropertyUsage> USE_LENS_TRANSFER =
            USAGES_REGISTER.register("lens.transfer", () -> new PropertyUsage(AstralSorcery.key("lens.transfer")));

    public static final RegistryObject<PropertyUsage> USE_LENS_EFFECT =
            USAGES_REGISTER.register("lens.effect", () -> new PropertyUsage(AstralSorcery.key("lens.effect")));

    public static final RegistryObject<PropertyUsage> USE_TOOL_DURABILITY =
            USAGES_REGISTER.register("tool.durability", () -> new PropertyUsage(AstralSorcery.key("tool.durability")));

    public static final RegistryObject<PropertyUsage> USE_TOOL_EFFECTIVENESS =
            USAGES_REGISTER.register("tool.effectiveness", () -> new PropertyUsage(AstralSorcery.key("tool.effectiveness")));

    private RegistryCrystalPropertyUsages() {}

    /**
     * Reemplaza la vieja lista manual estática obteniendo dinámicamente
     * todos los valores procesados y escritos de forma segura por Forge.
     */
    public static Collection<PropertyUsage> getUsages() {
        if (!USAGES_REGISTER.getEntries().isEmpty()) {
            return USAGES_REGISTER.getEntries().stream()
                    .map(RegistryObject::get)
                    .collect(Collectors.toList());
        }
        return Collections.emptyList();
    }

    /**
     * Enlaza el DeferredRegister al bus de eventos principal del mod.
     * Llama a esto en el constructor de tu clase principal (AstralSorcery.java)
     */
    public static void register(IEventBus modEventBus) {
        USAGES_REGISTER.register(modEventBus);
    }
}