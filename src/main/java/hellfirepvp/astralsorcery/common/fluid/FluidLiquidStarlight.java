/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.fluid;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: FluidLiquidStarlight
 * Created by HellFirePvP
 * Date: 20.09.2019 / 21:32
 */
public abstract class FluidLiquidStarlight extends ForgeFlowingFluid {

    protected FluidLiquidStarlight(Properties properties) {
        super(properties);
    }

    public static class Flowing extends FluidLiquidStarlight {

        public Flowing(Properties properties) {
            super(properties);
            // CORRECCIÓN: Definición segura del estado inicial para 1.20.1
            this.registerDefaultState(this.stateDefinition.any().setValue(LEVEL, 7));
        }

        @Override
        protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
            super.createFluidStateDefinition(builder);
            builder.add(LEVEL);
        }

        @Override
        public int getAmount(FluidState state) {
            return state.getValue(LEVEL);
        }

        @Override
        public boolean isSource(FluidState state) {
            return false;
        }

        public static class Source extends FluidLiquidStarlight {

            public Source(Properties properties) {
                super(properties);
            }

            @Override
            public int getAmount(FluidState state) {
                return 8;
            }

            @Override
            public boolean isSource(FluidState state) {
                return true;
            }
        }

    }
}

