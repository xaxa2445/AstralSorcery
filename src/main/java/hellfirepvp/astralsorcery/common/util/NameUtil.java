/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.util;

import com.google.common.base.CaseFormat;
import com.google.common.base.Function;
import hellfirepvp.astralsorcery.AstralSorcery;
import net.minecraft.resources.ResourceLocation;

import javax.annotation.Nullable;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: NameUtil
 * Created by HellFirePvP
 * Date: 23.09.2019 / 18:09
 */
public class NameUtil {

    public static final Function<String, ResourceLocation> AS_RESOURCE = AstralSorcery::key;

    public static ResourceLocation prefixPath(ResourceLocation key, String prefix) {
        String path = (prefix + key.getPath()).toLowerCase(java.util.Locale.ROOT);
        return new ResourceLocation(key.getNamespace(), path);
    }

    public static ResourceLocation suffixPath(ResourceLocation key, String suffix) {
        String path = (key.getPath() + suffix).toLowerCase(java.util.Locale.ROOT);
        return new ResourceLocation(key.getNamespace(), path);
    }

    public static ResourceLocation fromClass(Object object) {
        return fromClass(object, null);
    }

    public static ResourceLocation fromClass(Class<?> clazz) {
        return fromClass(clazz, null);
    }

    public static ResourceLocation fromClass(Object object, @Nullable String cutPrefix) {
        return fromClass(object, cutPrefix, null);
    }

    public static ResourceLocation fromClass(Class<?> clazz, @Nullable String cutPrefix) {
        return fromClass(clazz, cutPrefix, null);
    }

    public static ResourceLocation fromClass(Object object, @Nullable String cutPrefix, @Nullable String cutSuffix) {
        return fromClass(object.getClass(), cutPrefix, cutSuffix);
    }

    public static ResourceLocation fromClass(Class<?> clazz, @Nullable String cutPrefix, @Nullable String cutSuffix) {
        String name = clazz.getSimpleName();
        if (clazz.getEnclosingClass() != null) {
            name = clazz.getEnclosingClass().getSimpleName() + name;
        }
        if (cutPrefix != null && name.startsWith(cutPrefix)) {
            name = name.substring(cutPrefix.length());
        }
        if (cutSuffix != null && name.endsWith(cutSuffix)) {
            name = name.substring(0, name.length() - cutSuffix.length());
        }

        // Convierte CamelCase a lower_underscore (ej: EntityLightBeam -> entity_light_beam)
        name = CaseFormat.UPPER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, name);

        // Utilizamos el método key que ya corregimos en AstralSorcery.java
        return AstralSorcery.key(name);
    }
}
