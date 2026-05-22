package hellfirepvp.astralsorcery.mixin;

import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

// Usamos el nombre completo porque la clase no es pública
@Mixin(targets = "net.minecraft.world.item.ServerItemCooldowns")
public abstract class MixinServerItemCooldowns {

    @Shadow(remap = false) // Asegúrate de verificar si necesitas remap=false o true
    private ServerPlayer player;
    public ServerPlayer astral$getPlayer() {
        return this.player;
    }
}
