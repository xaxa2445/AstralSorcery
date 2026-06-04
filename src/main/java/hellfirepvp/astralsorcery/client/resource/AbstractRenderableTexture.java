/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.resource;

import net.minecraft.client.renderer.RenderStateShard; // Antes RenderState
import net.minecraft.resources.ResourceLocation; // Cambio de paquete

import java.util.Objects;
import java.util.Optional;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: AbstractRenderableTexture
 * Created by HellFirePvP
 * Date: 25.02.2018 / 23:24
 */
public abstract class AbstractRenderableTexture {

    private final ResourceLocation key;

    protected AbstractRenderableTexture(ResourceLocation key) {
        this.key = key;
    }

    public final ResourceLocation getKey() {
        return key;
    }


    public ResourceLocation getTextureLocation() {
        return this.key;
    }

    public abstract void bindTexture();


    public abstract RenderStateShard.TextureStateShard asState();

    public abstract float getUOffset();

    public abstract float getVOffset();

    public abstract float getUWidth();

    public abstract float getVWidth();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AbstractRenderableTexture that = (AbstractRenderableTexture) o;
        return Objects.equals(this.getKey(), that.getKey());
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getKey());
    }

    public static abstract class Full extends AbstractRenderableTexture {

        public Full(ResourceLocation key) {
            super(key);
        }

        @Override
        public float getUOffset() {
            return 0.0F;
        }

        @Override
        public float getVOffset() {
            return 0.0F;
        }

        @Override
        public final float getUWidth() {
            return 1.0F;
        }

        @Override
        public final float getVWidth() {
            return 1.0F;
        }
    }
}
