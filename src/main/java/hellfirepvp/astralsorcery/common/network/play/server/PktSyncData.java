/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.network.play.server;

import hellfirepvp.astralsorcery.common.data.sync.SyncDataHolder;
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
 * Class: PktSyncData
 * Created by HellFirePvP
 * Date: 02.06.2019 / 00:21
 */
public class PktSyncData extends ASPacket<PktSyncData> {

    private Map<ResourceLocation, CompoundTag> diffData = new HashMap<>();

    public PktSyncData() {}

    public PktSyncData(Map<ResourceLocation, CompoundTag> dataToSend) {
        this.diffData = dataToSend;
    }

    @Nonnull
    @Override
    public Encoder<PktSyncData> encoder() {
        return (packet, buffer) -> {
            buffer.writeInt(packet.diffData.size());
            for (Map.Entry<ResourceLocation, CompoundTag> entry : packet.diffData.entrySet()) {
                ByteBufUtils.writeResourceLocation(buffer, entry.getKey());
                ByteBufUtils.writeNBTTag(buffer, entry.getValue());
            }
        };
    }

    @Nonnull
    @Override
    public Decoder<PktSyncData> decoder() {
        return buffer -> {
            PktSyncData pktData = new PktSyncData();
            int size = buffer.readInt();
            for (int i = 0; i < size; i++) {
                ResourceLocation key = ByteBufUtils.readResourceLocation(buffer);
                CompoundTag tag = ByteBufUtils.readNBTTag(buffer);
                pktData.diffData.put(key, tag);
            }
            return pktData;
        };
    }

    @Nonnull
    @Override
    public Handler<PktSyncData> handler() {
        return (packet, context, side) -> {
            if (side.isClient()) {
                handleClient(packet, context);
            }
        };
    }

    @OnlyIn(Dist.CLIENT)
    private void handleClient(PktSyncData packet, NetworkEvent.Context context) {
        context.enqueueWork(() -> {
            for (Map.Entry<ResourceLocation, CompoundTag> entry : packet.diffData.entrySet()) {
                ClientDataReader reader = SyncDataHolder.getReader(entry.getKey());
                if (reader != null) {
                    SyncDataHolder.executeClient(entry.getKey(), ClientData.class,
                            data -> reader.readFromIncomingDiff(data, entry.getValue()));
                }
            }
        });
    }
}