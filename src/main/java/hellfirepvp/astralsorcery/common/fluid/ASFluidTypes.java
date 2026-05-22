package hellfirepvp.astralsorcery.common.fluid;

import hellfirepvp.astralsorcery.AstralSorcery;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.common.SoundActions;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;
import net.minecraftforge.registries.RegistryObject;

public class ASFluidTypes {

    private static final ResourceKey<net.minecraft.core.Registry<FluidType>> FLUID_TYPE_REGISTRY_KEY =
            ResourceKey.createRegistryKey(new ResourceLocation("forge", "fluid_type"));

    // El objeto ahora se inicializa usando una referencia estática perezosa
    public static FluidType LIQUID_STARLIGHT_TYPE_INSTANCE;

    public static void register(IEventBus eventBus) {
        // Escuchamos el evento de registro oficial de Forge de manera segura
        eventBus.addListener(ASFluidTypes::onRegister);
    }

    private static void onRegister(RegisterEvent event) {
        if (event.getRegistryKey().equals(FLUID_TYPE_REGISTRY_KEY)) {
            // Usamos la clase LiquidStarlightType que creamos arriba
            FluidType fluidType = new LiquidStarlightType(FluidType.Properties.create()
                    .lightLevel(15)
                    .density(800)
                    .viscosity(1500)
                    .rarity(Rarity.UNCOMMON)
                    .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                    .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
            );

            LIQUID_STARLIGHT_TYPE_INSTANCE = fluidType;

            event.register(FLUID_TYPE_REGISTRY_KEY,
                    new ResourceLocation(AstralSorcery.MODID, "liquid_starlight"),
                    () -> LIQUID_STARLIGHT_TYPE_INSTANCE);
        }
    }
}