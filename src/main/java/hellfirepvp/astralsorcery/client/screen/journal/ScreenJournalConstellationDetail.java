/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.screen.journal;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import hellfirepvp.astralsorcery.client.ClientScheduler;
import hellfirepvp.astralsorcery.client.lib.TexturesAS;
import hellfirepvp.astralsorcery.client.screen.base.NavigationArrowScreen;
import hellfirepvp.astralsorcery.client.screen.journal.page.RenderPageAltarRecipe;
import hellfirepvp.astralsorcery.client.screen.journal.page.RenderablePage;
import hellfirepvp.astralsorcery.client.util.*;
import hellfirepvp.astralsorcery.common.base.MoonPhase;
import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import hellfirepvp.astralsorcery.common.constellation.IMinorConstellation;
import hellfirepvp.astralsorcery.common.constellation.IWeakConstellation;
import hellfirepvp.astralsorcery.common.constellation.SkyHandler;
import hellfirepvp.astralsorcery.common.constellation.world.WorldContext;
import hellfirepvp.astralsorcery.common.crafting.recipe.SimpleAltarRecipe;
import hellfirepvp.astralsorcery.common.data.journal.JournalPage;
import hellfirepvp.astralsorcery.common.data.research.PlayerProgress;
import hellfirepvp.astralsorcery.common.data.research.ProgressionTier;
import hellfirepvp.astralsorcery.common.data.research.ResearchHelper;
import hellfirepvp.astralsorcery.common.item.ItemConstellationPaper;
import hellfirepvp.astralsorcery.common.item.armor.ItemMantle;
import hellfirepvp.astralsorcery.common.lib.ItemsAS;
import hellfirepvp.astralsorcery.common.lib.SoundsAS;
import hellfirepvp.astralsorcery.common.util.RecipeHelper;
import hellfirepvp.astralsorcery.common.util.sound.SoundHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraftforge.fml.LogicalSide;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

import java.awt.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ScreenJournalConstellationDetail
 * Created by HellFirePvP
 * Date: 04.08.2019 / 10:54
 */
public class ScreenJournalConstellationDetail extends ScreenJournal implements NavigationArrowScreen {

    private final ScreenJournal origin;
    private final IConstellation constellation;
    private final boolean detailed;

    private int doublePageID = 0;
    private int doublePages = 0;
    private List<MoonPhase> activePhases = null;

    private RenderablePage lastFramePage = null;
    private Rectangle rectBack, rectNext, rectPrev;

    private final List<FormattedCharSequence> locTextMain = new ArrayList<>();
    private final List<FormattedCharSequence> locTextRitual = new ArrayList<>();
    private final List<FormattedCharSequence> locTextRefraction = new ArrayList<>();
    private final List<FormattedCharSequence> locTextMantle = new ArrayList<>();

    public ScreenJournalConstellationDetail(ScreenJournal origin, IConstellation cst) {
        super(cst.getConstellationName(), NO_BOOKMARK);
        this.origin = origin;
        this.constellation = cst;

        this.font = Minecraft.getInstance().font;

        this.detailed = ResearchHelper.getClientProgress().hasConstellationDiscovered(cst);

        PlayerProgress playerProgress = ResearchHelper.getClientProgress();
        if (this.detailed) {
            if (playerProgress.getTierReached().isThisLaterOrEqual(ProgressionTier.ATTUNEMENT)) {
                this.doublePages++;
            }
            if (playerProgress.getTierReached().isThisLaterOrEqual(ProgressionTier.TRAIT_CRAFT)) {
                if (!(constellation instanceof IMinorConstellation)) {
                    this.doublePages++; //mantle info pages
                }
                this.doublePages++; //constellation paper page
            }
        }

        testActivePhases();
        buildMainText();
        buildEnchText();
        buildRitualText();
        buildCapeText();
    }

    public IConstellation getConstellation() {
        return constellation;
    }

    private void buildCapeText() {
        if (this.constellation instanceof IWeakConstellation) {
            if (ResearchHelper.getClientProgress().getTierReached().isThisLaterOrEqual(ProgressionTier.TRAIT_CRAFT)) {
                Component txtMantle = ((IWeakConstellation) this.constellation).getInfoMantleEffect();

                locTextMantle.addAll(font.split(Component.translatable("astralsorcery.journal.constellation.mantle"), JournalPage.DEFAULT_WIDTH));
                locTextMantle.add(FormattedCharSequence.EMPTY);

                for (String segment : txtMantle.getString().split("<NL>")) {
                    locTextMantle.addAll(font.split(Component.literal(segment), JournalPage.DEFAULT_WIDTH));
                    locTextMantle.add(FormattedCharSequence.EMPTY);
                }
            }
        }
    }

    private void buildEnchText() {
        if (ResearchHelper.getClientProgress().getTierReached().isThisLaterOrEqual(ProgressionTier.CONSTELLATION_CRAFT)) {
            Component txt = this.constellation.getConstellationEnchantmentDescription();

            locTextRefraction.addAll(font.split(Component.translatable("astralsorcery.journal.constellation.enchantments"), JournalPage.DEFAULT_WIDTH));
            locTextRefraction.add(FormattedCharSequence.EMPTY);


            List<FormattedCharSequence> lines = new LinkedList<>();
            for (String segment : txt.getString().split("<NL>")) {
                locTextRefraction.addAll(font.split(Component.literal(segment), JournalPage.DEFAULT_WIDTH));
                locTextRefraction.add(FormattedCharSequence.EMPTY);
            }
        }
    }

    private void buildRitualText() {
        if (this.constellation instanceof IMinorConstellation minor) {
            if (ResearchHelper.getClientProgress().getTierReached().isThisLaterOrEqual(ProgressionTier.TRAIT_CRAFT)) {
                Component txt = minor.getInfoTraitEffect();

                locTextRitual.addAll(font.split(Component.translatable("astralsorcery.journal.constellation.ritual.trait"), JournalPage.DEFAULT_WIDTH));
                locTextRitual.add(FormattedCharSequence.EMPTY);

                List<FormattedCharSequence> lines = new LinkedList<>();
                for (String segment : txt.getString().split("<NL>")) {
                    locTextRitual.addAll(font.split(Component.literal(segment), JournalPage.DEFAULT_WIDTH));
                    locTextRitual.add(FormattedCharSequence.EMPTY);
                }
            }
        } else if (this.constellation instanceof IWeakConstellation weak) {
            if (ResearchHelper.getClientProgress().getTierReached().isThisLaterOrEqual(ProgressionTier.ATTUNEMENT)) {
                Component txt = weak.getInfoRitualEffect();

                locTextRitual.addAll(font.split(Component.translatable("astralsorcery.journal.constellation.ritual"), JournalPage.DEFAULT_WIDTH));
                locTextRitual.add(FormattedCharSequence.EMPTY);

                List<FormattedCharSequence> lines = new LinkedList<>();
                for (String segment : txt.getString().split("<NL>")) {
                    locTextRitual.addAll(font.split(Component.literal(segment), JournalPage.DEFAULT_WIDTH));
                    locTextRitual.add(FormattedCharSequence.EMPTY);
                }
                locTextRitual.addAll(lines);
                locTextRitual.add(FormattedCharSequence.EMPTY);
            }
            if (ResearchHelper.getClientProgress().getTierReached().isThisLaterOrEqual(ProgressionTier.TRAIT_CRAFT)) {
                Component txtCorrupted = weak.getInfoCorruptedRitualEffect();


                locTextRitual.addAll(font.split(
                        Component.translatable("astralsorcery.journal.constellation.corruption"),
                        JournalPage.DEFAULT_WIDTH
                ));
                locTextRitual.add(FormattedCharSequence.EMPTY);

                List<FormattedCharSequence> lines = new LinkedList<>();
                for (String segment : txtCorrupted.getString().split("<NL>")) {
                    locTextRitual.addAll(font.split(Component.literal(segment), JournalPage.DEFAULT_WIDTH));
                    locTextRitual.add(FormattedCharSequence.EMPTY);
                }
            }
        }
    }

    private void buildMainText() {
        Component txt = this.constellation.getConstellationDescription();

        List<FormattedCharSequence> lines = new LinkedList<>();
        for (String segment : txt.getString().split("<NL>")) {
            locTextMain.addAll(font.split(Component.literal(segment), JournalPage.DEFAULT_WIDTH));
            locTextMain.add(FormattedCharSequence.EMPTY);
        }
    }

    private void testActivePhases() {
        WorldContext ctx = SkyHandler.getContext(Minecraft.getInstance().level, LogicalSide.CLIENT);
        if (ctx == null) {
            return;
        }
        this.activePhases = new LinkedList<>();
        for (MoonPhase phase : MoonPhase.values()) {
            if (ctx.getConstellationHandler().isActiveInPhase(this.constellation, phase)) {
                this.activePhases.add(phase);
            }
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float pTicks) {
        this.lastFramePage = null;

        if (this.doublePageID == 0) {
            drawCstBackground(guiGraphics);
            drawDefault(guiGraphics, TexturesAS.TEX_GUI_BOOK_FRAME_LEFT, mouseX, mouseY);
        } else {
            drawDefault(guiGraphics, TexturesAS.TEX_GUI_BOOK_BLANK, mouseX, mouseY);
        }

        drawNavArrows(guiGraphics, pTicks, mouseX, mouseY);
        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(0, 0, 120);
        switch (doublePageID) {
            case 0:
                drawPageConstellation(guiGraphics, pTicks);
                drawPagePhaseInformation(guiGraphics);
                drawPageExtendedInformation(guiGraphics);
                break;
            case 1:
                drawRefractionTableInformation(guiGraphics, mouseX, mouseY, pTicks);
                break;
            case 2:
                drawCapeInformationPages(guiGraphics, mouseX, mouseY, pTicks);
                if (this.constellation instanceof IMinorConstellation) { //Doesn't have a 3rd double page
                    drawConstellationPaperRecipePage(guiGraphics, mouseX, mouseY, pTicks);
                }
                break;
            case 3:
                drawConstellationPaperRecipePage(guiGraphics, mouseX, mouseY, pTicks);
                break;
            default:
                break;
        }
        guiGraphics.pose().popPose();
    }

    private void drawRefractionTableInformation(GuiGraphics graphics, int mouseX, int mouseY, float pTicks) {
        // Primera columna (Ritual)
        PoseStack renderStack = graphics.pose();
        for (int i = 0; i < locTextRitual.size(); i++) {
            FormattedCharSequence line = locTextRitual.get(i);
            renderStack.pushPose();
            // Mantenemos tu lógica de posicionamiento
            renderStack.translate(guiLeft + 30, guiTop + 30 + (i * 10), this.getGuiZLevel());

            // CORRECCIÓN:
            // 1. Pasamos el fontRenderer primero.
            // 2. Quitamos el 'true' del final porque tu utilidad no lo tiene.
            RenderingDrawUtils.renderStringAt(this.font, graphics, line, 0xFFCCCCCC);

            renderStack.popPose();
        }

        // Segunda columna (Refraction)
        for (int i = 0; i < locTextRefraction.size(); i++) {
            FormattedCharSequence line = locTextRefraction.get(i);
            renderStack.pushPose();
            renderStack.translate(guiLeft + 220, guiTop + 30 + (i * 10), this.getGuiZLevel());

            // Misma corrección aquí
            RenderingDrawUtils.renderStringAt(this.font, graphics, line, 0xFFCCCCCC);

            renderStack.popPose();
        }
    }

    private void drawCapeInformationPages(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        // 1. Renderizado del texto del Mantle (Capa)
        PoseStack renderStack = graphics.pose();
        for (int i = 0; i < locTextMantle.size(); i++) {
            FormattedCharSequence line = locTextMantle.get(i);
            renderStack.pushPose();
            renderStack.translate(guiLeft + 30, guiTop + 30 + (i * 10), this.getGuiZLevel());

            // CORRECCIÓN: Orden (Font, Stack, Line, Color) y sin el booleano extra
            RenderingDrawUtils.renderStringAt(this.font, graphics, line, 0xFFCCCCCC);

            renderStack.popPose();
        }

        // 2. Lógica de progresión para mostrar la receta
        if (ResearchHelper.getClientProgress().getTierReached().isThisLaterOrEqual(ProgressionTier.TRAIT_CRAFT)) {
            // En 1.20.1, asegúrate de que el predicado de stack use las nuevas funciones de Forge/NeoForge si es necesario
            SimpleAltarRecipe recipe = RecipeHelper.findAltarRecipeResult(stack ->
                    stack.getItem() instanceof ItemMantle &&
                            this.constellation.equals(ItemsAS.MANTLE.get().getConstellation(stack)));

            if (recipe != null) {
                // Nota: El constructor de RenderPageAltarRecipe debe recibir PoseStack si lo actualizaste antes
                lastFramePage = new RenderPageAltarRecipe(null, -1, recipe);

                // Renderizado de la receta en la página derecha
                // Asegúrate de que los tipos de datos (float/double) coincidan con la firma de RenderPage
                lastFramePage.render(graphics, guiLeft + 220, guiTop + 20, this.getGuiZLevel(), partialTicks, (float) mouseX, (float) mouseY);
                lastFramePage.postRender(graphics, guiLeft + 220, guiTop + 20, this.getGuiZLevel(), partialTicks, (float) mouseX, (float) mouseY);
            }
        }
    }

    private void drawConstellationPaperRecipePage(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        if (ResearchHelper.getClientProgress().getTierReached().isThisLaterOrEqual(ProgressionTier.TRAIT_CRAFT)) {
            SimpleAltarRecipe recipe = RecipeHelper.findAltarRecipeResult(stack ->
                    stack.getItem() instanceof ItemConstellationPaper &&
                    this.constellation.equals(ItemsAS.CONSTELLATION_PAPER.get().getConstellation(stack)));

            if (recipe != null) {
                lastFramePage = new RenderPageAltarRecipe(null, -1, recipe);
                lastFramePage.render    (graphics, guiLeft + 30, guiTop + 20, this.getGuiZLevel(), partialTicks, mouseX, mouseY);
                lastFramePage.postRender(graphics, guiLeft + 30, guiTop + 20, this.getGuiZLevel(), partialTicks, mouseX, mouseY);
            }
        }
    }

    private void drawPageExtendedInformation(GuiGraphics graphics) {
        PoseStack renderStack = graphics.pose();
        MutableComponent info = this.getConstellation().getConstellationTag();
        if (!detailed) {
            info = Component.translatable("astralsorcery.journal.constellation.unknown");
        }

        int width = font.width(info);
        float chX = 305 - (width / 2F);
        renderStack.pushPose();
        renderStack.translate(guiLeft + chX, guiTop + 44, this.getGuiZLevel());
        RenderingDrawUtils.renderStringAt(font, graphics, info, 0xFFCCCCCC);
        renderStack.popPose();

        if (detailed && !locTextMain.isEmpty()) {
            int offsetX = 220, offsetY = 77;
            renderStack.pushPose();
            renderStack.translate(guiLeft + offsetX, guiTop + offsetY, this.getGuiZLevel());
            for (FormattedCharSequence line : locTextMain) {
                RenderingDrawUtils.renderStringAt(font, graphics, line, 0xFFCCCCCC);
                renderStack.translate(0, 13, 0);
            }
            renderStack.popPose();
        }
    }

    private void drawPagePhaseInformation(GuiGraphics graphics) {
        PoseStack renderStack = graphics.pose();
        if (this.activePhases == null) {
            this.testActivePhases();
            if (this.activePhases == null) {
                return;
            }
        }

        List<MoonPhase> phases = this.activePhases;
        if (phases.isEmpty()) {

            MutableComponent none = Component.translatable("astralsorcery.journal.constellation.unknown");
            float scale = 1.8F;
            float length = font.width(none) * scale;
            float offsetLeft = guiLeft + 296 - length / 2;
            int offsetTop = guiTop + 199;

            renderStack.pushPose();
            renderStack.translate(offsetLeft + 10, offsetTop, getGuiZLevel());
            renderStack.scale(scale, scale, scale);
            RenderingDrawUtils.renderStringAt(this.font, graphics, none.getVisualOrderText(), 0xCCDDDDDD);
            renderStack.popPose();
        } else {
            boolean known = ResearchHelper.getClientProgress().hasConstellationDiscovered(this.constellation);

            int size = 19;
            int offsetX = 95 + (width / 2) - (MoonPhase.values().length * (size + 2)) / 2;
            int offsetY = 199 + guiTop;

            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();

            MoonPhase[] mPhases = MoonPhase.values();
            for (int i = 0; i < mPhases.length; i++) {
                MoonPhase phase = mPhases[i];
                int index = i;

                float brightness;
                RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                RenderSystem.setShaderTexture(0, phase.getTexture().getTextureLocation());
                if (known && this.activePhases.contains(phase)) {
                    Blending.PREALPHA.apply();
                    brightness = 1F;
                } else {
                    RenderSystem.defaultBlendFunc();
                    brightness = 0.7F;
                }
                RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX, buf -> {
                    org.joml.Matrix4f matrix = renderStack.last().pose();
                    RenderingGuiUtils.rect(buf, matrix, offsetX + (index * (size + 2)), offsetY, this.getGuiZLevel(), size, size)
                            .color(brightness, brightness, brightness, brightness)
                            .draw();
                });
            }
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
        }
    }

    private void drawPageConstellation(GuiGraphics graphics, float partial) {
        MutableComponent cstName = this.constellation.getConstellationName();
        int width = font.width(cstName);

        graphics.pose().pushPose();
        graphics.pose().translate(guiLeft + (305 - (width * 1.8F / 2F)), guiTop + 26, this.getGuiZLevel());
        graphics.pose().scale(1.8F, 1.8F, 1);
        RenderingDrawUtils.renderStringAt(this.font, graphics, cstName.getVisualOrderText(), 0xFFC3C3C3);
        graphics.pose().popPose();

        MutableComponent dstInfo = constellation.getConstellationTypeDescription();
        if (!detailed) {
            dstInfo = Component.translatable("astralsorcery.journal.constellation.unknown");
        }
        width = font.width(dstInfo);

        graphics.pose().pushPose();
        graphics.pose().translate(guiLeft + (305 - (width / 2F)), guiTop + 219, this.getGuiZLevel());
        RenderingDrawUtils.renderStringAt(this.font, graphics, dstInfo.getVisualOrderText(), 0xFFDDDDDD);
        graphics.pose().popPose();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RandomSource rand = RandomSource.create(0x4196A15C91A5E199L);
        boolean known = ResearchHelper.getClientProgress().hasConstellationDiscovered(constellation);
        RenderingConstellationUtils.renderConstellationIntoGUI(
                known ? constellation.getConstellationColor() : constellation.getTierRenderColor(), constellation, graphics,
                guiLeft + 40, guiTop + 60, this.getGuiZLevel(),
                150, 150, 2F,
                () -> 0.6F + 0.4F * RenderingConstellationUtils.conCFlicker(ClientScheduler.getClientTick(), partial, 12 + rand.nextInt(10)),
                true, false);
        RenderSystem.disableBlend();
    }

    private void drawNavArrows(GuiGraphics renderStack, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        this.rectNext = null;
        this.rectPrev = null;
        this.rectBack = this.drawArrow(renderStack, guiLeft + 197, guiTop + 230, this.getGuiZLevel(), Type.LEFT, mouseX, mouseY, partialTicks);

        if (doublePageID - 1 >= 0) {
            this.rectPrev = this.drawArrow(renderStack, guiLeft + 25, guiTop + 220, this.getGuiZLevel(), Type.LEFT, mouseX, mouseY, partialTicks);
        }

        if (doublePageID + 1 <= doublePages) {
            this.rectNext = this.drawArrow(renderStack, guiLeft + 367, guiTop + 220, this.getGuiZLevel(), Type.RIGHT, mouseX, mouseY, partialTicks);
        }

        RenderSystem.disableBlend();
    }

    private void drawCstBackground(GuiGraphics guiGraphics) {
        // 1. Preparamos el shader global para esta operación
        RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        // DIBUJAR TEX_BLACK
        RenderSystem.setShaderTexture(0, TexturesAS.TEX_BLACK.getTextureLocation());
        RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX, buf -> {
            Matrix4f offset = guiGraphics.pose().last().pose();
            buf.vertex(offset, (float)guiLeft + 15,  (float)guiTop + 240, this.getGuiZLevel()).color(1F, 1F, 1F, 1F).uv(0, 1).endVertex();
            buf.vertex(offset, (float)guiLeft + 200, (float)guiTop + 240, this.getGuiZLevel()).color(1F, 1F, 1F, 1F).uv(1, 1).endVertex();
            buf.vertex(offset, (float)guiLeft + 200, (float)guiTop + 10,  this.getGuiZLevel()).color(1F, 1F, 1F, 1F).uv(1, 0).endVertex();
            buf.vertex(offset, (float)guiLeft + 15,  (float)guiTop + 10,  this.getGuiZLevel()).color(1F, 1F, 1F, 1F).uv(0, 0).endVertex();
        });

        // DIBUJAR TEX_GUI_BACKGROUND_CONSTELLATIONS
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        RenderSystem.setShaderTexture(0, TexturesAS.TEX_GUI_BACKGROUND_CONSTELLATIONS.getTextureLocation());
        RenderingUtils.draw(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX, buf -> {
            Matrix4f offset = guiGraphics.pose().last().pose();
            buf.vertex(offset, (float)guiLeft + 15,  (float)guiTop + 240, this.getGuiZLevel()).color(0.8F, 0.8F, 1F, 0.5F).uv(0.3F, 0.9F).endVertex();
            buf.vertex(offset, (float)guiLeft + 200, (float)guiTop + 240, this.getGuiZLevel()).color(0.8F, 0.8F, 1F, 0.5F).uv(0.7F, 0.9F).endVertex();
            buf.vertex(offset, (float)guiLeft + 200, (float)guiTop + 10,  this.getGuiZLevel()).color(0.8F, 0.8F, 1F, 0.5F).uv(0.7F, 0.1F).endVertex();
            buf.vertex(offset, (float)guiLeft + 15,  (float)guiTop + 10,  this.getGuiZLevel()).color(0.8F, 0.8F, 1F, 0.5F).uv(0.3F, 0.1F).endVertex();
        });

        RenderSystem.disableBlend();
    }

    @Override
    protected boolean shouldRightClickCloseScreen(double mouseX, double mouseY) {
        return true;
    }

    @Override
    public void onClose() {
        Minecraft.getInstance().setScreen(origin);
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

        if (rectBack != null && rectBack.contains(mouseX, mouseY)) {
            Minecraft.getInstance().setScreen(origin);
            return true;
        }
        if (rectPrev != null && rectPrev.contains(mouseX, mouseY)) {
            if (doublePageID >= 1) {
                this.doublePageID--;
            }
            SoundHelper.playSoundClient(SoundsAS.GUI_JOURNAL_PAGE.getSoundEvent(), 1F, 1F);
            return true;
        }
        if (rectNext != null && rectNext.contains(mouseX, mouseY)) {
            if (doublePageID <= doublePages - 1) {
                this.doublePageID++;
            }
            SoundHelper.playSoundClient(SoundsAS.GUI_JOURNAL_PAGE.getSoundEvent(), 1F, 1F);
            return true;
        }
        if (doublePageID != 0 && lastFramePage != null) {
            if (lastFramePage.propagateMouseClick(mouseX, mouseY)) {
                return true;
            }
        }
        return false;
    }

}
