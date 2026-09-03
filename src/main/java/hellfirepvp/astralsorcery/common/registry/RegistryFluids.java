/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.fluid.BlockLiquidStarlight;
import hellfirepvp.astralsorcery.common.fluid.FluidLiquidStarlight;
import hellfirepvp.astralsorcery.common.fluid.ASFluidTypes;
import hellfirepvp.astralsorcery.common.fluid.ItemLiquidStarlightBucket;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.lib.ItemsAS;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryFluids
 * Created by HellFirePvP
 * Date: 20.09.2019 / 21:53
 */
public class RegistryFluids {

    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(ForgeRegistries.FLUIDS, AstralSorcery.MODID);

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, AstralSorcery.MODID);

    // 1. Fuente y Fluyendo del fluido
    public static final RegistryObject<FlowingFluid> LIQUID_STARLIGHT_SOURCE = FLUIDS.register("liquid_starlight",
            () -> new FluidLiquidStarlight.Source(RegistryFluids.PROPERTIES));

    public static final RegistryObject<FlowingFluid> LIQUID_STARLIGHT_FLOWING = FLUIDS.register("liquid_starlight_flowing",
            () -> new FluidLiquidStarlight.Flowing(RegistryFluids.PROPERTIES));

    public static final RegistryObject<BlockLiquidStarlight> BLOCK_LIQUID_STARLIGHT = BLOCKS.register("liquid_starlight",
            () -> new BlockLiquidStarlight(LIQUID_STARLIGHT_SOURCE));

    // 3. Propiedades del fluido conectadas a ItemsAS.BUCKET_LIQUID_STARLIGHT (que ya está registrado en ItemsAS)
    public static final ForgeFlowingFluid.Properties PROPERTIES = new ForgeFlowingFluid.Properties(
            ASFluidTypes.LIQUID_STARLIGHT_TYPE,
            LIQUID_STARLIGHT_SOURCE,
            LIQUID_STARLIGHT_FLOWING
    )
            .bucket(ItemsAS.BUCKET_LIQUID_STARLIGHT)
            .block(BLOCK_LIQUID_STARLIGHT)
            .slopeFindDistance(4)
            .levelDecreasePerBlock(1);

    public static void registerFluids() {
        BlocksAS.FLUID_LIQUID_STARLIGHT = BLOCK_LIQUID_STARLIGHT;
    }

    public static void register(IEventBus bus) {
        ASFluidTypes.register(bus);
        FLUIDS.register(bus);
        BLOCKS.register(bus);
    }
}