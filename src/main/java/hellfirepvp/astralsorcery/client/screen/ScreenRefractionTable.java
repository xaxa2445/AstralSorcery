/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import hellfirepvp.astralsorcery.client.ClientScheduler;
import hellfirepvp.astralsorcery.client.lib.SpritesAS;
import hellfirepvp.astralsorcery.client.lib.TexturesAS;
import hellfirepvp.astralsorcery.client.screen.base.TileEntityScreen;
import hellfirepvp.astralsorcery.client.util.*;
import hellfirepvp.astralsorcery.common.constellation.DrawnConstellation;
import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import hellfirepvp.astralsorcery.common.constellation.engraving.EngravedStarMap;
import hellfirepvp.astralsorcery.common.constellation.world.DayTimeHelper;
import hellfirepvp.astralsorcery.common.item.ItemInfusedGlass;
import hellfirepvp.astralsorcery.common.network.PacketChannel;
import hellfirepvp.astralsorcery.common.network.play.client.PktEngraveGlass;
import hellfirepvp.astralsorcery.common.tile.TileRefractionTable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.joml.Matrix4f;

import java.awt.*;
import java.util.List;
import java.util.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ScreenRefractionTable
 * Created by HellFirePvP
 * Date: 27.04.2020 / 21:07
 */
public class ScreenRefractionTable extends TileEntityScreen<TileRefractionTable> {

    private static final Rectangle PLACEMENT_GRID = new Rectangle(
            68 + DrawnConstellation.CONSTELLATION_DRAW_SIZE, 45 + DrawnConstellation.CONSTELLATION_DRAW_SIZE,
            120 - (DrawnConstellation.CONSTELLATION_DRAW_SIZE * 2), 120 - (DrawnConstellation.CONSTELLATION_DRAW_SIZE * 2));

    private final Map<Rectangle, IConstellation> mapRenderedConstellations = new HashMap<>();
    private final List<DrawnConstellation> currentlyDrawnConstellations = new ArrayList<>();
    private IConstellation dragging = null;

    public ScreenRefractionTable(TileRefractionTable tile) {
        super(tile, 188, 256);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float pTicks) {
        RenderSystem.enableDepthTest();
        super.render(guiGraphics, mouseX, mouseY, pTicks);
        this.mapRenderedConstellations.clear();

        if (this.getTile().hasParchment()) {
            this.drawWHRect(guiGraphics, TexturesAS.TEX_GUI_REFRACTION_TABLE_PARCHMENT);
        } else {
            this.drawWHRect(guiGraphics, TexturesAS.TEX_GUI_REFRACTION_TABLE_EMPTY);
        }

        if (DayTimeHelper.getCurrentDaytimeDistribution(this.getTile().getLevel()) <= 0.05 || !this.getTile().hasParchment()) {
            this.currentlyDrawnConstellations.clear();
            this.dragging = null;
        }

        List<Component> tooltip = new ArrayList<>();
        Font tooltipRenderer = Minecraft.getInstance().font;

        tooltipRenderer = this.renderTileItems(guiGraphics, mouseX, mouseY, tooltip, tooltipRenderer);
        this.renderDrawnConstellations(guiGraphics, mouseX, mouseY, tooltip);
        this.renderRunningHalo(guiGraphics);
        this.renderInputItem(guiGraphics);
        this.renderDrawnConstellations(guiGraphics, mouseX, mouseY, tooltip);
        this.renderDraggedConstellations(guiGraphics);
        this.renderDragging(guiGraphics, mouseX, mouseY);

        if (!tooltip.isEmpty()) {
            guiGraphics.pose().pushPose();
            guiGraphics.pose().translate(0,0,510);
            RenderingDrawUtils.renderBlueTooltipComponents(guiGraphics, mouseX, mouseY, 510, tooltip, tooltipRenderer, true);
            guiGraphics.pose().popPose();
        }
    }

    private void renderDragging(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        if (this.dragging == null) return;
        int whDrawn = DrawnConstellation.CONSTELLATION_DRAW_SIZE;
        Point offset = new Point(mouseX - whDrawn, mouseY - whDrawn);

        RenderSystem.enableBlend();
        Blending.DEFAULT.apply();
        RenderingConstellationUtils.renderConstellationIntoGUI(dragging, guiGraphics, offset.x, offset.y, 500, whDrawn * 2, whDrawn * 2, 1.4F, () -> DayTimeHelper.getCurrentDaytimeDistribution(this.getTile().getLevel()), true, false);
        RenderSystem.disableBlend();

        this.renderBox(guiGraphics, offset.x, offset.y, whDrawn * 2, whDrawn * 2, dragging.getTierRenderColor());
    }

    private void renderDraggedConstellations(GuiGraphics guiGraphics) {
        int whDrawn = DrawnConstellation.CONSTELLATION_DRAW_SIZE;
        for (DrawnConstellation dragged : this.currentlyDrawnConstellations) {
            Point offset = new Point(dragged.getPoint());
            offset.translate(guiLeft + PLACEMENT_GRID.x - whDrawn, guiTop + PLACEMENT_GRID.y - whDrawn);
            RenderingConstellationUtils.renderConstellationIntoGUI(dragged.getConstellation(), guiGraphics, offset.x, offset.y, 0, whDrawn * 2, whDrawn * 2, 1.4F, () -> DayTimeHelper.getCurrentDaytimeDistribution(this.getTile().getLevel()), true, false);
        }
    }

    private void renderInputItem(GuiGraphics guiGraphics) {
        if (this.getTile().getInputStack().isEmpty() || this.getTile().hasParchment()) return;
        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(0,0,100);
        ItemStack input = this.getTile().getInputStack();
        RenderSystem.disableDepthTest();
        guiGraphics.pose().translate(guiLeft + 63 + 16.25, guiTop + 42 + 16.25, 100);
        guiGraphics.pose().scale(6F, 6F, 1F);
        RenderingUtils.renderItemStackGUI(guiGraphics, input, null);
        guiGraphics.pose().popPose();
    }

    private void renderRunningHalo(GuiGraphics guiGraphics) {
        float progress = this.getTile().getRunProgress();
        if (progress <= 0) {
            return;
        }

        // 1. Configurar el pipeline para interfaces translúcidas y animadas
        RenderSystem.enableBlend();
        Blending.DEFAULT.apply(); // Usando tu clase unificada
        RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        // CORREGIDO: Enlazado moderno de la textura del halo
        RenderSystem.setShaderTexture(0, SpritesAS.SPR_HALO_INFUSION.getTextureLocation());

        long timer = ClientScheduler.getClientTick();
        float uOffset = SpritesAS.SPR_HALO_INFUSION.getUOffset(timer);
        float vOffset = SpritesAS.SPR_HALO_INFUSION.getVOffset(timer);
        float uWidth  = SpritesAS.SPR_HALO_INFUSION.getUWidth();
        float vWidth  = SpritesAS.SPR_HALO_INFUSION.getVWidth();

        float scale = 160F;

        // 2. Transformaciones de la matriz de la interfaz
        guiGraphics.pose().pushPose();
        // Centrar la matriz en el medio de la interfaz del altar
        guiGraphics.pose().translate(this.getGuiWidth() / 2F, this.getGuiHeight() / 2F, 0);
        // Aplicar la escala original del mod
        guiGraphics.pose().scale(-scale / 2F, -scale / 2F, 1.0F);

        // 3. Dibujar el cuadrante geométrico pasándole las dimensiones correctas
        RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX, buf -> {
            // CORREGIDO: Restaurado el tamaño original 'scale' en lugar de 1, 1 para que abarque la pantalla
            RenderingGuiUtils.rect(buf, guiGraphics, this)
                    .dim(scale, scale)
                    .color(1.0F, 1.0F, 1.0F, progress) // El progreso maneja la opacidad del desvanecimiento
                    .tex(uOffset, vOffset, uWidth, vWidth)
                    .draw();
        });

        guiGraphics.pose().popPose();

        // 4. Limpieza absoluta de estados (Olvídate del AlphaTest obsoleto)
        RenderSystem.disableBlend();
    }

    private void renderDrawnConstellations(GuiGraphics guiGraphics, int mouseX, int mouseY, List<Component> tooltip) {
        ItemStack glass = this.getTile().getGlassStack();
        if (glass.isEmpty()) return;
        EngravedStarMap map = ItemInfusedGlass.getEngraving(glass);
        if (map == null) return;
        for (DrawnConstellation cst : map.getDrawnConstellations()) {
            int whDrawn = DrawnConstellation.CONSTELLATION_DRAW_SIZE;
            Point offset = new Point(cst.getPoint());
            offset.translate(guiLeft + PLACEMENT_GRID.x - whDrawn, guiTop + PLACEMENT_GRID.y - whDrawn);
            RenderingConstellationUtils.renderConstellationIntoGUI(cst.getConstellation(), guiGraphics, offset.x, offset.y, 0, whDrawn * 2, whDrawn * 2, 1.6F, () -> DayTimeHelper.getCurrentDaytimeDistribution(this.getTile().getLevel()) * 0.8F, true, false);
        }
    }

    private Font renderTileItems(GuiGraphics guiGraphics, int mouseX, int mouseY, List<Component> tooltip, Font tooltipFont) {
        guiGraphics.pose().pushPose();
        // Movemos a la capa 100
        guiGraphics.pose().translate(0, 0, 100);

        // Lista de ítems a renderizar: posición (relative to guiLeft/Top) y el stack
        ItemStack[] stacks = { this.getTile().getInputStack(), this.getTile().getGlassStack() };
        int[] xOffsets = { 111, 129 };
        int yOffset = 8;

        for (int i = 0; i < stacks.length; i++) {
            ItemStack stack = stacks[i];
            if (stack.isEmpty()) continue;

            int posX = this.getGuiLeft() + xOffsets[i];
            int posY = this.getGuiTop() + yOffset;

            // Renderizado del ítem
            guiGraphics.renderItem(stack, posX, posY);

            // Lógica de Tooltip
            if (mouseX >= posX && mouseX < posX + 16 && mouseY >= posY && mouseY < posY + 16) {
                // En versiones nuevas, el Font del ítem se obtiene mediante el contexto del stack
                Font custom = Minecraft.getInstance().font;
                if (custom != null) {
                    tooltipFont = custom;
                }

                // Obtención de líneas de tooltip modernas
                tooltip.addAll(stack.getTooltipLines(
                        Minecraft.getInstance().player,
                        Minecraft.getInstance().options.advancedItemTooltips ? TooltipFlag.ADVANCED : TooltipFlag.NORMAL
                ));
            }
        }

        guiGraphics.pose().popPose();
        return tooltipFont;
    }

    private void renderBox(GuiGraphics renderStack, float offsetX, float offsetY, float width, float height, Color c) {
        RandomSource rand = RandomSource.create(0x12);
        float r = c.getRed() / 255F;
        float g = c.getGreen() / 255F;
        float b = c.getBlue() / 255F;

        // CORREGIDO: Calculamos el alfa uniforme por fotograma en lugar de usar un Supplier aleatorio por vértice.
        // Esto restaura el pulso brillante y suave original de Astral Sorcery.
        float calculatedAlpha = 0.1F + 0.4F * ((Mth.sin(rand.nextInt(200) + ClientScheduler.getClientTick() / 20F) + 1F) / 2F);

        RenderSystem.enableBlend();
        Blending.DEFAULT.apply(); // Usando tu clase unificada
        RenderSystem.disableDepthTest();

        // Obligatorio configurar el Shader antes del lote de dibujo de líneas
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        // Mandamos a dibujar las líneas usando el formato de depuración nativo
        RenderingUtils.draw(VertexFormat.Mode.DEBUG_LINES, DefaultVertexFormat.POSITION_COLOR, buf -> {
            Matrix4f offset = renderStack.pose().last().pose();

            // Línea Superior
            buf.vertex(offset, offsetX, offsetY, 0).color(r, g, b, calculatedAlpha).endVertex();
            buf.vertex(offset, offsetX + width, offsetY, 0).color(r, g, b, calculatedAlpha).endVertex();

            // Línea Derecha
            buf.vertex(offset, offsetX + width, offsetY, 0).color(r, g, b, calculatedAlpha).endVertex();
            buf.vertex(offset, offsetX + width, offsetY + height, 0).color(r, g, b, calculatedAlpha).endVertex();

            // Línea Inferior
            buf.vertex(offset, offsetX + width, offsetY + height, 0).color(r, g, b, calculatedAlpha).endVertex();
            buf.vertex(offset, offsetX, offsetY + height, 0).color(r, g, b, calculatedAlpha).endVertex();

            // Línea Izquierda
            buf.vertex(offset, offsetX, offsetY + height, 0).color(r, g, b, calculatedAlpha).endVertex();
            buf.vertex(offset, offsetX, offsetY, 0).color(r, g, b, calculatedAlpha).endVertex();
        });

        // Limpieza absoluta del pipeline
        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
    }

    @Override
    public void tick() {
        super.tick();

        if (this.currentlyDrawnConstellations.size() >= 3) {
            List<DrawnConstellation> copyList = new ArrayList<>(this.currentlyDrawnConstellations);

            PktEngraveGlass engraveGlass = new PktEngraveGlass(
                    this.getTile().getLevel().dimension(),
                    this.getTile().getBlockPos(), copyList);
            PacketChannel.CHANNEL.sendToServer(engraveGlass);
            this.currentlyDrawnConstellations.clear();
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (super.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }

        if (button == 0 &&
                dragging == null &&
                this.getTile().hasParchment() &&
                this.getTile().hasUnengravedGlass() &&
                this.currentlyDrawnConstellations.size() < 3) {
            tryPick(mouseX, mouseY);
        }

        return false;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int click) {
        if (super.mouseReleased(mouseX, mouseY, click)) {
            return true;
        }

        if (click == 0 &&
                dragging != null &&
                this.getTile().hasParchment() &&
                this.getTile().hasUnengravedGlass() &&
                this.currentlyDrawnConstellations.size() < 3) {
            tryDrop(mouseX, mouseY);
        }
        return false;
    }

    private void tryDrop(double mouseX, double mouseY) {
        if (this.dragging != null) {
            if (PLACEMENT_GRID.contains(mouseX - guiLeft, mouseY - guiTop)) {
                Point gridPoint = new Point((int) Math.round(mouseX), (int) Math.round(mouseY));
                gridPoint.translate(-this.guiLeft, -this.guiTop);
                gridPoint.translate(-PLACEMENT_GRID.x, -PLACEMENT_GRID.y);

                this.currentlyDrawnConstellations.add(new DrawnConstellation(gridPoint, dragging));
            }
            this.dragging = null;
        }
    }

    private void tryPick(double mouseX, double mouseY) {
        for (Rectangle r : mapRenderedConstellations.keySet()) {
            if (r.contains(mouseX, mouseY)) {
                dragging = mapRenderedConstellations.get(r);
            }
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
