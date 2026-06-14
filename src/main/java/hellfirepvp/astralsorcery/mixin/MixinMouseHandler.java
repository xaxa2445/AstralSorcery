package hellfirepvp.astralsorcery.mixin;

import hellfirepvp.astralsorcery.client.screen.base.ConstellationDiscoveryScreen;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public class MixinMouseHandler {

    @Inject(method = "releaseMouse", at = @At("HEAD"), cancellable = true)
    private void onReleaseMouse(CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();

        // El Mixin SOLO actúa si la pantalla actual extiende de tu clase base
        if (mc.screen instanceof ConstellationDiscoveryScreen<?> screen) {

            // Evaluamos si el telescopio/interfaz requiere rotar y NO tiene Shift presionado
            if (screen.isMouseRotatingGui() && !screen.hasShiftDown()) {
                ci.cancel(); // Cancelamos ÚNICAMENTE para tu pantalla en este estado
            }
        }
    }
}
