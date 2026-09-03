package hellfirepvp.astralsorcery.common.fluid;

import hellfirepvp.astralsorcery.AstralSorcery;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.fluids.FluidType;
import java.util.function.Consumer;

public class LiquidStarlightType extends FluidType {
    public LiquidStarlightType(Properties properties) {
        super(properties);
    }

    @Override
    public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
        consumer.accept(new IClientFluidTypeExtensions() {
            @Override
            public ResourceLocation getStillTexture() {
                return new ResourceLocation("astralsorcery", "block/liquid_starlight_still");
            }
            @Override
            public ResourceLocation getFlowingTexture() {
                return new ResourceLocation("astralsorcery", "block/liquid_starlight_flowing");
            }
        });
    }
}
