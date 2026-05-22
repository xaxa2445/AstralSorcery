/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.registries.RegistryObject;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

import static hellfirepvp.astralsorcery.common.lib.BlocksAS.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryBlockRenderTypes
 * Created by HellFirePvP
 * Date: 10.06.2020 / 21:06
 */
public class RegistryBlockRenderTypes {

    private RegistryBlockRenderTypes() {}

    public static void init() {
        initBlocks();
        initFluids();
    }

    private static void initBlocks() {
        // En 1.20.1, la mayoría de los bloques sólidos NO necesitan registrarse.
        // Solo registraremos los que tienen transparencias (Cutout o Translucent).

        // Cutout (Flores, cristales que no mezclan colores)
        set(GLOW_FLOWER, RenderType.cutout());

        // Translucent (Cristales, luces, portales, efectos)
        set(AQUAMARINE_SAND_ORE, RenderType.translucent());
        set(ROCK_CRYSTAL_ORE,    RenderType.translucent());
        set(STARMETAL_ORE,       RenderType.translucent());

        set(SPECTRAL_RELAY,              RenderType.translucent());
        set(CELESTIAL_CRYSTAL_CLUSTER,   RenderType.translucent());
        set(GEM_CRYSTAL_CLUSTER,         RenderType.translucent());
        set(ROCK_COLLECTOR_CRYSTAL,      RenderType.translucent());
        set(CELESTIAL_COLLECTOR_CRYSTAL, RenderType.translucent());
        set(LENS,                        RenderType.translucent());
        set(PRISM,                       RenderType.translucent());
        set(RITUAL_LINK,                 RenderType.translucent());
        set(RITUAL_PEDESTAL,             RenderType.translucent());
        set(INFUSER,                     RenderType.translucent());
        set(ILLUMINATOR,                 RenderType.translucent());
        set(TREE_BEACON_COMPONENT,       RenderType.translucent());
        set(CELESTIAL_GATEWAY,           RenderType.translucent());
        set(FOUNTAIN_PRIME_LIQUID,       RenderType.translucent());
        set(FOUNTAIN_PRIME_VORTEX,       RenderType.translucent());
        set(FOUNTAIN_PRIME_ORE,          RenderType.translucent());

        set(FLARE_LIGHT,       RenderType.translucent());
        set(TRANSLUCENT_BLOCK, RenderType.translucent());
        set(VANISHING,         RenderType.translucent());
        set(STRUCTURAL,        RenderType.translucent());
    }

    private static void initFluids() {
        setFluid(RegistryFluids.LIQUID_STARLIGHT_SOURCE, RenderType.translucent());
        setFluid(RegistryFluids.LIQUID_STARLIGHT_FLOWING, RenderType.translucent());
    }

    @SuppressWarnings("removal")
    private static void set(Supplier<? extends Block> blockSupplier, RenderType type) {
        Block block = blockSupplier.get();
        if (block != null) {
            ItemBlockRenderTypes.setRenderLayer(block, type);
        }
    }

    private static void setFluid(Supplier<? extends Fluid> fluidSupplier, RenderType type) {
        Fluid fluid = fluidSupplier.get();
        if (fluid != null) {
            ItemBlockRenderTypes.setRenderLayer(fluid, type);
        }
    }
}