/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.screen.journal;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import hellfirepvp.astralsorcery.client.resource.AbstractRenderableTexture;
import hellfirepvp.astralsorcery.client.screen.base.WidthHeightScreen;
import hellfirepvp.astralsorcery.client.screen.journal.bookmark.BookmarkProvider;
import hellfirepvp.astralsorcery.client.util.Blending;
import hellfirepvp.astralsorcery.client.util.RenderingDrawUtils;
import hellfirepvp.astralsorcery.client.util.RenderingGuiUtils;
import hellfirepvp.astralsorcery.client.util.RenderingUtils;
import hellfirepvp.astralsorcery.common.util.MiscUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.locale.Language;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;


import java.awt.*;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ScreenJournal
 * Created by HellFirePvP
 * Date: 03.08.2019 / 16:27
 */
public class ScreenJournal extends WidthHeightScreen {

    public static final int NO_BOOKMARK = -1;
    protected static List<BookmarkProvider> bookmarks = Lists.newArrayList();

    protected final int bookmarkIndex;

    protected Map<Rectangle, BookmarkProvider> drawnBookmarks = Maps.newHashMap();

    protected ScreenJournal(Component titleIn, int bookmarkIndex) {
        this(titleIn, 270, 420, bookmarkIndex);
    }

    public ScreenJournal(Component titleIn, int guiHeight, int guiWidth, int bookmarkIndex) {
        super(titleIn, guiHeight, guiWidth);
        this.bookmarkIndex = bookmarkIndex;
    }

    public static boolean addBookmark(BookmarkProvider bookmarkProvider) {
        int index = bookmarkProvider.getIndex();
        if (MiscUtils.contains(bookmarks, bm -> bm.getIndex() == index)) {
            return false;
        }
        bookmarks.add(bookmarkProvider);
        return true;
    }

    protected void drawTextureOnly(GuiGraphics graphics, AbstractRenderableTexture texture) {
        PoseStack renderStack = graphics.pose();
        renderStack.pushPose();
        renderStack.translate(0, 0, 100);
        RenderSystem.enableBlend();
        Blending.DEFAULT.apply();
        drawWHRect(graphics, texture);
        RenderSystem.disableBlend();
        renderStack.popPose();
    }

    protected void drawDefault(GuiGraphics graphics, AbstractRenderableTexture texture, int mouseX, int mouseY) {
        drawTextureOnly(graphics, texture);
        drawBookmarks(graphics, mouseX, mouseY); // Los marcadores se dibujan aquí una vez
    }

    private void drawBookmarks(GuiGraphics graphics, int mouseX, int mouseY) {
        drawnBookmarks.clear();

        int bookmarkWidth  = 67;
        int bookmarkHeight = 15;
        float bookmarkGap    = 18;

        float offsetX = guiLeft + guiWidth - 17.25F;
        float offsetY = guiTop  + 20;

        bookmarks.sort(Comparator.comparing(BookmarkProvider::getIndex));

        for (BookmarkProvider bookmarkProvider : bookmarks) {
            if (bookmarkProvider.canSee()) {
                Rectangle r = drawBookmark(
                        graphics, offsetX, offsetY,
                        bookmarkWidth, bookmarkHeight,
                        bookmarkWidth + (bookmarkIndex == bookmarkProvider.getIndex() ? 0 : 5),
                        this.getGuiZLevel(),
                        bookmarkProvider.getUnlocalizedName(), 0x00000000, mouseX, mouseY,
                        bookmarkProvider.getTextureBookmark(), bookmarkProvider.getTextureBookmarkStretched());
                drawnBookmarks.put(r, bookmarkProvider);
                offsetY += bookmarkGap;
            }
        }
    }

    private Rectangle drawBookmark(GuiGraphics graphics,
                                   float offsetX, float offsetY, int width, int height, int mouseOverWidth,
                                   float zLevel, Component title, int titleRGBColor, int mouseX, int mouseY,
                                   AbstractRenderableTexture texture, AbstractRenderableTexture textureStretched) {

        // 1. Determinar qué textura usar
        Rectangle r = new Rectangle(Mth.floor(offsetX), Mth.floor(offsetY), Mth.floor(width), Mth.floor(height));
        boolean hovered = r.contains(mouseX, mouseY);
        AbstractRenderableTexture toDraw = hovered ? textureStretched : texture;
        int actualWidth = hovered ? mouseOverWidth : width;

        // 2. Configurar el shader moderno (POSITION_TEX para tu formato DefaultVertexFormat.POSITION_TEX)
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, toDraw.getTextureLocation());

        // 3. Renderizado modernizado
        RenderSystem.enableBlend();
        // Reemplazo de Blending.DEFAULT.apply() si fuera necesario,
        // pero usualmente RenderSystem.defaultBlendFunc() es suficiente
        RenderSystem.defaultBlendFunc();

        Matrix4f matrix = graphics.pose().last().pose();

        // Usamos blit moderno o el método de dibujo directo corregido
        graphics.blit(toDraw.getTextureLocation(),
                (int)offsetX, (int)offsetY,
                0, 0, // u, v
                actualWidth, height,
                actualWidth, height);

        RenderSystem.disableBlend();

        // 4. Renderizado del texto (se mantiene igual)
        graphics.pose().pushPose();
        graphics.pose().translate(offsetX + 2, offsetY + 4, zLevel + 50);
        graphics.pose().scale(0.7F, 0.7F, 0.7F);

        // Asegúrate de que RenderingDrawUtils no llame a bindTexture internamente
        RenderingDrawUtils.renderStringAt(null, graphics, title, titleRGBColor);

        graphics.pose().popPose();

        return new Rectangle(Mth.floor(offsetX), Mth.floor(offsetY), Mth.floor(actualWidth), Mth.floor(height));
    }

    protected boolean handleBookmarkClick(double mouseX, double mouseY) {
        return handleJournalNavigationBookmarkClick(mouseX, mouseY);
    }

    private boolean handleJournalNavigationBookmarkClick(double mouseX, double mouseY) {
        for (Rectangle bookmarkRectangle : drawnBookmarks.keySet()) {
            BookmarkProvider provider = drawnBookmarks.get(bookmarkRectangle);
            if (bookmarkIndex != provider.getIndex() && bookmarkRectangle.contains(mouseX, mouseY)) {
                ScreenJournalProgression.resetJournal();
                Minecraft.getInstance().setScreen(provider.getGuiScreen());
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
