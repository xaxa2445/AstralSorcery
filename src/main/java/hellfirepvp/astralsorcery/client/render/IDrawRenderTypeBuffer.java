/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.render;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: IDrawRenderTypeBuffer
 * Created by HellFirePvP
 * Date: 06.06.2020 / 09:38
 */
public interface IDrawRenderTypeBuffer extends MultiBufferSource {

    void draw();

    void draw(RenderType type);

    public static IDrawRenderTypeBuffer defaultBuffer() {
        return of(MultiBufferSource.immediate(Tesselator.getInstance().getBuilder()));
    }

    public static IDrawRenderTypeBuffer of(MultiBufferSource.BufferSource drawBuffer) {
        return new IDrawRenderTypeBuffer() {
            @Override
            public void draw() {
                // No fuerces un shader global.
                // Deja que el bufferSource maneje los batches de cada RenderType.
                drawBuffer.endBatch();
            }

            @Override
            public void draw(RenderType type) {
                RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
                drawBuffer.endBatch(type);
            }

            @Override
            public VertexConsumer getBuffer(RenderType renderType) {
                // Cuando pides un buffer, es el momento en que se define el RenderType.
                // Si el RenderType tiene un shader asociado, Minecraft lo manejará al hacer endBatch.
                return drawBuffer.getBuffer(renderType);
            }
        };
    }
}