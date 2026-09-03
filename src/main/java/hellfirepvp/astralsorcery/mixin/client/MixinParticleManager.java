/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.mixin.client;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack; // MatrixStack -> PoseStack
import hellfirepvp.astralsorcery.client.effect.handler.EffectHandler;
import hellfirepvp.astralsorcery.client.util.Blending;
import net.minecraft.client.Camera; // ActiveRenderInfo -> Camera
import net.minecraft.client.particle.ParticleEngine; // ParticleManager -> ParticleEngine
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource; // IRenderTypeBuffer -> MultiBufferSource
import net.minecraft.client.renderer.culling.Frustum; // ClippingHelper -> Frustum
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: MixinParticleManager
 * Created by HellFirePvP
 * Date: 01.01.2022 / 09:52
 */
@Mixin(ParticleEngine.class)
public class MixinParticleManager {

    @Inject(
            method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;Lnet/minecraft/client/renderer/LightTexture;Lnet/minecraft/client/Camera;FLnet/minecraft/client/renderer/culling/Frustum;)V",
            at = @At("RETURN")
    )
    public void renderParticles(PoseStack poseStack, MultiBufferSource.BufferSource buffer,
                                LightTexture lightTexture, Camera camera, float partialTick,
                                Frustum frustum, CallbackInfo ci) {
        // Cerrar cualquier batch pendiente del BufferSource de Minecraft
        // antes de que nosotros toquemos el estado GL
        buffer.endBatch();

        // Crear nuestro propio BufferSource inmediato para tener control total
        // sobre cuándo se aplican los RenderTypes y sus estados de depth
        MultiBufferSource.BufferSource asBuffer = MultiBufferSource.immediate(
                com.mojang.blaze3d.vertex.Tesselator.getInstance().getBuilder()
        );

        EffectHandler.getInstance().render(poseStack, asBuffer, partialTick);

        // Cerrar y enviar a GPU todos nuestros batches
        asBuffer.endBatch();

        // Restaurar estado limpio para que Minecraft continúe correctamente
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(true);
        RenderSystem.disableBlend();
    }
}
