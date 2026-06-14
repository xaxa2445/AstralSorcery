/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.screen.journal.progression;

import com.google.common.collect.Lists;
import com.ibm.icu.impl.Pair;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import hellfirepvp.astralsorcery.client.ClientScheduler;
import hellfirepvp.astralsorcery.client.resource.SpriteSheetResource;
import hellfirepvp.astralsorcery.client.screen.base.WidthHeightScreen;
import hellfirepvp.astralsorcery.client.screen.helper.ScalingPoint;
import hellfirepvp.astralsorcery.client.screen.journal.ScreenJournalPages;
import hellfirepvp.astralsorcery.client.screen.journal.ScreenJournalProgression;
import hellfirepvp.astralsorcery.client.util.Blending;
import hellfirepvp.astralsorcery.client.util.RenderingDrawUtils;
import hellfirepvp.astralsorcery.client.util.RenderingUtils;
import hellfirepvp.astralsorcery.common.data.research.ResearchHelper;
import hellfirepvp.astralsorcery.common.data.research.ResearchNode;
import hellfirepvp.astralsorcery.common.data.research.ResearchProgression;
import hellfirepvp.astralsorcery.common.util.data.Vector3;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ScreenJournalClusterRenderer
 * Created by HellFirePvP
 * Date: 03.08.2019 / 18:06
 */
public class ScreenJournalClusterRenderer {

    private ProgressionSizeHandler progressionSizeHandler;
    private ResearchProgression progression;
    private ScalingPoint mousePointScaled;
    private ScalingPoint previousMousePointScaled;

    private int renderOffsetX, renderOffsetY;
    private int renderGuiHeight, renderGuiWidth;
    private boolean hasPrevOffset = false;

    private float alpha = 1F;

    private Map<Rectangle, ResearchNode> clickableNodes = new HashMap<>();

    public ScreenJournalClusterRenderer(ResearchProgression progression, int guiHeight, int guiWidth, int guiLeft, int guiTop) {
        this.progression = progression;
        this.progressionSizeHandler = new ProgressionSizeHandler(progression);
        this.progressionSizeHandler.setMaxScale(1.2F);
        this.progressionSizeHandler.setMinScale(0.1F);
        this.progressionSizeHandler.setScaleSpeed(0.9F / 20F);
        this.progressionSizeHandler.updateSize();
        this.progressionSizeHandler.forceScaleTo(0.1F);

        this.mousePointScaled = ScalingPoint.createPoint(0, 0, this.progressionSizeHandler.getScalingFactor(), false);
        this.centerMouse();
        this.applyMovedMouseOffset();

        this.renderOffsetX = guiLeft;
        this.renderOffsetY = guiTop;
        this.renderGuiHeight = guiHeight;
        this.renderGuiWidth = guiWidth;
    }

    public boolean propagateClick(ScreenJournalProgression parent, double mouseX, double mouseY) {
        Rectangle frame = new Rectangle(renderOffsetX, renderOffsetY, renderGuiWidth, renderGuiHeight);
        if (frame.contains(mouseX, mouseY)) {
            for (Rectangle r : clickableNodes.keySet()) {
                if (r.contains(mouseX, mouseY)) {
                    ResearchNode clicked = clickableNodes.get(r);
                    Minecraft.getInstance().setScreen(new ScreenJournalPages(parent, clicked));
                    return true;
                }
            }
        }
        return false;
    }

    public void drawMouseHighlight(GuiGraphics renderStack, float zLevel, int mouseX, int mouseY) {
        Rectangle frame = new Rectangle(renderOffsetX, renderOffsetY, renderGuiWidth, renderGuiHeight);

        if (frame.contains(mouseX, mouseY)) {
            for (Map.Entry<Rectangle, ResearchNode> entry : clickableNodes.entrySet()) {
                Rectangle r = entry.getKey();

                if (r.contains(mouseX, mouseY)) {
                    Component name = entry.getValue().getName();
                    float scale = progressionSizeHandler.getScalingFactor();
                    Minecraft mc = Minecraft.getInstance();

                    renderStack.pose().pushPose();

                    // Aplicamos las transformaciones directamente sobre el renderStack principal
                    renderStack.pose().translate(r.getX(), r.getY(), zLevel + 200);
                    renderStack.pose().scale(scale, scale, 1F);

                    // Renderizamos usando el mismo renderStack
                    // Esto garantiza que el tooltip herede la posición y la matriz correctamente
                    RenderingDrawUtils.renderBlueTooltipComponents(
                            renderStack,
                            0, 0, 0,
                            Lists.newArrayList(name),
                            mc.font,
                            false
                    );

                    renderStack.pose().popPose();
                }
            }
        }
    }

    public void centerMouse() {
        Point.Float center = this.progressionSizeHandler.getRelativeCenter();
        this.moveMouse(center.x, center.y);
    }

    public void moveMouse(float changedX, float changedY) {
        if (hasPrevOffset) {
            mousePointScaled.updateScaledPos(
                    progressionSizeHandler.clampX(previousMousePointScaled.getScaledPosX() + changedX),
                    progressionSizeHandler.clampY(previousMousePointScaled.getScaledPosY() + changedY),
                    progressionSizeHandler.getScalingFactor());
        } else {
            mousePointScaled.updateScaledPos(
                    progressionSizeHandler.clampX(changedX),
                    progressionSizeHandler.clampY(changedY),
                    progressionSizeHandler.getScalingFactor());
        }
    }

    public void applyMovedMouseOffset() {
        this.previousMousePointScaled = ScalingPoint.createPoint(
                mousePointScaled.getScaledPosX(),
                mousePointScaled.getScaledPosY(),
                progressionSizeHandler.getScalingFactor(),
                true);
        this.hasPrevOffset = true;
    }

    public void handleZoomOut() {
        this.progressionSizeHandler.handleZoomOut();
        rescale(progressionSizeHandler.getScalingFactor());
    }

    public void handleZoomIn() {
        this.progressionSizeHandler.handleZoomIn();
        rescale(progressionSizeHandler.getScalingFactor());
    }

    public float getMouseX() {
        return mousePointScaled.getPosX();
    }

    public float getMouseY() {
        return mousePointScaled.getPosY();
    }

    private void rescale(float newScale) {
        this.mousePointScaled.rescale(newScale);
        if (this.previousMousePointScaled != null) {
            this.previousMousePointScaled.rescale(newScale);
        }
        moveMouse(0, 0);
    }

    public void drawClusterScreen(GuiGraphics renderStack, WidthHeightScreen parentGui, float zLevel) {
        clickableNodes.clear();

        drawNodesAndConnections(renderStack, parentGui, zLevel);
    }

    private void drawNodesAndConnections(GuiGraphics renderStack, WidthHeightScreen parentGui, float zLevel) {
        alpha = progressionSizeHandler.getScalingFactor(); //between 0.25F and ~1F
        alpha -= 0.25F;
        alpha /= 0.75F;
        alpha = Mth.clamp(alpha, 0F, 1F);

        Map<ResearchNode, Point.Float> displayPositions = new HashMap<>();
        for (ResearchNode node : progression.getResearchNodes()) {
            if (!node.canSee(ResearchHelper.getClientProgress())) {
                continue;
            }
            Point.Float from = this.progressionSizeHandler.scalePointToGui(parentGui, this.mousePointScaled, new Point.Float(node.renderPosX, node.renderPosZ));
            for (ResearchNode target : node.getConnectionsTo()) {
                Point.Float to = this.progressionSizeHandler.scalePointToGui(parentGui, this.mousePointScaled, new Point.Float(target.renderPosX, target.renderPosZ));
                drawConnection(renderStack, from.x, from.y, to.x, to.y, zLevel);
            }

            displayPositions.put(node, from);
        }
        displayPositions.forEach((node, pos) -> renderNodeToGUI(renderStack, node, pos, zLevel));
    }

    private void renderNodeToGUI(GuiGraphics poseStack, ResearchNode node, Point.Float offset, float zLevel) {
        float zoomedWH = progressionSizeHandler.getZoomedWHNode();
        float offsetX = offset.x - zoomedWH / 2F;
        float offsetY = offset.y - zoomedWH / 2F;

        // 🔥 bindTexture reemplazo
        RenderSystem.setShaderTexture(0, node.getBackgroundTexture().resolve().getTextureLocation());

        if (progressionSizeHandler.getScalingFactor() >= 0.7) {
            clickableNodes.put(new Rectangle(
                    Mth.floor(offsetX),
                    Mth.floor(offsetY),
                    Mth.floor(zoomedWH),
                    Mth.floor(zoomedWH)
            ), node);
        }

        drawResearchItemBackground(zoomedWH, offsetX, offsetY, zLevel);

        float pxWH = zoomedWH / 16F;

        switch (node.getNodeRenderType()) {

            case ITEMSTACK:
                poseStack.pose().pushPose();

                poseStack.pose().translate(offsetX, offsetY, 0);
                poseStack.pose().scale(progressionSizeHandler.getScalingFactor(), progressionSizeHandler.getScalingFactor(), 1);
                poseStack.pose().translate(3, 3, 100);
                poseStack.pose().scale(0.75F, 0.75F, 1);

                // 🔥 Render moderno de items
                Minecraft mc = Minecraft.getInstance();

                poseStack.renderItem(node.getRenderItemStack(ClientScheduler.getClientTick()), 0, 0);

                poseStack.pose().popPose();
                break;

            case TEXTURE_SPRITE:
                Color col = node.getTextureColorHint();

                float r = (col.getRed() / 255F) * alpha;
                float g = (col.getGreen() / 255F) * alpha;
                float b = (col.getBlue() / 255F) * alpha;
                float a = (col.getAlpha() / 255F) * alpha;

                SpriteSheetResource res = node.getSpriteTexture().resolveSprite();

                // 🔥 bindTexture moderno
                RenderSystem.setShaderTexture(0, res.getResource().getTextureLocation());

                float u = res.getUOffset(ClientScheduler.getClientTick());
                float v = res.getVOffset(ClientScheduler.getClientTick());
                float uW = res.getUWidth();
                float vW = res.getVWidth();

                poseStack.pose().pushPose();
                poseStack.pose().translate(offsetX, offsetY, 0);

                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.setShader(GameRenderer::getPositionColorTexShader);

                var bufferSource = poseStack.bufferSource();
                var vertexConsumer = bufferSource.getBuffer(RenderType.entityTranslucent(res.getTextureLocation()));

                Matrix4f matrix = poseStack.pose().last().pose();

                vertexConsumer.vertex(matrix, pxWH, zoomedWH - pxWH, zLevel).color(r, g, b, a).uv(u, v + vW).endVertex();
                vertexConsumer.vertex(matrix, zoomedWH - pxWH, zoomedWH - pxWH, zLevel).color(r, g, b, a).uv(u + uW, v + vW).endVertex();
                vertexConsumer.vertex(matrix, zoomedWH - pxWH, pxWH, zLevel).color(r, g, b, a).uv(u + uW, v).endVertex();
                vertexConsumer.vertex(matrix, pxWH, pxWH, zLevel).color(r, g, b, a).uv(u, v).endVertex();

                poseStack.flush();

                poseStack.pose().popPose();
                break;

            default:
                break;
        }
    }

    private void drawConnection(GuiGraphics guiGraphics, float originX, float originY, float targetX, float targetY, float zLevel) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableDepthTest();
        VertexConsumer consumer = guiGraphics.bufferSource().getBuffer(RenderType.debugLineStrip(4.0D));

        long clientTicks = ClientScheduler.getClientTick();
        Vector3 vecOrigin = new Vector3(originX, originY, 0);
        Vector3 line = vecOrigin.vectorFromHereTo(targetX, targetY, 0);
        int segments = Math.max(1, (int) Math.ceil(line.length()));
        int activeSegment = (int) (clientTicks % segments);
        Vector3 segmentIter = line.divide(segments);

        for (int i = 0; i < segments; i++) {
            float brightness = 0.6F + (0.4F * evaluateBrightness(i, activeSegment));

            float x1 = originX + (float)segmentIter.getX() * i;
            float y1 = originY + (float)segmentIter.getY() * i;
            float x2 = originX + (float)segmentIter.getX() * (i + 1);
            float y2 = originY + (float)segmentIter.getY() * (i + 1);

            // Ahora sí, llamamos a tu método modular
            drawLinePart(consumer, guiGraphics.pose(), x1, y1, x2, y2, zLevel, brightness);
        }

        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
    }

    private void drawLinePart(VertexConsumer buf, PoseStack renderStack, double lx, double ly, double hx, double hy, float zLevel, float brightness) {
        Matrix4f matrix = renderStack.last().pose();
        float a = 0.4F * alpha; // Asegúrate de que alpha esté definido en tu clase

        // Vértice 1
        buf.vertex(matrix, (float) lx, (float) ly, zLevel)
                .color(brightness * alpha, brightness * alpha, brightness * alpha, a)
                .normal(0, 0, 1) // Esencial en 1.20.1 para que el buffer no crashee
                .endVertex();

        // Vértice 2
        buf.vertex(matrix, (float) hx, (float) hy, zLevel)
                .color(brightness * alpha, brightness * alpha, brightness * alpha, a)
                .normal(0, 0, 1)
                .endVertex();
    }

    private float evaluateBrightness(int segment, int activeSegment) {
        if (segment == activeSegment) return 1.0F;
        float res = ((float) (10 - Math.abs(activeSegment - segment))) / 10F;
        return Math.max(0, res);
    }

    private void drawResearchItemBackground(double zoomedWH, double xAdd, double yAdd, float zLevel) {
        RenderSystem.enableBlend();
        RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX, buf -> {
            buf.vertex(xAdd,            yAdd + zoomedWH, zLevel).color(alpha, alpha, alpha, alpha).uv(0, 1).endVertex();
            buf.vertex(xAdd + zoomedWH, yAdd + zoomedWH, zLevel).color(alpha, alpha, alpha, alpha).uv(1, 1).endVertex();
            buf.vertex(xAdd + zoomedWH, yAdd,            zLevel).color(alpha, alpha, alpha, alpha).uv(1, 0).endVertex();
            buf.vertex(xAdd,            yAdd,            zLevel).color(alpha, alpha, alpha, alpha).uv(0, 0).endVertex();
        });
        RenderSystem.disableBlend();
    }
}
