/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.screen.base;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.systems.RenderSystem;
import hellfirepvp.astralsorcery.client.resource.AbstractRenderableTexture;
import hellfirepvp.astralsorcery.client.util.Blending;
import hellfirepvp.astralsorcery.client.util.RenderingGuiUtils;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.vertex.BufferBuilder;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component; // ITextComponent -> Component
import org.joml.Matrix4f;

import java.awt.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: WidthHeightScreen
 * Created by HellFirePvP
 * Date: 02.08.2019 / 20:33
 */
public class WidthHeightScreen extends InputScreen implements IWidthHeightScreen {

    protected final int guiHeight;
    protected final int guiWidth;
    protected int guiLeft, guiTop;
    private float blitOffset = 0F;

    protected boolean closeWithInventoryKey = true;

    protected WidthHeightScreen(Component titleIn, int guiHeight, int guiWidth) {
        super(titleIn);
        this.guiHeight = guiHeight;
        this.guiWidth = guiWidth;
    }

    @Override
    protected void init() {
        super.init();

        this.initComponents();
    }

    public int getGuiLeft() {
        return this.guiLeft;
    }

    public int getGuiTop() {
        return this.guiTop;
    }

    public float getGuiZLevel() {
        return this.blitOffset; // Devuelve el entero como antes
    }

    public int getGuiWidth() {
        return this.guiWidth;
    }

    public int getGuiHeight() {
        return this.guiHeight;
    }

    public Rectangle getGuiBox() {
        return new Rectangle(this.getGuiLeft(), this.getGuiTop(), this.getGuiWidth(), this.getGuiHeight());
    }

    private void initComponents() {
        // 'width' y 'height' pertenecen a la clase Screen nativa de Minecraft
        this.guiLeft = this.width / 2 - this.guiWidth / 2;
        this.guiTop = this.height / 2 - this.guiHeight / 2;
    }

    protected void drawWHRect(GuiGraphics graphics, AbstractRenderableTexture resource) {
        RenderSystem.enableBlend();
        Blending.DEFAULT.apply();

        // Cambia el shader a uno que acepte colores, ya que tu formato es POSITION_COLOR_TEX
        RenderSystem.setShader(GameRenderer::getPositionColorTexShader);

        // AHORA SÍ: El shader recibirá este color blanco y el azul desaparecerá
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        RenderSystem.setShaderTexture(0, resource.getTextureLocation());

        Matrix4f matrix = graphics.pose().last().pose();

        RenderingGuiUtils.drawTexturedRect(
                matrix,
                guiLeft, guiTop,
                this.getGuiZLevel(),
                guiWidth, guiHeight,
                resource.getUOffset(), resource.getVOffset(),
                resource.getUWidth(), resource.getVWidth()
        );

        RenderSystem.disableBlend();
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (super.keyPressed(keyCode, scanCode, modifiers)) {
            return true;
        }

        // Verifica si es la tecla de inventario configurada por el jugador de forma dinámica
        if (this.closeWithInventoryKey && Minecraft.getInstance().options.keyInventory.isActiveAndMatches(InputConstants.getKey(keyCode, scanCode))) {
            this.onClose();
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (super.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }

        if (button == 1 && shouldRightClickCloseScreen(mouseX, mouseY)) {
            this.onClose();

            if (Minecraft.getInstance().screen == null) {
                Minecraft.getInstance().mouseHandler.grabMouse();
            }
            return true;
        }
        return false;
    }

    /**
     * @return false if rightclick shouldn't close the current screen, true if it should close the current screen
     */
    protected boolean shouldRightClickCloseScreen(double mouseX, double mouseY) {
        return false;
    }
}
