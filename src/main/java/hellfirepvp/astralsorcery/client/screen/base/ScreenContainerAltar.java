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
import com.mojang.blaze3d.vertex.VertexFormat;
import hellfirepvp.astralsorcery.client.lib.SpritesAS;
import hellfirepvp.astralsorcery.client.lib.TexturesAS;
import hellfirepvp.astralsorcery.client.resource.SpriteSheetResource;
import hellfirepvp.astralsorcery.client.util.Blending;
import hellfirepvp.astralsorcery.client.util.RenderingGuiUtils;
import hellfirepvp.astralsorcery.client.util.RenderingUtils;
import hellfirepvp.astralsorcery.common.container.ContainerAltarBase;
import hellfirepvp.astralsorcery.common.crafting.recipe.SimpleAltarRecipe;
import hellfirepvp.astralsorcery.common.crafting.recipe.SimpleAltarRecipeContext;
import hellfirepvp.astralsorcery.common.lib.RecipeTypesAS;
import hellfirepvp.astralsorcery.common.tile.altar.TileAltar;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Tuple;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.fml.LogicalSide;
import org.lwjgl.opengl.GL11;

import javax.annotation.Nullable;
import java.awt.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ScreenContainerAltar
 * Created by HellFirePvP
 * Date: 15.08.2019 / 17:08
 */
public abstract class ScreenContainerAltar<T extends ContainerAltarBase> extends ScreenCustomContainer<T> {

    public ScreenContainerAltar(T screenContainer, Inventory inv, Component name, int width, int height) {
        super(screenContainer, inv, name, width, height);
    }

    @Nullable
    public SimpleAltarRecipe findRecipe(boolean ignoreStarlightRequirement) {
        TileAltar ta = this.getMenu().getTileEntity();
        return RecipeTypesAS.TYPE_ALTAR.findRecipe(new SimpleAltarRecipeContext(Minecraft.getInstance().player, LogicalSide.CLIENT, ta)
                .setIgnoreStarlightRequirement(ignoreStarlightRequirement));
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.enableDepthTest();

        // CORRECCIÓN CRÍTICA: Primero dibujamos el fondo del contenedor de la superclase
        super.renderBg(guiGraphics, partialTicks, mouseX, mouseY);

        // Ahora que el fondo está listo, dibujamos la barra de Starlight encima
        this.renderGuiBackground(guiGraphics, partialTicks, mouseX, mouseY);
    }

    protected void renderStarlightBar(GuiGraphics guiGraphics, int offsetX, int offsetZ, int width, int height) {
        TileAltar altar = this.getMenu().getTileEntity();

        RenderSystem.enableBlend();
        Blending.DEFAULT.apply();
        RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        RenderSystem.setShaderTexture(0, TexturesAS.TEX_BLACK.getTextureLocation());
        RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX, buf -> {
            RenderingGuiUtils.rect(buf, guiGraphics, this.leftPos + offsetX, this.topPos + offsetZ, 0, width, height)
                    .draw();
        });

        float percFilled;
        Color barColor;
        if (altar.hasMultiblock()) {
            percFilled = altar.getAmbientStarlightPercent();
            barColor = Color.WHITE;
        } else {
            percFilled = 1.0F;
            barColor = Color.RED;
        }

        if (percFilled > 0) {
            SpriteSheetResource spriteStarlight = SpritesAS.SPR_STARLIGHT_STORE;

            // CORREGIDO: Enlazado moderno de la textura animada de la luz estelar
            RenderSystem.setShaderTexture(0, spriteStarlight.getResource().getTextureLocation());

            int tick = altar.getTicksExisted();

            float uOffset = spriteStarlight.getUOffset(tick);
            float vOffset = spriteStarlight.getVOffset(tick);
            float uWidth  = spriteStarlight.getUWidth();
            float vWidth  = spriteStarlight.getVWidth();

            RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX, buf -> {
                RenderingGuiUtils.rect(buf, guiGraphics, this.leftPos + offsetX, this.topPos + offsetZ, 0, (int) (width * percFilled), height)
                        .tex(uOffset, vOffset, uWidth * percFilled, vWidth)
                        .color(barColor.getRed() / 255.0F, barColor.getGreen() / 255.0F, barColor.getBlue() / 255.0F, 1.0F) // Mapeo a floats
                        .draw();
            });

            if (altar.hasMultiblock()) {
                SimpleAltarRecipe aar = findRecipe(true);
                if (aar != null) {
                    int req = aar.getStarlightRequirement();
                    int has = altar.getStoredStarlight();
                    if (has < req) {
                        int max = altar.getAltarType().getStarlightCapacity();
                        float percReq = (float) (req - has) / (float) max;
                        int from = (int) (width * percFilled);
                        int to = (int) (width * percReq);

                        RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX, buf -> {
                            RenderingGuiUtils.rect(buf, guiGraphics, this.leftPos + offsetX + from, this.topPos + offsetZ, 0, to, height)
                                    .tex(uOffset + uWidth * percFilled, vOffset, uWidth * percReq, vWidth)
                                    .color(0.2F, 0.5F, 1.0F, 0.4F) // Mantiene la previsualización azul transparente
                                    .draw();
                        });
                    }
                }
            }
        }

        // Limpieza de estados al terminar la barra
        RenderSystem.disableBlend();
    }

    public abstract void renderGuiBackground(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY);
}
