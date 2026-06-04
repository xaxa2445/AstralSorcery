/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.network.play.server;

import hellfirepvp.astralsorcery.client.util.MiscPlayEffect;
import hellfirepvp.astralsorcery.common.network.base.ASPacket;
import hellfirepvp.astralsorcery.common.util.data.ByteBufUtils;
import hellfirepvp.astralsorcery.common.util.data.Vector3;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.network.NetworkEvent;

import javax.annotation.Nonnull;
import java.util.ArrayList;
import java.util.List;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PktOreScan
 * Created by HellFirePvP
 * Date: 01.06.2019 / 23:55
 */
public class PktOreScan extends ASPacket<PktOreScan> {

    private List<BlockPos> positions = new ArrayList<>();

    public PktOreScan() {}

    public PktOreScan(List<BlockPos> positions) {
        this.positions = positions;
    }

    @Nonnull
    @Override
    public Encoder<PktOreScan> encoder() {
        return (packet, buffer) -> ByteBufUtils.writeCollection(buffer, packet.positions, ByteBufUtils::writePos);
    }

    @Nonnull
    @Override
    public Decoder<PktOreScan> decoder() {
        return buffer -> new PktOreScan(ByteBufUtils.readList(buffer, ByteBufUtils::readPos));
    }

    @Nonnull
    @Override
    public Handler<PktOreScan> handler() {
        return (packet, context, side) -> {
            if (side.isClient()) {
                handleClient(packet, context);
            }
        };
    }

    @OnlyIn(Dist.CLIENT)
    private void handleClient(PktOreScan packet, NetworkEvent.Context context) {
        context.enqueueWork(() -> {
            Minecraft mc = Minecraft.getInstance();
            Player player = mc.player;
            if (player == null || mc.level == null) {
                return;
            }

            for (BlockPos at : packet.positions) {
                Vector3 atPos = new Vector3(at).add(0.5, 0.5, 0.5);
                atPos.add(rand.nextFloat() - rand.nextFloat(), rand.nextFloat() - rand.nextFloat(), rand.nextFloat() - rand.nextFloat());

                BlockState state = mc.level.getBlockState(at);
                // Aquí mantienes tu lógica de efectos visuales
                MiscPlayEffect.playSingleBlockTumbleDepthEffect(atPos, state);
            }
        });
    }
}