/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.constellation;

import hellfirepvp.astralsorcery.common.constellation.effect.ConstellationEffectProvider;
import hellfirepvp.astralsorcery.common.constellation.mantle.MantleEffect;
import hellfirepvp.astralsorcery.common.lib.RegistriesAS;
import hellfirepvp.astralsorcery.common.registry.RegistryConstellationEffects;
import hellfirepvp.astralsorcery.common.registry.RegistryConstellations;
import hellfirepvp.astralsorcery.common.registry.RegistryMantleEffects;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import javax.annotation.Nullable;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: IWeakConstellation
 * Created by HellFirePvP
 * Date: 03.01.2017 / 13:28
 */
public interface IWeakConstellation extends IConstellation {

    @Nullable
    default public ConstellationEffectProvider getConstellationEffect() {
        return RegistryConstellationEffects.REGISTER.getEntries().stream()
                .map(net.minecraftforge.registries.RegistryObject::get)
                .filter(provider -> provider.getConstellation() == this)
                .findFirst()
                .orElse(null);
    }

    @Nullable
    default public MantleEffect getMantleEffect() {
        var constKey = RegistryConstellations.CONSTELLATIONS.getEntries().stream()
                .filter(ro -> ro.get() == this)
                .map(net.minecraftforge.registries.RegistryObject::getId)
                .findFirst()
                .orElse(null);

        if (constKey == null) return null;

        // 2. Buscamos el manto que se registró con esa misma ID de texto
        return RegistryMantleEffects.REGISTER.getEntries().stream()
                .filter(ro -> ro.getId().equals(constKey))
                .map(net.minecraftforge.registries.RegistryObject::get)
                .findFirst()
                .orElse(null);
    }

    default public MutableComponent getInfoRitualEffect() {
        return Component.translatable(this.getTranslationKey() + ".ritual");
    }

    default public MutableComponent getInfoCorruptedRitualEffect() {
        return Component.translatable(this.getTranslationKey() + ".corruption");
    }

    default public MutableComponent getInfoMantleEffect() {
        return Component.translatable(this.getTranslationKey() + ".mantle");
    }
}
