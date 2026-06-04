/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.constellation.mantle.MantleEffect;
import hellfirepvp.astralsorcery.common.constellation.mantle.effect.*;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static hellfirepvp.astralsorcery.common.lib.MantleEffectsAS.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryMantleEffects
 * Created by HellFirePvP
 * Date: 17.02.2020 / 20:35
 */
public class RegistryMantleEffects {

    public static final ResourceKey<Registry<MantleEffect>> KEY_CONSTELLATION_MANTLE_EFFECTS =
            ResourceKey.createRegistryKey(AstralSorcery.key("constellation_mantle_effects"));

    // 2. Creamos el DeferredRegister usando la ResourceKey anterior
    public static final DeferredRegister<MantleEffect> REGISTER =
            DeferredRegister.create(KEY_CONSTELLATION_MANTLE_EFFECTS, AstralSorcery.MODID);

    private static final List<MantleEffect> EFFECTS = new ArrayList<>();

    public static void addEffect(MantleEffect effect) {
        EFFECTS.add(effect);
    }

    public static Collection<MantleEffect> getEffects() {
        return Collections.unmodifiableCollection(EFFECTS);
    }

    public static final RegistryObject<MantleEffect> AEVITAS = REGISTER.register("aevitas",
            MantleEffectAevitas::new);

    public static final RegistryObject<MantleEffect> ARMARA = REGISTER.register("armara",
            MantleEffectArmara::new);

    public static final RegistryObject<MantleEffect> BOOTES = REGISTER.register("bootes",
            MantleEffectBootes::new);

    public static final RegistryObject<MantleEffect> DISCIDIA = REGISTER.register("discidia",
            MantleEffectDiscidia::new);

    public static final RegistryObject<MantleEffect> EVORSIO = REGISTER.register("evorsio",
            MantleEffectEvorsio::new);

    public static final RegistryObject<MantleEffect> FORNAX = REGISTER.register("fornax",
            MantleEffectFornax::new);

    public static final RegistryObject<MantleEffect> HOROLOGIUM = REGISTER.register("horologium",
            MantleEffectHorologium::new);

    public static final RegistryObject<MantleEffect> LUCERNA = REGISTER.register("lucerna",
            MantleEffectLucerna::new);

    public static final RegistryObject<MantleEffect> MINERALIS = REGISTER.register("mineralis",
            MantleEffectMineralis::new);

    public static final RegistryObject<MantleEffect> OCTANS = REGISTER.register("octans",
            MantleEffectOctans::new);

    public static final RegistryObject<MantleEffect> PELOTRIO = REGISTER.register("pelotrio",
            MantleEffectPelotrio::new);

    public static final RegistryObject<MantleEffect> VICIO = REGISTER.register("vicio",
            MantleEffectVicio::new);

    private RegistryMantleEffects() {}

    // 4. Conectamos este DeferredRegister al bus de eventos de Forge
    public static void register(IEventBus modEventBus) {
        REGISTER.register(modEventBus);
    }
}

