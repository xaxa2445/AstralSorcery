/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.effect.vfx;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import hellfirepvp.astralsorcery.client.effect.EntityDynamicFX;
import hellfirepvp.astralsorcery.client.effect.EntityVisualFX;
import hellfirepvp.astralsorcery.client.effect.context.base.BatchRenderContext;
import hellfirepvp.astralsorcery.client.render.IDrawRenderTypeBuffer;
import hellfirepvp.astralsorcery.client.resource.AbstractRenderableTexture;
import hellfirepvp.astralsorcery.client.resource.BlockAtlasTexture;
import hellfirepvp.astralsorcery.client.resource.SpriteSheetResource;
import hellfirepvp.astralsorcery.client.util.RenderingDrawUtils;
import hellfirepvp.astralsorcery.client.util.RenderingVectorUtils;
import hellfirepvp.astralsorcery.common.util.data.Vector3;
import hellfirepvp.observerlib.client.util.RenderTypeDecorator;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;

import java.awt.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: FXSpritePlane
 * Created by HellFirePvP
 * Date: 18.07.2019 / 00:25
 */
public class FXSpritePlane extends EntityVisualFX implements EntityDynamicFX {

    private float lastRenderDegree = 0F;

    private Vector3 axis = Vector3.RotAxis.Y_AXIS;
    private int ticksPerFullRot = 100;
    private float fixDegree = 0;
    private float spriteDisplayFactor = 1F;

    private SpriteSheetResource sprite = null;

    public FXSpritePlane(Vector3 pos) {
        super(pos);
    }

    public FXSpritePlane setSprite(AbstractRenderableTexture tex) {
        return this.setSprite(new SpriteSheetResource(tex));
    }

    public FXSpritePlane setSprite(SpriteSheetResource sprite) {
        this.sprite = sprite;
        return this;
    }

    public FXSpritePlane setSpriteDisplayFactor(float spriteDisplayFactor) {
        this.spriteDisplayFactor = spriteDisplayFactor;
        return this;
    }

    public FXSpritePlane setAxis(Vector3 axis) {
        this.axis = axis.clone();
        return this;
    }

    public FXSpritePlane setTicksPerFullRotation(int ticksPerFullRot) {
        this.ticksPerFullRot = ticksPerFullRot;
        return this;
    }

    public FXSpritePlane setNoRotation(float fixedDregree) {
        this.ticksPerFullRot = -1;
        this.fixDegree = fixedDregree;
        return this;
    }

    @Override
    public <T extends EntityVisualFX> void render(BatchRenderContext<T> ctx, PoseStack renderStack, VertexConsumer vb, float pTicks) {}

    @Override
    public <T extends EntityVisualFX & EntityDynamicFX> void renderNow(BatchRenderContext<?> ctx, PoseStack renderStack, MultiBufferSource drawBuffer, float pTicks) {
        IDrawRenderTypeBuffer draw = (IDrawRenderTypeBuffer) drawBuffer;
        SpriteSheetResource ssr = this.sprite != null ? this.sprite : ctx.getSprite();

        // Obtención de UVs individuales
        float u = ssr.getUOffset(this, pTicks, spriteDisplayFactor);
        float v = ssr.getVOffset(this, pTicks, spriteDisplayFactor);
        float uLength = ssr.getUWidth();
        float vLength = ssr.getVWidth();

        Vector3 vec = this.getRenderPosition(pTicks);
        vec.subtract(RenderingVectorUtils.getStandardTranslationRemovalVector(pTicks));
        float scale = this.getScale(pTicks);

        int alpha = this.getAlpha(pTicks);
        Color color = this.getColor(pTicks);

        Vector3 currentAxis = this.axis.clone();
        float deg;

        if (ticksPerFullRot > 0) {
            // SOLUCIÓN AL BUG DE FPS: Calcular ángulos fijos basados en los ticks lógicos
            float prevAnglePercent = ((float) (getAge() - 1)) / ((float) ticksPerFullRot);
            float currentAnglePercent = ((float) getAge()) / ((float) ticksPerFullRot);

            float prevDeg = prevAnglePercent * 360F;
            float currentDeg = currentAnglePercent * 360F;

            // Interpolación matemática limpia usando la fracción de tick parcial (pTicks)
            deg = RenderingVectorUtils.interpolateRotation(prevDeg, currentDeg, pTicks);
        } else {
            deg = fixDegree;
        }

        // Configuración del decorador de RenderType para el manejo del bindeo heredado
        RenderType decorated = RenderTypeDecorator.wrapSetup(ctx.getRenderType(),
                ssr::bindTexture,
                () -> BlockAtlasTexture.getInstance().bindTexture());

        VertexConsumer buf = draw.getBuffer(decorated);

        RenderingDrawUtils.renderAngleRotatedTexturedRectVB(renderStack, buf, vec,
                currentAxis, (float) Math.toRadians(deg), scale,
                u, v, uLength, vLength,
                color.getRed(), color.getGreen(), color.getBlue(), alpha,
                net.minecraft.client.renderer.LightTexture.FULL_BRIGHT);

        draw.draw();
    }
}
