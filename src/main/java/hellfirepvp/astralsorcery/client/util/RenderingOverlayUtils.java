/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.util;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import hellfirepvp.astralsorcery.client.lib.TexturesAS;
import hellfirepvp.astralsorcery.client.resource.BlockAtlasTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Tuple;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;

import java.util.List;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RenderingOverlayUtils
 * Created by HellFirePvP
 * Date: 28.02.2020 / 21:41
 */
public class RenderingOverlayUtils {

    public static void renderDefaultItemDisplay(GuiGraphics graphics, List<Tuple<ItemStack, Integer>> itemStacks) {
        if (itemStacks == null || itemStacks.isEmpty()) return;

        Minecraft mc = Minecraft.getInstance();
        PoseStack poseStack = graphics.pose(); // Extraemos el PoseStack del graphics moderno

        int heightNormal  =  26;
        int heightSplit = 13;
        int width   =  26;
        int offsetX =  30;
        int offsetY =  15;

        Font font = mc.font;

        // 1. OBLIGAR a Minecraft a vaciar lo que tenga en cola antes de hacer nuestro dibujo manual
        graphics.flush();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(GameRenderer::getPositionTexShader);

        // Draw background frame (Renderizado inmediato mediante Tesselator)
        int tempY = offsetY;
        for (int i = 0; i < itemStacks.size(); i++) {
            boolean first = i == 0;
            boolean last = i + 1 == itemStacks.size();
            float currentY = tempY;

            if (first) {
                RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                RenderSystem.setShaderTexture(0, TexturesAS.TEX_OVERLAY_ITEM_FRAME.getTextureLocation());
                RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX, buf -> {
                    Matrix4f offset = poseStack.last().pose();
                    buf.vertex(offset, offsetX,            currentY + heightSplit, 10).uv(0, 0.5F).endVertex();
                    buf.vertex(offset, offsetX + width, currentY + heightSplit, 10).uv(1, 0.5F).endVertex();
                    buf.vertex(offset, offsetX + width,    currentY,               10).uv(1, 0)  .endVertex();
                    buf.vertex(offset, offsetX,               currentY,               10).uv(0, 0)  .endVertex();
                });
                tempY += heightSplit;
            } else {
                RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                RenderSystem.setShaderTexture(0, TexturesAS.TEX_OVERLAY_ITEM_FRAME_EXTENSION.getTextureLocation());
                RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX, buf -> {
                    Matrix4f offset = poseStack.last().pose();
                    buf.vertex(offset, offsetX,            currentY + heightNormal, 10).uv(0, 1).endVertex();
                    buf.vertex(offset, offsetX + width, currentY + heightNormal, 10).uv(1, 1).endVertex();
                    buf.vertex(offset, offsetX + width,    currentY,                10).uv(1, 0).endVertex();
                    buf.vertex(offset, offsetX,               currentY,                10).uv(0, 0).endVertex();
                });
                tempY += heightNormal;
            }
            if (last) {
                float drawY = tempY;
                RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                RenderSystem.setShaderTexture(0, TexturesAS.TEX_OVERLAY_ITEM_FRAME.getTextureLocation());
                RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX, buf -> {
                    Matrix4f offset = poseStack.last().pose();
                    buf.vertex(offset, offsetX,            drawY + heightSplit, 10).uv(0, 1)  .endVertex();
                    buf.vertex(offset, offsetX + width, drawY + heightSplit, 10).uv(1, 1)  .endVertex();
                    buf.vertex(offset, offsetX + width,    drawY,               10).uv(1, 0.5F).endVertex();
                    buf.vertex(offset, offsetX,               drawY,               10).uv(0, 0.5F).endVertex();
                });
                tempY += heightSplit;
            }
        }

        RenderSystem.disableBlend();

        // NOTA: BlockAtlasTexture se mantiene por compatibilidad, pero GuiGraphics gestiona sus texturas internamente.
        BlockAtlasTexture.getInstance().bindTexture();

        // Draw itemstacks on frame (Se añade a la cola diferida de GuiGraphics)
        tempY = offsetY;
        for (Tuple<ItemStack, Integer> stackTpl : itemStacks) {
            graphics.renderItem(stackTpl.getA(), offsetX + 5, tempY + 5);
            graphics.renderItemDecorations(font, stackTpl.getA(), offsetX + 5, tempY + 5);
            tempY += heightNormal;
        }

        // Draw itemstack counts (Se añade a la cola diferida de GuiGraphics)
        poseStack.pushPose();
        poseStack.translate(offsetX + 14, offsetY + 16, 0);
        int txtColor = 0xFFDDDDDD; // CORRECCIÓN: En 1.20.1 el Alpha 00 hace el texto invisible. Forzamos FF (Opaco).

        for (Tuple<ItemStack, Integer> stackTpl : itemStacks) {
            String amountStr = stackTpl.getB() == -1 ? "\u221E" : String.valueOf(stackTpl.getB());
            Component text = Component.literal(amountStr);
            int length = font.width(text);

            poseStack.pushPose();
            poseStack.translate(-length / 3F, 0, 0);
            poseStack.scale(0.7F, 0.7F, 1F);
            if (amountStr.length() > 3) {
                poseStack.scale(0.9F, 0.9F, 1F);
            }

            graphics.drawString(font, text, 0, 0, txtColor, false);

            poseStack.popPose();
            poseStack.translate(0, heightNormal, 0);
        }
        poseStack.popPose();

        // 2. OBLIGAR a GuiGraphics a pintar los ítems y textos de Astral Sorcery AHORA MISMO
        // sobre el fondo que acabamos de dibujar, antes de devolverle el control a Minecraft.
        graphics.flush();
    }

}
