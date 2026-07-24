/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.mixin.client;

import hellfirepvp.astralsorcery.common.data.research.PlayerProgress;
import hellfirepvp.astralsorcery.common.data.research.ResearchHelper;
import hellfirepvp.astralsorcery.common.perk.node.key.KeyEntityReach;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraftforge.fml.LogicalSide;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: MixinGameRenderer
 * Created by HellFirePvP
 * Date: 01.01.2022 / 09:52
 */
@Mixin(GameRenderer.class)
public class MixinGameRenderer {

    /**
     * Modifica la variable local de distancia en el método pick.
     * En la 1.20.1, la primera variable de tipo double (ordinal = 0) almacena la
     * distancia base de alcance obtenida por los atributos del jugador.
     */
    @ModifyVariable(
            method = "pick(F)V",
            at = @At("STORE"), // Interceptamos cuando se guarda el valor inicial del alcance
            ordinal = 0 // Primera variable double modificada en el método
    )
    public double modifyPickDistance(double originalDistance) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) {
            return originalDistance;
        }

        PlayerProgress prog = ResearchHelper.getProgress(mc.player, LogicalSide.CLIENT);
        if (prog.isValid() && prog.getPerkData().hasPerkEffect(perk -> perk instanceof KeyEntityReach)) {
            // Forzamos el rango extendido a 64 bloques de distancia de forma limpia
            return 64.0D;
        }

        return originalDistance;
    }
}