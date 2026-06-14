/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.screen;

import com.google.common.collect.Lists;
import hellfirepvp.astralsorcery.client.ClientScheduler;
import hellfirepvp.astralsorcery.client.lib.TexturesAS;
import hellfirepvp.astralsorcery.client.screen.base.ConstellationDiscoveryScreen;
import hellfirepvp.astralsorcery.client.screen.base.SkyScreen;
import hellfirepvp.astralsorcery.client.screen.base.TileConstellationDiscoveryScreen;
import hellfirepvp.astralsorcery.client.screen.telescope.FullScreenDrawArea;
import hellfirepvp.astralsorcery.client.screen.telescope.PlayerAngledConstellationInformation;
import hellfirepvp.astralsorcery.client.util.*;
import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import hellfirepvp.astralsorcery.common.constellation.SkyHandler;
import hellfirepvp.astralsorcery.common.constellation.star.StarLocation;
import hellfirepvp.astralsorcery.common.constellation.world.WorldContext;
import hellfirepvp.astralsorcery.common.container.ContainerObservatory;
import hellfirepvp.astralsorcery.common.data.research.ResearchHelper;
import hellfirepvp.astralsorcery.common.event.EventFlags;
import hellfirepvp.astralsorcery.common.tile.TileObservatory;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.CameraType;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec2;
import net.minecraftforge.fml.LogicalSide;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

import javax.annotation.Nonnull;
import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ScreenObservatory
 * Created by HellFirePvP
 * Date: 15.02.2020 / 18:27
 */
public class ScreenObservatory extends TileConstellationDiscoveryScreen<TileObservatory, ConstellationDiscoveryScreen.DrawArea> implements MenuAccess<ContainerObservatory> {
    private static final int FRAME_TEXTURE_SIZE = 16;
    private static final int randomStars = 220;
    private final List<Vec2> usedStars = new ArrayList<>(randomStars);
    private final ContainerObservatory container;

    public ScreenObservatory(ContainerObservatory container, Inventory playerInventory, Component title) {
        super(container.getTileEntity(),
                Minecraft.getInstance().getWindow().getGuiScaledHeight() - FRAME_TEXTURE_SIZE * 2,
                Minecraft.getInstance().getWindow().getGuiScaledWidth() - FRAME_TEXTURE_SIZE * 2,
                title);
        this.container = container;
        Player player = Minecraft.getInstance().player;
        if (player != null) {
            TileObservatory observatory = this.getTile();
            player.setXRot(observatory.observatoryPitch);
            player.setYRot(observatory.observatoryYaw);
        }
    }

    @Override
    public ContainerObservatory getMenu() { return container; }

    @Nonnull
    @Override
    protected List<DrawArea> createDrawAreas() { return Lists.newArrayList(new FullScreenDrawArea()); }

    @Override
    protected void fillConstellations(WorldContext ctx, List<DrawArea> drawAreas) {
        DrawArea area = drawAreas.get(0);
        RandomSource gen = ctx.getDayRandom();
        for (int i = 0; i < randomStars; i++) {
            usedStars.add(new Vec2(FRAME_TEXTURE_SIZE + gen.nextFloat() * this.getGuiWidth(), FRAME_TEXTURE_SIZE + gen.nextFloat() * this.getGuiHeight()));
        }
    }

    @Override
    public void onClose() {
        super.onClose();
        EventFlags.GUI_CLOSING.executeWithFlag(() -> Minecraft.getInstance().player.closeContainer());
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float pTicks) {
        RenderSystem.enableDepthTest();
        super.render(guiGraphics, mouseX, mouseY, pTicks);
        Minecraft.getInstance().options.setCameraType(CameraType.FIRST_PERSON);

        double guiFactor = Minecraft.getInstance().getWindow().getGuiScale();
        GL11.glEnable(GL11.GL_SCISSOR_TEST);
        GL11.glScissor(Mth.floor((FRAME_TEXTURE_SIZE - 2) * guiFactor), Mth.floor((FRAME_TEXTURE_SIZE - 2) * guiFactor),
                Mth.floor((this.getGuiWidth() + 2) * guiFactor), Mth.floor((this.getGuiHeight() + 2) * guiFactor));

        this.drawObservatoryScreen(guiGraphics, pTicks);
        GL11.glDisable(GL11.GL_SCISSOR_TEST);
        this.drawFrame(guiGraphics);
    }

    private void drawObservatoryScreen(GuiGraphics guiGraphics, float pTicks) {
        boolean canSeeSky = this.canObserverSeeSky(this.getTile().getBlockPos(), 2);
        double guiFactor = Minecraft.getInstance().getWindow().getGuiScale();
        float pitch = Minecraft.getInstance().player.getViewXRot(pTicks);

        // Cálculo de opacidad idéntico al original
        float angleOpacity = 0F;
        if (pitch < -30F) {
            angleOpacity = 1F;
        } else if (pitch <= -9F) {
            angleOpacity = 0.2F + 0.8F * ((Math.abs(pitch) - 10F) / 20F);
            angleOpacity = Mth.sqrt(angleOpacity);
        }
        float brMultiplier = angleOpacity;

        RenderSystem.enableBlend();
        Blending.DEFAULT.apply(); // Usando tu clase unificada

        // Capa del Fondo (Z = -10)
        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(0, 0, -10);
        this.drawSkyBackground(guiGraphics, pTicks, canSeeSky, angleOpacity);
        guiGraphics.pose().popPose();

        if (!this.isInitialized()) {
            Blending.DEFAULT.apply();
            RenderSystem.disableBlend();
            return;
        }

        // Normalización de ángulos idéntica al original
        float playerYaw = Minecraft.getInstance().player.getYRot() % 360F;
        if (playerYaw < 0) playerYaw += 360F;
        if (playerYaw >= 180F) playerYaw -= 360F;

        float playerPitch = Minecraft.getInstance().player.getXRot();
        float rainBr = 1F - Minecraft.getInstance().level.getRainLevel(pTicks);

        WorldContext ctx = SkyHandler.getContext(Minecraft.getInstance().level, LogicalSide.CLIENT);
        if (ctx != null && canSeeSky) {
            RandomSource gen = ctx.getDayRandom();

            // ==========================================
            // 1. CAPA DE ESTRELLAS (Z = -9)
            // ==========================================
            guiGraphics.pose().pushPose();
            guiGraphics.pose().translate(0, 0, -9);

            // CORREGIDO: Enlazado de textura y shader moderno obligatorio
            RenderSystem.setShaderTexture(0, TexturesAS.TEX_STAR_1.getTextureLocation());
            RenderSystem.setShader(GameRenderer::getPositionColorTexShader);

            RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX, buf -> {
                for (Vec2 star : usedStars) {
                    float size = 3 + gen.nextFloat() * 3F; // Tamaño original restaurado
                    float brightness = 0.4F + (RenderingConstellationUtils.stdFlicker(ClientScheduler.getClientTick(), pTicks, 10 + gen.nextInt(20))) * 0.5F;
                    brightness = this.multiplyStarBrightness(pTicks, brightness);
                    brightness *= brMultiplier;

                    RenderingGuiUtils.rect(buf, guiGraphics, this)
                            .at(FRAME_TEXTURE_SIZE + star.x, FRAME_TEXTURE_SIZE + star.y)
                            .dim(size, size)
                            .color(brightness, brightness, brightness, brightness)
                            .draw();
                }
            });
            guiGraphics.pose().popPose();

            // ==========================================
            // 2. CAPA DE CONSTELACIONES (Z = -7)
            // ==========================================
            guiGraphics.pose().pushPose();
            guiGraphics.pose().translate(0, 0, -7);
            for (DrawArea area : this.getVisibleDrawAreas()) {
                for (IConstellation cst : area.getDisplayMap().keySet()) {
                    ConstellationDisplayInformation info = area.getDisplayMap().get(cst);
                    info.getFrameDrawInformation().clear();
                    if (!(info instanceof PlayerAngledConstellationInformation)) {
                        continue;
                    }
                    PlayerAngledConstellationInformation cstInfo = (PlayerAngledConstellationInformation) info;
                    float size = cstInfo.getRenderSize();
                    float diffYaw = playerYaw - cstInfo.getYaw();
                    float diffPitch = playerPitch - cstInfo.getPitch();

                    if ((Math.abs(diffYaw) <= size || Math.abs(diffYaw += 360F) <= size) &&
                            Math.abs(diffPitch) <= size) {
                        int wPart = Mth.floor(this.getGuiWidth() * 0.1F);
                        int hPart = Mth.floor(this.getGuiHeight() * 0.1F);
                        float xFactor = diffYaw   / 8F;
                        float yFactor = diffPitch / 8F;

                        // CORREGIDO: Mapeo de coordenadas y paso de matriz JOML de forma segura
                        Map<StarLocation, Rectangle2D.Float> cstRenderInfo = RenderingConstellationUtils.renderConstellationIntoGUI(
                                cst, guiGraphics,
                                this.getGuiLeft() + wPart + Mth.floor((xFactor / guiFactor) * this.getGuiWidth()),
                                this.getGuiTop() + hPart + Mth.floor((yFactor / guiFactor) * this.getGuiHeight()),
                                this.getGuiZLevel(),
                                Mth.floor(this.getGuiHeight() * 0.6F),
                                Mth.floor(this.getGuiHeight() * 0.6F),
                                2F,
                                () -> (0.2F + 0.7F * RenderingConstellationUtils.conCFlicker(ClientScheduler.getClientTick(), pTicks, 5 + gen.nextInt(15)) * rainBr) * brMultiplier,
                                ResearchHelper.getClientProgress().hasConstellationDiscovered(cst),
                                true
                        );

                        cstInfo.getFrameDrawInformation().putAll(cstRenderInfo);
                    }
                }
            }
            guiGraphics.pose().popPose();

            // ==========================================
            // 3. CAPA DE LÍNEAS DIBUJADAS (Z = -5)
            // ==========================================
            guiGraphics.pose().pushPose();
            guiGraphics.pose().translate(0, 0, -5);
            this.renderDrawnLines(guiGraphics, gen, pTicks); // Adaptado a GuiGraphics
            guiGraphics.pose().popPose();
        }

        // Limpieza final absoluta del pipeline de renderizado
        Blending.DEFAULT.apply();
        RenderSystem.disableBlend();
    }

    private void drawFrame(GuiGraphics guiGraphics) {
        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(0,0,10);
        RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, TexturesAS.TEX_GUI_OBSERVATORY.getTextureLocation());
        Matrix4f mat = guiGraphics.pose().last().pose();

        RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX, buf -> {
            RenderingGuiUtils.rect(buf, mat, 0, 0, 0, FRAME_TEXTURE_SIZE, FRAME_TEXTURE_SIZE).tex(0, 0, 0.4F, 0.4F).draw();
            RenderingGuiUtils.rect(buf, mat, getGuiWidth() + FRAME_TEXTURE_SIZE, 0, 0, FRAME_TEXTURE_SIZE, FRAME_TEXTURE_SIZE).tex(0.4F, 0, 0.4F, 0.4F).draw();
            RenderingGuiUtils.rect(buf, mat, getGuiWidth() + FRAME_TEXTURE_SIZE, getGuiHeight() + FRAME_TEXTURE_SIZE, 0, FRAME_TEXTURE_SIZE, FRAME_TEXTURE_SIZE).tex(0.4F, 0.4F, 0.4F, 0.4F).draw();
            RenderingGuiUtils.rect(buf, mat, 0, getGuiHeight() + FRAME_TEXTURE_SIZE, 0, FRAME_TEXTURE_SIZE, FRAME_TEXTURE_SIZE).tex(0, 0.4F, 0.4F, 0.4F).draw();

            RenderingGuiUtils.rect(buf, mat, FRAME_TEXTURE_SIZE, 0, 0, getGuiWidth(), FRAME_TEXTURE_SIZE).tex(0.8F, 0, 0.05F, 0.4F).draw();
            RenderingGuiUtils.rect(buf, mat, getGuiWidth() + FRAME_TEXTURE_SIZE, FRAME_TEXTURE_SIZE, 0, FRAME_TEXTURE_SIZE, getGuiHeight()).tex(0, 0.85F, 0.4F, 0.05F).draw();
            RenderingGuiUtils.rect(buf, mat, FRAME_TEXTURE_SIZE, getGuiHeight() + FRAME_TEXTURE_SIZE, 0, getGuiWidth(), FRAME_TEXTURE_SIZE).tex(0.85F, 0, 0.05F, 0.4F).draw();
            RenderingGuiUtils.rect(buf, mat, 0, FRAME_TEXTURE_SIZE, 0, FRAME_TEXTURE_SIZE, getGuiHeight()).tex(0, 0.8F, 0.4F, 0.05F).draw();
        });
        guiGraphics.pose().popPose();
    }

    private void drawSkyBackground(GuiGraphics guiGraphics, float pTicks, boolean canSeeSky, float angleOpacity) {
        var rgbFromTo = SkyScreen.getSkyGradient(canSeeSky, angleOpacity, pTicks);

        // Llamada corregida siguiendo el orden de la imagen:
        RenderingDrawUtils.drawGradientRect(
                guiGraphics.pose(),               // PoseStack renderStack
                0.0F,                            // float zLevel (Fondo)
                (float) getGuiLeft(),            // float left
                (float) getGuiTop(),             // float top
                (float) (getGuiLeft() + getGuiWidth()),  // float right
                (float) (getGuiTop() + getGuiHeight()),   // float bottom
                rgbFromTo.getA().getRGB(),       // int startColor
                rgbFromTo.getB().getRGB()        // int endColor
        );
    }

    @Override
    public void mouseMoved(double xPos, double yPos) {
        if (!Minecraft.getInstance().mouseHandler.isMouseGrabbed()) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        double xDiff = mc.mouseHandler.getXVelocity(); // Usamos los deltas acumulados en lugar de calcular manual
        double yDiff = mc.mouseHandler.getYVelocity();

        for (Vec2 sl : usedStars) {
            float newX = (float) (sl.x - xDiff);
            float newY = (float) (sl.y + yDiff);
            // Lógica de wrap-around para las estrellas aleatorias
            if (newX < 6) newX += (getGuiWidth() - 12);
            else if (newX > (getGuiWidth() - 6)) newX -= (getGuiWidth() - 12);
            if (newY < 6) newY += (getGuiHeight() - 12);
            else if (newY > (getGuiHeight() - 6)) newY -= (getGuiHeight() - 12);
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    protected boolean shouldRightClickCloseScreen(double mouseX, double mouseY) {
        return true;
    }
}
