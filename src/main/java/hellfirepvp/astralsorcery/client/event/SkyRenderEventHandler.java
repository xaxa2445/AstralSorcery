/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.event;

import hellfirepvp.astralsorcery.client.data.config.entry.RenderingConfig;
import hellfirepvp.astralsorcery.client.sky.ChainingSkyRenderer;
import hellfirepvp.astralsorcery.common.constellation.SkyHandler;
import hellfirepvp.astralsorcery.common.constellation.world.WorldContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.fml.LogicalSide;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: SkyRenderEventHandler
 * Created by HellFirePvP
 * Date: 12.01.2020 / 22:16
 */
public class SkyRenderEventHandler {

    private static ChainingSkyRenderer astralSkyRenderer;

    public static void onRender(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_SKY) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        ClientLevel world = mc.level;
        if (world != null) {
            DimensionSpecialEffects effects = world.effects();

            if (effects.skyType() == DimensionSpecialEffects.SkyType.NORMAL) {
                String strDimKey = world.dimension().location().toString();

                // --- APLICAR PARCHE DE SEGURIDAD AQUÍ TAMBIÉN ---
                try {
                    if (RenderingConfig.CONFIG.dimensionsWithSkyRendering.get().contains(strDimKey)) {
                        if (astralSkyRenderer == null) {
                            astralSkyRenderer = new ChainingSkyRenderer(effects);
                        }

                        astralSkyRenderer.render(
                                mc.levelRenderer,
                                event.getPoseStack(),
                                event.getPartialTick(),
                                world,
                                mc
                        );
                    }
                } catch (IllegalStateException e) {
                    // Si la configuración aún no está cargada, omitimos este frame de renderizado
                    // para evitar el crash de acceso temprano.
                }
            }
        }
    }

    public static void onFog(ViewportEvent.ComputeFogColor event) {
        ClientLevel world = Minecraft.getInstance().level;
        if (world != null) {
            String strDimKey = world.dimension().location().toString();
            DimensionSpecialEffects effects = world.effects();

            if (effects.skyType() == DimensionSpecialEffects.SkyType.NORMAL) {
                // --- PARCHE DE SEGURIDAD ---
                try {
                    boolean hasSkyRendering = RenderingConfig.CONFIG.dimensionsWithSkyRendering.get().contains(strDimKey);
                    boolean onlyConstellations = RenderingConfig.CONFIG.dimensionsWithOnlyConstellationRendering.get().contains(strDimKey);

                    if (hasSkyRendering && !onlyConstellations) {
                        WorldContext ctx = SkyHandler.getContext(world, LogicalSide.CLIENT);

                        if (ctx != null && ctx.getCelestialEventHandler().getSolarEclipse().isActiveNow()) {
                            float perc = ctx.getCelestialEventHandler().getSolarEclipsePercent();
                            perc = 0.05F + (perc * 0.95F);

                            event.setRed(event.getRed() * perc);
                            event.setGreen(event.getGreen() * perc);
                            event.setBlue(event.getBlue() * perc);
                        }
                    }
                } catch (IllegalStateException e) {
                    // Si la configuración no está lista, simplemente no aplicamos efectos personalizados esta vez.
                    // Esto permite que el renderizado de niebla por defecto de Minecraft continúe sin crashear.
                }
            }
        }
    }

}
