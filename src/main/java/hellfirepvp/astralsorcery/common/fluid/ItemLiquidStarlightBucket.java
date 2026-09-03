package hellfirepvp.astralsorcery.common.fluid;

import net.minecraft.world.item.BucketItem;
import net.minecraft.world.level.material.Fluid;

import java.util.function.Supplier;

public class ItemLiquidStarlightBucket extends BucketItem {

    public ItemLiquidStarlightBucket(Supplier<? extends Fluid> fluidSupplier, Properties properties) {
        super(fluidSupplier, properties);
    }
}
