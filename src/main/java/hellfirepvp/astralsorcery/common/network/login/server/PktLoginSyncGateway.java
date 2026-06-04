/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.network.login.server;

import hellfirepvp.astralsorcery.common.auxiliary.gateway.CelestialGatewayHandler;
import hellfirepvp.astralsorcery.common.data.world.GatewayCache;
import hellfirepvp.astralsorcery.common.network.base.ASPacket;
import hellfirepvp.astralsorcery.common.util.data.ByteBufUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.network.NetworkEvent;

import javax.annotation.Nonnull;
import java.util.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PktLoginSyncGateway
 * Created by HellFirePvP
 * Date: 24.08.2019 / 00:17
 */
public class PktLoginSyncGateway extends ASPacket<PktLoginSyncGateway> {

    private Map<ResourceKey<Level>, Collection<GatewayCache.GatewayNode>> positions = new HashMap<>();

    public PktLoginSyncGateway() {}

    public static PktLoginSyncGateway create() {

        PktLoginSyncGateway pkt = new PktLoginSyncGateway();

        pkt.positions = new HashMap<>(
                CelestialGatewayHandler.INSTANCE.getGatewayCache(LogicalSide.SERVER)
        );

        return pkt;
    }

    @Nonnull
    @Override
    public Encoder<PktLoginSyncGateway> encoder() {

        return (packet, buffer) -> {

            buffer.writeInt(packet.positions.size());

            for (Map.Entry<ResourceKey<Level>, Collection<GatewayCache.GatewayNode>> entry
                    : packet.positions.entrySet()) {

                ByteBufUtils.writeVanillaRegistryEntry(buffer, entry.getKey());

                ByteBufUtils.writeCollection(
                        buffer,
                        entry.getValue(),
                        (buf, node) -> node.write(buf)
                );
            }
        };
    }

    @Nonnull
    @Override
    public Decoder<PktLoginSyncGateway> decoder() {

        return buffer -> {

            PktLoginSyncGateway pkt = new PktLoginSyncGateway();

            int dimSize = buffer.readInt();

            for (int i = 0; i < dimSize; i++) {

                ResourceKey<Level> dim =
                        ByteBufUtils.readVanillaRegistryEntry(buffer);

                pkt.positions.put(
                        dim,
                        ByteBufUtils.readList(buffer, GatewayCache.GatewayNode::read)
                );
            }

            return pkt;
        };
    }

    @Nonnull
    @Override
    public Handler<PktLoginSyncGateway> handler() {

        return new Handler<PktLoginSyncGateway>() {

            @Override
            @OnlyIn(Dist.CLIENT)
            public void handleClient(PktLoginSyncGateway packet,
                                     NetworkEvent.Context context) {

                context.enqueueWork(() -> {

                    CelestialGatewayHandler.INSTANCE
                            .updateClientCache(packet.positions);

                });
            }

            @Override
            public void handle(PktLoginSyncGateway packet,
                               NetworkEvent.Context context,
                               LogicalSide side) {}
        };
    }
}