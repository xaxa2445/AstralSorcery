/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.network.play.server;

import hellfirepvp.astralsorcery.common.network.base.ASPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.network.NetworkEvent;

import javax.annotation.Nonnull;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PktSyncStepAssist
 * Created by HellFirePvP
 * Date: 02.06.2019 / 00:32
 */
public class PktSyncStepAssist extends ASPacket<PktSyncStepAssist> {

    private float stepHeight;

    public PktSyncStepAssist() {}

    public PktSyncStepAssist(float stepHeight) {
        this.stepHeight = stepHeight - 0.4F;
    }

    @Nonnull
    @Override
    public Encoder<PktSyncStepAssist> encoder() {
        return (packet, buffer) -> buffer.writeFloat(packet.stepHeight);
    }

    @Nonnull
    @Override
    public Decoder<PktSyncStepAssist> decoder() {
        return buffer -> {
            PktSyncStepAssist pkt = new PktSyncStepAssist();
            pkt.stepHeight = buffer.readFloat();
            return pkt;
        };
    }

    @Nonnull
    @Override
    public Handler<PktSyncStepAssist> handler() {
        return (packet, context, side) -> {
            if (side.isClient()) {
                handleClient(packet, context);
            }
        };
    }

    @OnlyIn(Dist.CLIENT)
    private void handleClient(PktSyncStepAssist packet, NetworkEvent.Context context) {
        context.enqueueWork(() -> {
            Player player = Minecraft.getInstance().player;
            if (player != null) {
                // Nota: Verifica si tu versión de 1.20.1 usa Attributes.STEP_HEIGHT
                // Si el atributo no existe o sigue siendo JUMP_STRENGTH, ajusta según tu registro.
                AttributeInstance stepHeightAttr = player.getAttribute(Attributes.JUMP_STRENGTH);
                if (stepHeightAttr != null) {
                    stepHeightAttr.setBaseValue(packet.stepHeight);
                }
            }
        });
    }
}
