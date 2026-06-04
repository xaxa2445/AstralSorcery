/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.screen.journal.page;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import hellfirepvp.astralsorcery.client.lib.TexturesAS;
import hellfirepvp.astralsorcery.client.resource.BlockAtlasTexture;
import hellfirepvp.astralsorcery.client.util.RenderingGuiUtils;
import hellfirepvp.astralsorcery.client.util.RenderingUtils;
import hellfirepvp.astralsorcery.common.crafting.recipe.LiquidInfusion;
import hellfirepvp.astralsorcery.common.data.research.ProgressionTier;
import hellfirepvp.astralsorcery.common.data.research.ResearchHelper;
import hellfirepvp.astralsorcery.common.data.research.ResearchNode;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidType;
import org.lwjgl.opengl.GL11;

import javax.annotation.Nullable;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RenderPageLiquidInfusion
 * Created by HellFirePvP
 * Date: 29.05.2020 / 00:22
 */
public class RenderPageLiquidInfusion extends RenderPageRecipeTemplate {

    private final LiquidInfusion recipe;

    public RenderPageLiquidInfusion(@Nullable ResearchNode node, int nodePage, LiquidInfusion recipe) {
        super(node, nodePage);
        this.recipe = recipe;
    }

    @Override
    public void render(GuiGraphics graphics, float x, float y, float z, float pTicks, float mouseX, float mouseY) {
        this.clearFrameRectangles();

        this.renderRecipeGrid(graphics, x, y, z, TexturesAS.TEX_GUI_BOOK_GRID_INFUSION);
        this.renderExpectedItemStackOutput(graphics, x + 78, y + 25, z, 1.4F, this.recipe.getOutput(ItemStack.EMPTY));
        this.renderInfoStar(graphics, x, y, z, pTicks);

        float renderX = x + 80;
        float renderY = y + 128;
        this.renderItemStack(graphics, renderX, renderY + 15, z, 1.2F, new ItemStack(BlocksAS.INFUSER.get()));
        this.renderExpectedIngredientInput(graphics, renderX, renderY, z, 1.2F, 0, this.recipe.getItemInput());

        RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, InventoryMenu.BLOCK_ATLAS);

        RenderSystem.enableBlend();
        // Aseguramos transparencia básica para fluidos
        RenderSystem.defaultBlendFunc();

        TextureAtlasSprite tas = RenderingUtils.getParticleTexture(new FluidStack(this.recipe.getLiquidInput(), FluidType.BUCKET_VOLUME));

        RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX, buf -> {
            graphics.pose().pushPose();
            graphics.pose().translate(x, y, z);

            // Llamamos a los métodos que usan el buf (VertexConsumer)
            renderLiquidInput(buf, graphics, tas, 1, 0);
            renderLiquidInput(buf, graphics, tas, 2, 0);
            renderLiquidInput(buf, graphics, tas, 3, 0);
            renderLiquidInput(buf, graphics, tas, 1, 4);
            renderLiquidInput(buf, graphics, tas, 2, 4);
            renderLiquidInput(buf, graphics, tas, 3, 4);
            renderLiquidInput(buf, graphics, tas, 0, 1);
            renderLiquidInput(buf, graphics, tas, 0, 2);
            renderLiquidInput(buf, graphics, tas, 0, 3);
            renderLiquidInput(buf, graphics, tas, 4, 1);
            renderLiquidInput(buf, graphics, tas, 4, 2);
            renderLiquidInput(buf, graphics, tas, 4, 3);

            graphics.pose().popPose();
        });

        RenderSystem.disableBlend();
    }

    private void renderLiquidInput(BufferBuilder buf, GuiGraphics renderStack, TextureAtlasSprite tas, int x, int y) {
        RenderingGuiUtils.rect(buf, renderStack, 28 + x * 25.15F, 76 + y * 25.15F, 0, 22.3F, 22.3F)
                .tex(tas)
                .draw();
    }

    @Override
    public boolean propagateMouseClick(double mouseX, double mouseZ) {
        return this.handleBookLookupClick(mouseX, mouseZ);
    }

    @Override
    public void postRender(GuiGraphics renderStack, float x, float y, float z, float pTicks, float mouseX, float mouseY) {
        this.renderHoverTooltips(renderStack, mouseX, mouseY, z, this.recipe.getId());
        this.renderInfoStarTooltips(renderStack, x, y, z, mouseX, mouseY, (toolTip) -> {
            toolTip.add(Component.translatable("astralsorcery.journal.recipe.infusion.liquid",
                    this.recipe.getLiquidInput().getFluidType().getDescription(new FluidStack(this.recipe.getLiquidInput(), FluidType.BUCKET_VOLUME))));
            toolTip.add(Component.translatable("astralsorcery.journal.recipe.infusion.chance.format",
                    this.getInfuserChanceDescription(this.recipe.getConsumptionChance())));
            if (this.recipe.doesConsumeMultipleFluids()) {
                toolTip.add(Component.translatable("astralsorcery.journal.recipe.infusion.multiple"));
            }
            if (!this.recipe.acceptsChaliceInput() && ResearchHelper.getClientProgress().getTierReached().isThisLaterOrEqual(ProgressionTier.TRAIT_CRAFT)) {
                toolTip.add(Component.translatable("astralsorcery.journal.recipe.infusion.no_chalice"));
            }
            if (this.recipe.doesCopyNBTToOutputs()) {
                toolTip.add(Component.translatable("astralsorcery.journal.recipe.infusion.copy_nbt"));
            }
        });
    }
}
