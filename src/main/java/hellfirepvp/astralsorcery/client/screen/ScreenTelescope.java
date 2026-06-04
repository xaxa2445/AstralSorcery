/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import hellfirepvp.astralsorcery.client.ClientScheduler;
import hellfirepvp.astralsorcery.client.lib.TexturesAS;
import hellfirepvp.astralsorcery.client.screen.base.NavigationArrowScreen;
import hellfirepvp.astralsorcery.client.screen.base.SkyScreen;
import hellfirepvp.astralsorcery.client.screen.base.TileConstellationDiscoveryScreen;
import hellfirepvp.astralsorcery.client.screen.telescope.TelescopeRotationDrawArea;
import hellfirepvp.astralsorcery.client.util.*;
import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import hellfirepvp.astralsorcery.common.constellation.IWeakConstellation;
import hellfirepvp.astralsorcery.common.constellation.star.StarLocation;
import hellfirepvp.astralsorcery.common.constellation.world.WorldContext;
import hellfirepvp.astralsorcery.common.data.research.PlayerProgress;
import hellfirepvp.astralsorcery.common.data.research.ResearchHelper;
import hellfirepvp.astralsorcery.common.network.PacketChannel;
import hellfirepvp.astralsorcery.common.network.play.client.PktRotateTelescope;
import hellfirepvp.astralsorcery.common.tile.TileTelescope;
import hellfirepvp.astralsorcery.common.util.MiscUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Tuple;
import org.lwjgl.opengl.GL11;

import javax.annotation.Nonnull;
import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.util.List;
import java.util.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ScreenTelescope
 * Created by HellFirePvP
 * Date: 15.01.2020 / 17:16
 */
public class ScreenTelescope extends TileConstellationDiscoveryScreen<TileTelescope, TelescopeRotationDrawArea> implements SkyScreen, NavigationArrowScreen {

    private TileTelescope.TelescopeRotation rotation;

    private Rectangle rectArrowCW = null, rectArrowCCW = null;

    public ScreenTelescope(TileTelescope telescope) {
        super(telescope, 280, 280, Component.translatable("screen.astralsorcery.telescope"));
        this.rotation = telescope.getRotation();
    }

    @Nonnull
    @Override
    protected List<TelescopeRotationDrawArea> createDrawAreas() {
        List<TelescopeRotationDrawArea> areas = new LinkedList<>();
        for (TileTelescope.TelescopeRotation r : TileTelescope.TelescopeRotation.values()) {
            areas.add(new TelescopeRotationDrawArea(this, r, this.getGuiBox()));
        }
        return areas;
    }

    @Override
    protected void fillConstellations(WorldContext ctx, List<TelescopeRotationDrawArea> drawAreas) {
        RandomSource gen = ctx.getDayRandom();
        PlayerProgress prog = ResearchHelper.getClientProgress();
        List<IConstellation> cst = new ArrayList<>();
        for (IConstellation active : ctx.getActiveCelestialsHandler().getCurrentRenderPositions().keySet()) {
            if (active instanceof IConstellation && active.canDiscover(Minecraft.getInstance().player, prog)) {
                cst.add(active);
            }
        }
        Collections.shuffle(cst, new java.util.Random());
        int areaIndex = 0;
        for (IConstellation constellation : cst) {
            TelescopeRotationDrawArea targetArea = drawAreas.get(areaIndex % drawAreas.size());
            Point foundPoint = findEmptySpace(ctx.getDayRandom(), targetArea);

            // Si no encuentra espacio en esa área, intenta la siguiente hasta encontrar una
            if (foundPoint == null) {
                targetArea = drawAreas.get((areaIndex + 1) % drawAreas.size());
                foundPoint = findEmptySpace(ctx.getDayRandom(), targetArea);
            }

            if (foundPoint != null) {
                targetArea.addConstellationToArea(constellation, foundPoint, DEFAULT_CONSTELLATION_SIZE);
            }
            areaIndex++;
        }
    }

    private Point findEmptySpace(RandomSource rand, TelescopeRotationDrawArea area) {
        int size = DEFAULT_CONSTELLATION_SIZE;
        int wdh = guiWidth  - 6 - size;
        int hgt = guiHeight - 6 - size;
        int rX = 6 + rand.nextInt(wdh);
        int rY = 6 + rand.nextInt(hgt);
        Rectangle constellationRect = new Rectangle(rX, rY, size, size);
        for (ConstellationDisplayInformation info : area.getDisplayMap().values()) {
            Point offset = info.getRenderPosition();
            Rectangle otherRect = new Rectangle(offset.x, offset.y, size, size);
            if (otherRect.intersects(constellationRect)) {
                return null;
            }
        }
        return new Point(rX, rY);
    }

    @Override
    public void render(GuiGraphics renderStack, int mouseX, int mouseY, float pTicks) {

        RenderSystem.enableDepthTest();
        super.render(renderStack, mouseX, mouseY, pTicks);
        this.drawWHRect(renderStack, TexturesAS.TEX_GUI_TELESCOPE);
        this.drawConstellationCell(renderStack, pTicks);
        this.drawNavArrows(renderStack, mouseX, mouseY, pTicks);
    }

    private void drawNavArrows(GuiGraphics renderStack, int mouseX, int mouseY, float pTicks) {
        RenderSystem.enableBlend();
        Blending.DEFAULT.apply();

        this.rectArrowCCW = this.drawArrow(renderStack, guiLeft - 40, guiTop + (guiHeight / 2), this.getGuiZLevel(), Type.LEFT, mouseX, mouseY, pTicks);
        this.rectArrowCW = this.drawArrow(renderStack, guiLeft + guiWidth + 10, guiTop + (guiHeight / 2), this.getGuiZLevel(), Type.RIGHT, mouseX, mouseY, pTicks);

        RenderSystem.disableBlend();
    }

    private void drawConstellationCell(GuiGraphics renderStack, float pTicks) {
        boolean canSeeSky = this.canObserverSeeSky(this.getTile().getBlockPos(), 1);


        RenderSystem.enableBlend();
        Blending.DEFAULT.apply();

        // Fondo (Original: setBlitOffset(-10))
        renderStack.pose().pushPose();
        renderStack.pose().translate(0, 0, -10);
        this.drawSkyBackground(renderStack, pTicks, canSeeSky);
        renderStack.pose().popPose();

        WorldContext ctx = this.getContext();
        if (ctx != null && canSeeSky) {
            RandomSource gen = ctx.getDayRandom();
            PlayerProgress prog = ResearchHelper.getClientProgress();

            for (int i = 0; i < this.rotation.ordinal(); i++) {
                gen.nextFloat();
            }

            // ==========================================
            // 1. CAPA DE ESTRELLAS (Original: setBlitOffset(-9))
            // ==========================================
            renderStack.pose().pushPose();
            renderStack.pose().translate(0, 0, -9);
            float starSize = 5F;

            // Enlazado de textura y shader obligatorio para 1.20.1
            RenderSystem.setShaderTexture(0, TexturesAS.TEX_STAR_1.getTextureLocation());
            RenderSystem.setShader(GameRenderer::getPositionColorTexShader);

            RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX, buf -> {
                for (int i = 0; i < 72 + gen.nextInt(108); i++) {
                    float innerOffsetX = starSize + gen.nextFloat() * (guiWidth  - starSize * 2) + this.getGuiLeft();
                    float innerOffsetY = starSize + gen.nextFloat() * (guiHeight - starSize * 2) + this.getGuiTop();
                    float brightness = 0.4F + (RenderingConstellationUtils.stdFlicker(ClientScheduler.getClientTick(), pTicks, 10 + gen.nextInt(20))) * 0.5F;
                    brightness = this.multiplyStarBrightness(pTicks, brightness);

                    RenderingGuiUtils.rect(buf, renderStack, this)
                            .at(innerOffsetX, innerOffsetY)
                            .dim(starSize, starSize)
                            .color(brightness, brightness, brightness, brightness)
                            .draw();
                }
            });
            renderStack.pose().popPose();
            // ==========================================
            // 2. CAPA DE CONSTELACIONES (Original: setBlitOffset(-7))
            // ==========================================
            renderStack.pose().pushPose();
            renderStack.pose().translate(0, 0, -7);
            for (TelescopeRotationDrawArea area : this.getVisibleDrawAreas()) {
                for (IConstellation cst : area.getDisplayMap().keySet()) {
                    ConstellationDisplayInformation info = area.getDisplayMap().get(cst);
                    info.getFrameDrawInformation().clear();

                    Point pos = info.getRenderPosition();
                    int size = (int) info.getRenderSize();

                    float rainBr = 1F - Minecraft.getInstance().level.getRainLevel(pTicks);

                    // CORREGIDO: Rectangle.Float migrado a Rectangle2D.Float por compatibilidad nativa en 1.20.1
                    Map<StarLocation, Rectangle2D.Float> cstRenderInfo = RenderingConstellationUtils.renderConstellationIntoGUI(
                            cst, renderStack,
                            pos.x + guiLeft,
                            pos.y + guiTop,
                            this.getGuiZLevel(),
                            size, size,
                            2.5F,
                            () -> RenderingConstellationUtils.conCFlicker(ClientScheduler.getClientTick(), pTicks, 5 + gen.nextInt(15)) * rainBr,
                            prog.hasConstellationDiscovered(cst),
                            true);

                    info.getFrameDrawInformation().putAll(cstRenderInfo);
                }
            }
            renderStack.pose().popPose();

            // ==========================================
            // 3. CAPA DE LÍNEAS (Original: setBlitOffset(-5))
            // ==========================================
            renderStack.pose().pushPose();
            renderStack.pose().translate(0, 0, -5);
            this.renderDrawnLines(renderStack, gen, pTicks);
            renderStack.pose().popPose();
        }

        // Limpieza final de estados (El AlphaTest antiguo ha sido removido)
        Blending.DEFAULT.apply();
        RenderSystem.disableBlend();
    }
    private void drawSkyBackground(GuiGraphics renderStack, float pTicks, boolean canSeeSky) {
        Tuple<Color, Color> rgbFromTo = SkyScreen.getSkyGradient(canSeeSky, 1F, pTicks);
        RenderingDrawUtils.drawGradientRect(renderStack.pose(), this.getGuiZLevel(),
                this.guiLeft + 5, this.guiTop + 5,
                this.guiLeft + this.guiWidth - 5, this.guiTop + this.guiHeight - 5,
                rgbFromTo.getA().getRGB(), rgbFromTo.getB().getRGB());
    }
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (super.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }

        Point p = new Point((int) mouseX, (int) mouseY);
        if (rectArrowCW != null && rectArrowCW.contains(p)) {
            PktRotateTelescope pkt = new PktRotateTelescope(true, this.getTile().getLevel().dimension(), this.getTile().getBlockPos());
            PacketChannel.CHANNEL.sendToServer(pkt);
            return true;
        }
        if (rectArrowCCW != null && rectArrowCCW.contains(p)) {
            PktRotateTelescope pkt = new PktRotateTelescope(false, this.getTile().getLevel().dimension(), this.getTile().getBlockPos());
            PacketChannel.CHANNEL.sendToServer(pkt);
            return true;
        }
        return false;
    }

    public void handleRotationChange(boolean isClockwise) {
        this.rotation = isClockwise ? rotation.nextClockWise() : rotation.nextCounterClockWise();
        this.clearDrawing();
    }

    public TileTelescope.TelescopeRotation getRotation() {
        return rotation;
    }

    @Override
    protected boolean shouldRightClickCloseScreen(double mouseX, double mouseY) {
        return true;
    }

    @Override
    protected boolean isMouseRotatingGui() {
        return false;
    }
}
