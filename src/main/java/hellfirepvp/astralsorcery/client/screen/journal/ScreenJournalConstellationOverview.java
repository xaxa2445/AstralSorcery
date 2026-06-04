/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.screen.journal;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import hellfirepvp.astralsorcery.client.ClientScheduler;
import hellfirepvp.astralsorcery.client.lib.TexturesAS;
import hellfirepvp.astralsorcery.client.screen.base.NavigationArrowScreen;
import hellfirepvp.astralsorcery.client.util.RenderingConstellationUtils;
import hellfirepvp.astralsorcery.client.util.RenderingDrawUtils;
import hellfirepvp.astralsorcery.client.util.RenderingUtils;
import hellfirepvp.astralsorcery.common.constellation.ConstellationRegistry;
import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import hellfirepvp.astralsorcery.common.data.research.PlayerProgress;
import hellfirepvp.astralsorcery.common.data.research.ResearchHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import org.joml.Matrix4f;

import java.awt.*;
import java.util.List;
import java.util.*;
import java.util.stream.Collectors;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ScreenJournalConstellationOverview
 * Created by HellFirePvP
 * Date: 04.08.2019 / 09:36
 */
public class ScreenJournalConstellationOverview extends ScreenJournal implements NavigationArrowScreen {

    private static final int CONSTELLATIONS_PER_PAGE = 4;

    private static final int width = 80, height = 110;
    private static final Map<Integer, Point> offsetMap = new HashMap<>();

    private final List<IConstellation> constellations;
    private final int pageId;

    private final Map<Rectangle, IConstellation> rectCRenderMap = new HashMap<>();
    private Rectangle rectPrev, rectNext;

    private ScreenJournalConstellationOverview(int pageId, List<IConstellation> constellations) {
        super(Component.translatable("screen.astralsorcery.tome.constellations"), 20);
        this.constellations = constellations;
        this.pageId = pageId;
    }

    private ScreenJournalConstellationOverview(List<IConstellation> constellations) {
        this(0, constellations);
    }

    public static ScreenJournal getConstellationScreen() {
        PlayerProgress client = ResearchHelper.getClientProgress();
        return new ScreenJournalConstellationOverview(client.getSeenConstellations()
                .stream()
                .map(ConstellationRegistry::getConstellation)
                .filter(Objects::nonNull)
                .collect(Collectors.toList()));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        drawConstellationBackground(graphics);
        drawDefault(graphics, TexturesAS.TEX_GUI_BOOK_FRAME_FULL, mouseX, mouseY);

        graphics.pose().pushPose();
        graphics.pose().translate(0, 0, 250);

        drawNavArrows(graphics, partialTicks, mouseX, mouseY);
        drawConstellations(graphics, partialTicks, mouseX, mouseY);

        graphics.pose().popPose();
    }

    private void drawConstellationBackground(GuiGraphics guiGraphics) {
        // 1. Configurar el shader para TODOS los quads que vienen a continuación
        RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        // DIBUJAR TEX_BLACK
        RenderSystem.setShaderTexture(0, TexturesAS.TEX_BLACK.getTextureLocation());
        RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX, buf -> {
            Matrix4f offset = guiGraphics.pose().last().pose();
            // Nota: He mantenido tu lógica de vértices, solo asegurando que el color pase bien
            buf.vertex(offset, guiLeft + 15, guiTop + guiHeight - 10, this.getGuiZLevel()).color(1F, 1F, 1F, 1F).uv(0, 1).endVertex();
            buf.vertex(offset, guiLeft + guiWidth - 15, guiTop + guiHeight - 10, this.getGuiZLevel()).color(1F, 1F, 1F, 1F).uv(1, 1).endVertex();
            buf.vertex(offset, (float)(guiLeft + guiWidth - 15), (float)(guiTop + 10), this.getGuiZLevel()).color(1F, 1F, 1F, 1F).uv(1, 0).endVertex();
            buf.vertex(offset, guiLeft + 15, guiTop + 10, this.getGuiZLevel()).color(1F, 1F, 1F, 1F).uv(0, 0).endVertex();
        });

        // DIBUJAR TEX_GUI_BACKGROUND_CONSTELLATIONS
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        RenderSystem.setShaderTexture(0, TexturesAS.TEX_GUI_BACKGROUND_CONSTELLATIONS.getTextureLocation());
        RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX, buf -> {
            Matrix4f offset = guiGraphics.pose().last().pose();
            // Usamos tu color especial: azulado con transparencia
            buf.vertex(offset, guiLeft + 15, guiTop + guiHeight - 10, this.getGuiZLevel()).color(0.8F, 0.8F, 1F, 0.7F).uv(0.1F, 0.9F).endVertex();
            buf.vertex(offset, guiLeft + guiWidth - 15, guiTop + guiHeight - 10, this.getGuiZLevel()).color(0.8F, 0.8F, 1F, 0.7F).uv(0.9F, 0.9F).endVertex();
            buf.vertex(offset, guiLeft + guiWidth - 15, guiTop + 10, this.getGuiZLevel()).color(0.8F, 0.8F, 1F, 0.7F).uv(0.9F, 0.1F).endVertex();
            buf.vertex(offset, guiLeft + 15, guiTop + 10, this.getGuiZLevel()).color(0.8F, 0.8F, 1F, 0.7F).uv(0.1F, 0.1F).endVertex();
        });

        RenderSystem.disableBlend();
    }

    private void drawConstellations(GuiGraphics graphics, float partial, int mouseX, int mouseY) {
        this.rectCRenderMap.clear();
        List<IConstellation> cs = constellations.subList(pageId * CONSTELLATIONS_PER_PAGE, Math.min((pageId + 1) * CONSTELLATIONS_PER_PAGE, constellations.size()));
        for (int i = 0; i < cs.size(); i++) {
            IConstellation c = cs.get(i);
            Point p = offsetMap.get(i);
            Rectangle cstRct = drawConstellation(graphics, c, guiLeft + p.x, guiTop + p.y, this.getGuiZLevel(), partial, mouseX, mouseY);
            rectCRenderMap.put(cstRct, c);
        }
    }

    private Rectangle drawConstellation(GuiGraphics graphics, IConstellation display, double offsetX, double offsetY, float zLevel, float partial, int mouseX, int mouseY) {
        Rectangle rect = new Rectangle(Mth.floor(offsetX), Mth.floor(offsetY), width, height);

        graphics.pose().pushPose();
        graphics.pose().translate(offsetX + (width / 2F), offsetY + (width / 2F), zLevel);
        if (rect.contains(mouseX, mouseY)) {
            graphics.pose().scale(1.1F, 1.1F, 1F);
        }
        graphics.pose().translate(-(width / 2F), -(width / 2F), zLevel);

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        RandomSource rand = RandomSource.create(0x4196A15C91A5E199L);
        RenderingConstellationUtils.renderConstellationIntoGUI(
                display.getConstellationColor(), display, graphics,
                0, 0, 0,
                95, 95, 1.6F,
                () -> 0.5F + 0.5F * RenderingConstellationUtils.conCFlicker(ClientScheduler.getClientTick(), partial, 12 + rand.nextInt(10)),
                true, false);

        RenderSystem.disableBlend();

        Component cstName = display.getConstellationName();
        float fullLength = (width / 2F) - (font.width(cstName) / 2F);

        graphics.pose().translate(fullLength, 90, 10);
        RenderingDrawUtils.renderStringAt(font, graphics, cstName, 0xBBDDDDDD);

        graphics.pose().popPose();
        return rect;
    }

    private void drawNavArrows(GuiGraphics renderStack, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        this.rectNext = null;
        this.rectPrev = null;

        int cIndex = pageId * CONSTELLATIONS_PER_PAGE;
        if (cIndex > 0) {
            this.rectPrev = this.drawArrow(renderStack, guiLeft + 15, guiTop + 127, this.getGuiZLevel(), Type.LEFT, mouseX, mouseY, partialTicks);
        }
        int nextIndex = cIndex + CONSTELLATIONS_PER_PAGE;
        if (constellations.size() >= (nextIndex + 1)) {
            this.rectNext = this.drawArrow(renderStack, guiLeft + 367, guiTop + 127, this.getGuiZLevel(), Type.RIGHT, mouseX, mouseY, partialTicks);
        }

        RenderSystem.disableBlend();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int mouseButton) {
        if (super.mouseClicked(mouseX, mouseY, mouseButton)) {
            return true;
        }

        if (mouseButton != 0) {
            return false;
        }
        if (handleBookmarkClick(mouseX, mouseY)) {
            return true;
        }
        for (Rectangle r : rectCRenderMap.keySet()) {
            if (r.contains(mouseX, mouseY)) {
                IConstellation c = rectCRenderMap.get(r);
                Minecraft.getInstance().setScreen(new ScreenJournalConstellationDetail(this, c));
            }
        }
        if (rectPrev != null && rectPrev.contains(mouseX, mouseY)) {
            Minecraft.getInstance().setScreen(new ScreenJournalConstellationOverview(pageId - 1, constellations));
            return true;
        }
        if (rectNext != null && rectNext.contains(mouseX, mouseY)) {
            Minecraft.getInstance().setScreen(new ScreenJournalConstellationOverview(pageId + 1, constellations));
            return true;
        }
        return false;
    }

    static {
        offsetMap.put(0, new Point(45, 55));
        offsetMap.put(1, new Point(125, 105));
        offsetMap.put(2, new Point(200, 45));
        offsetMap.put(3, new Point(280, 110));
    }
}
