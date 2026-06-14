/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.screen.base;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import hellfirepvp.astralsorcery.client.ClientScheduler;
import hellfirepvp.astralsorcery.client.lib.TexturesAS;
import hellfirepvp.astralsorcery.client.util.RenderingGuiUtils;
import hellfirepvp.astralsorcery.client.util.RenderingUtils;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import org.joml.Matrix4f;

import java.awt.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: NavigationArrowScreen
 * Created by HellFirePvP
 * Date: 15.06.2020 / 17:25
 */
public interface NavigationArrowScreen {

    default public Rectangle drawArrow(GuiGraphics renderStack, int offsetLeft, int offsetTop, float guiZLevel, Type direction, int mouseX, int mouseY, float pTicks) {
        float width = 30F;
        float height = 15F;

        Rectangle rectArrow = new Rectangle(offsetLeft, offsetTop, (int) width, (int) height);
        renderStack.pose().pushPose();
        renderStack.pose().translate(rectArrow.getX() + (width / 2), rectArrow.getY() + (height / 2), 0);
        float uFrom, vFrom = direction == Type.LEFT ? 0.5F : 0F;
        if (rectArrow.contains(mouseX, mouseY)) {
            uFrom = 0.5F;
            renderStack.pose().scale(1.1F, 1.1F, 1.1F);
        } else {
            uFrom = 0F;
            double t = ClientScheduler.getClientTick() + pTicks;
            float sin = ((float) Math.sin(t / 4F)) / 32F + 1F;
            renderStack.pose().scale(sin, sin, sin);
        }
        renderStack.pose().translate(-(width / 2), -(height / 2), 0);
        RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, TexturesAS.TEX_GUI_BOOK_ARROWS.getTextureLocation());

        RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX, buf -> {
            RenderingGuiUtils.rect(buf, renderStack, 0, 0, guiZLevel, width, height)
                    .tex(uFrom, vFrom, 0.5F, 0.5F)
                    .color(1F, 1F, 1F, 0.8F)
                    .draw();
        });


        renderStack.pose().popPose();

        return rectArrow;
    }

    public static enum Type {

        LEFT,
        RIGHT

    }
}
