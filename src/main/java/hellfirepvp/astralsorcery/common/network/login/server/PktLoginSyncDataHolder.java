/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.network.login.server;

import hellfirepvp.astralsorcery.common.data.sync.SyncDataHolder;
import hellfirepvp.astralsorcery.common.data.sync.SyncDataRegistry;
import hellfirepvp.astralsorcery.common.data.sync.base.AbstractData;
import hellfirepvp.astralsorcery.common.data.sync.base.ClientData;
import hellfirepvp.astralsorcery.common.data.sync.base.ClientDataReader;
import hellfirepvp.astralsorcery.common.network.base.ASPacket;
import hellfirepvp.astralsorcery.common.util.data.ByteBufUtils;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.network.NetworkEvent;

import javax.annotation.Nonnull;
import java.util.HashMap;
import java.util.Map;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PktLoginSyncDataHolder
 * Created by HellFirePvP
 * Date: 23.08.2019 / 21:43
 */
public class PktLoginSyncDataHolder extends ASPacket<PktLoginSyncDataHolder> {

    private final Map<ResourceLocation, CompoundTag> syncData = new HashMap<>();

    public PktLoginSyncDataHolder() {}

    public static PktLoginSyncDataHolder create() {

        PktLoginSyncDataHolder pkt = new PktLoginSyncDataHolder();

        for (ResourceLocation key : SyncDataRegistry.getKnownKeys()) {

            SyncDataHolder.executeServer(key, AbstractData.class, data -> {

                CompoundTag nbt = new CompoundTag();

                data.writeAllDataToPacket(nbt);

                pkt.syncData.put(key, nbt);
            });
        }

        return pkt;
    }

    @Nonnull
    @Override
    public Encoder<PktLoginSyncDataHolder> encoder() {

        return (packet, buffer) -> {

            buffer.writeInt(packet.syncData.size());

            for (Map.Entry<ResourceLocation, CompoundTag> entry : packet.syncData.entrySet()) {

                ByteBufUtils.writeResourceLocation(buffer, entry.getKey());

                ByteBufUtils.writeNBTTag(buffer, entry.getValue());
            }
        };
    }

    @Nonnull
    @Override
    public Decoder<PktLoginSyncDataHolder> decoder() {

        return buffer -> {

            PktLoginSyncDataHolder pkt = new PktLoginSyncDataHolder();

            int size = buffer.readInt();

            for (int i = 0; i < size; i++) {

                ResourceLocation key = ByteBufUtils.readResourceLocation(buffer);

                CompoundTag tag = ByteBufUtils.readNBTTag(buffer);

                pkt.syncData.put(key, tag);
            }

            return pkt;
        };
    }

    @Nonnull
    @Override
    public Handler<PktLoginSyncDataHolder> handler() {

        return new Handler<PktLoginSyncDataHolder>() {

            @Override
            @OnlyIn(Dist.CLIENT)
            public void handleClient(PktLoginSyncDataHolder packet, NetworkEvent.Context context) {

                context.enqueueWork(() -> {

                    for (Map.Entry<ResourceLocation, CompoundTag> entry : packet.syncData.entrySet()) {

                        ClientDataReader reader = SyncDataHolder.getReader(entry.getKey());

                        if (reader != null) {

                            SyncDataHolder.executeClient(
                                    entry.getKey(),
                                    ClientData.class,
                                    data -> reader.readFromIncomingFullSync(data, entry.getValue())
                            );
                        }
                    }
                });
            }

            @Override
            public void handle(PktLoginSyncDataHolder packet,
                               NetworkEvent.Context context,
                               LogicalSide side) {}
        };
    }
}
