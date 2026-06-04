/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import hellfirepvp.astralsorcery.common.constellation.IWeakConstellation;
import hellfirepvp.astralsorcery.common.constellation.effect.ConstellationEffect;
import hellfirepvp.astralsorcery.common.constellation.effect.ConstellationEffectProvider;
import hellfirepvp.astralsorcery.common.constellation.effect.aoe.*;

import hellfirepvp.astralsorcery.common.util.block.ILocatable;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.*;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;


/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryConstellationEffects
 * Created by HellFirePvP
 * Date: 27.07.2019 / 15:09
 */
public class RegistryConstellationEffects {

    public static final ResourceKey<Registry<ConstellationEffectProvider>> KEY_CONSTELLATION_EFFECTS =
            ResourceKey.createRegistryKey(AstralSorcery.key("constellation_effects"));

    // 2. Creamos el DeferredRegister usando la llave del registro personalizado
    public static final DeferredRegister<ConstellationEffectProvider> REGISTER =
            DeferredRegister.create(KEY_CONSTELLATION_EFFECTS, AstralSorcery.MODID);

    private static final List<ConstellationEffectProvider> EFFECTS = new ArrayList<>();

    public static void addEffect(ConstellationEffectProvider effect) {
        EFFECTS.add(effect);
    }

    public static Collection<ConstellationEffectProvider> getEffects() {
        return Collections.unmodifiableCollection(EFFECTS);
    }

    public static final RegistryObject<ConstellationEffectProvider> AEVITAS = REGISTER.register("aevitas",
            () -> makeProvider( RegistryConstellations.AEVITAS, CEffectAevitas::new));

    public static final RegistryObject<ConstellationEffectProvider> ARMARA = REGISTER.register("armara",
            () -> makeProvider( RegistryConstellations.ARMARA, CEffectArmara::new));

    public static final RegistryObject<ConstellationEffectProvider> BOOTES = REGISTER.register("bootes",
            () -> makeProvider( RegistryConstellations.BOOTES, CEffectBootes::new));

    public static final RegistryObject<ConstellationEffectProvider> DISCIDIA = REGISTER.register("discidia",
            () -> makeProvider( RegistryConstellations.DISCIDIA, CEffectDiscidia::new));

    public static final RegistryObject<ConstellationEffectProvider> EVORSIO = REGISTER.register("evorsio",
            () -> makeProvider( RegistryConstellations.EVORSIO, CEffectEvorsio::new));

    public static final RegistryObject<ConstellationEffectProvider> FORNAX = REGISTER.register("fornax",
            () -> makeProvider( RegistryConstellations.FORNAX, CEffectFornax::new));

    public static final RegistryObject<ConstellationEffectProvider> HOROLOGIUM = REGISTER.register("horologium",
            () -> makeProvider( RegistryConstellations.HOROLOGIUM, CEffectHorologium::new));

    public static final RegistryObject<ConstellationEffectProvider> LUCERNA = REGISTER.register("lucerna",
            () -> makeProvider( RegistryConstellations.LUCERNA, CEffectLucerna::new));

    public static final RegistryObject<ConstellationEffectProvider> MINERALIS = REGISTER.register("mineralis",
            () -> makeProvider( RegistryConstellations.MINERALIS, CEffectMineralis::new));

    public static final RegistryObject<ConstellationEffectProvider> OCTANS = REGISTER.register("octans",
            () -> makeProvider( RegistryConstellations.OCTANS, CEffectOctans::new));

    public static final RegistryObject<ConstellationEffectProvider> PELOTRIO = REGISTER.register("pelotrio",
            () -> makeProvider( RegistryConstellations.PELOTRIO, CEffectPelotrio::new));

    public static final RegistryObject<ConstellationEffectProvider> VICIO = REGISTER.register("vicio",
            () -> makeProvider( RegistryConstellations.VICIO, CEffectVicio::new));

    private RegistryConstellationEffects() {}

    // 4. Método para enlazar el DeferredRegister al bus de eventos de Forge en la clase principal de tu Mod
    public static void register(IEventBus modEventBus) {
        REGISTER.register(modEventBus);
    }

    // El factory se simplifica porque la lambda del REGISTER ya difiere la ejecución
    private static ConstellationEffectProvider makeProvider(Supplier<? extends IConstellation> constellationSupplier, Function<ILocatable, ? extends ConstellationEffect> effectProvider) {
        // Le pasamos null provisionalmente al super() si es que requiere un objeto en el constructor original,
        // o si hereda un constructor vacío usa uno que no evalúe la instancia inmediatamente.
        // Sobrescribimos el getter para que resuelva de forma segura.
        return new ConstellationEffectProvider(null) {

            @Override
            public IConstellation getConstellation() {
                return constellationSupplier.get();
            }

            @Override
            public ConstellationEffect createEffect(@Nullable ILocatable origin) {
                return effectProvider.apply(origin);
            }
        };
    }
}
