/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.constellation.effect;

import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import hellfirepvp.astralsorcery.common.constellation.IWeakConstellation;
import hellfirepvp.astralsorcery.common.util.block.ILocatable;
import net.minecraft.resources.ResourceLocation;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ConstellationEffectProvider
 * Created by HellFirePvP
 * Date: 11.06.2019 / 19:34
 */
public abstract class ConstellationEffectProvider {

    private final IConstellation cst;

    protected ConstellationEffectProvider(@Nullable IConstellation cst) {
        this.cst = cst;
    }

    @Nonnull
    public IConstellation getConstellation() {
        // Si no se pasó en el constructor (es null), es porque estamos usando el Supplier
        return cst;
    }

    public abstract ConstellationEffect createEffect(@Nullable ILocatable origin);

    public static final class Empty extends ConstellationEffectProvider {
        public Empty() {
            super(null);
        }

        @Override
        public ConstellationEffect createEffect(@Nullable ILocatable origin) {
            return null; // El efecto vacío no hace nada
        }
    }
}
