/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.screen.base;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import hellfirepvp.astralsorcery.client.lib.TexturesAS;
import hellfirepvp.astralsorcery.client.resource.AbstractRenderableTexture;
import hellfirepvp.astralsorcery.client.util.RenderingGuiUtils;
import hellfirepvp.astralsorcery.client.util.RenderingUtils;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.lwjgl.opengl.GL11;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ScreenCustomContainer
 * Created by HellFirePvP
 * Date: 15.08.2019 / 14:56
 */
public abstract class ScreenCustomContainer<T extends AbstractContainerMenu> extends AbstractContainerScreen<T> implements IWidthHeightScreen {

    private final int sWidth, sHeight;

    public ScreenCustomContainer(T screenContainer, Inventory inv, Component name, int width, int height) {
        super(screenContainer, inv, name);
        this.sWidth = width;
        this.sHeight = height;
    }

    public abstract AbstractRenderableTexture getBackgroundTexture();

    @Override
    protected void init() {
        // En 1.20.1 se usan imageWidth e imageHeight
        this.imageWidth = sWidth;
        this.imageHeight = sHeight;
        super.init();
        // guiLeft y guiTop ahora son leftPos y topPos, calculados automáticamente en super.init()
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, this.getBackgroundTexture().getTextureLocation());

        float u = this.getBackgroundTexture().getUOffset();
        float v = this.getBackgroundTexture().getVOffset();
        float uWidth = this.getBackgroundTexture().getUWidth();
        float vHeight = this.getBackgroundTexture().getVWidth();

        // 3. Renderizar el plano usando el builder limpio pasándole la instancia de la pantalla (this)
        RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX, buf -> {
            RenderingGuiUtils.rect(buf, guiGraphics, this)
                    .tex(u, v, uWidth, vHeight)
                    .draw();
        });
    }

    @Override
    public int getGuiLeft() {
        return this.leftPos; // Mapea al campo nativo de AbstractContainerScreen
    }

    @Override
    public int getGuiTop() {
        return this.topPos; // Mapea al campo nativo de AbstractContainerScreen
    }

    @Override
    public int getGuiWidth() {
        return this.sWidth;
    }

    @Override
    public int getGuiHeight() {
        return this.sHeight;
    }

    @Override
    public float getGuiZLevel() {
        return 0F;
    }
}
