/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.network.play.client;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.data.world.GatewayCache;
import hellfirepvp.astralsorcery.common.lib.DataAS;
import hellfirepvp.astralsorcery.common.network.base.ASPacket;
import hellfirepvp.astralsorcery.common.tile.TileCelestialGateway;
import hellfirepvp.astralsorcery.common.util.MiscUtils;
import hellfirepvp.astralsorcery.common.util.data.ByteBufUtils;
import hellfirepvp.astralsorcery.common.util.data.Vector3;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.server.ServerLifecycleHooks;

import javax.annotation.Nonnull;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PktRequestTeleport
 * Created by HellFirePvP
 * Date: 02.06.2019 / 14:53
 */
public class PktRequestTeleport extends ASPacket<PktRequestTeleport> {

    private ResourceKey<Level> dim;
    private BlockPos pos;

    public PktRequestTeleport() {}

    public PktRequestTeleport(ResourceKey<Level> dim, BlockPos pos) {
        this.dim = dim;
        this.pos = pos;
    }

    @Nonnull
    @Override
    public Encoder<PktRequestTeleport> encoder() {
        return (packet, buffer) -> {
            ByteBufUtils.writeVanillaRegistryEntry(buffer, packet.dim);
            ByteBufUtils.writePos(buffer, packet.pos);
        };
    }

    @Nonnull
    @Override
    public Decoder<PktRequestTeleport> decoder() {
        return buffer -> {

            PktRequestTeleport pkt = new PktRequestTeleport();

            pkt.dim = ByteBufUtils.readVanillaRegistryEntry(buffer);
            pkt.pos = ByteBufUtils.readPos(buffer);

            return pkt;
        };
    }

    @Nonnull
    @Override
    public Handler<PktRequestTeleport> handler() {
        return (packet, context, side) -> {
            if (!side.isServer()) {
                return;
            }
            context.enqueueWork(() -> {
                Player player = context.getSender();
                if (player == null || packet.dim == null || packet.pos == null) {
                    return;
                }
                TileCelestialGateway gate = MiscUtils.getTileAt(
                        player.level(),
                        Vector3.atEntityCorner(player).toBlockPos(),
                        TileCelestialGateway.class,
                        false
                );
                if (gate == null || !gate.hasMultiblock() || !gate.doesSeeSky()) {
                    return;
                }
                MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
                if (server == null) {
                    return;
                }
                Level destinationWorld = server.getLevel(packet.dim);
                if (destinationWorld == null) {
                    return;
                }
                GatewayCache.GatewayNode node = DataAS.DOMAIN_AS
                        .getData(destinationWorld, DataAS.KEY_GATEWAY_CACHE)
                        .getGatewayNode(packet.pos);
                if (node == null || !node.hasAccess(player)) {
                    return;
                }
                AstralSorcery.getProxy().scheduleDelayed(() ->
                        MiscUtils.transferEntityTo(
                                player,
                                destinationWorld.dimension(),
                                packet.pos
                        )
                );
            });
        };
    }
}