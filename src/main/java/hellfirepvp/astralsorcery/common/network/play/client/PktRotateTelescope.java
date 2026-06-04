/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.network.play.client;

import hellfirepvp.astralsorcery.client.screen.ScreenTelescope;
import hellfirepvp.astralsorcery.common.network.base.ASPacket;
import hellfirepvp.astralsorcery.common.tile.TileTelescope;
import hellfirepvp.astralsorcery.common.util.MiscUtils;
import hellfirepvp.astralsorcery.common.util.data.ByteBufUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.util.LogicalSidedProvider;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

import javax.annotation.Nonnull;
import java.util.Optional;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PktRotateTelescope
 * Created by HellFirePvP
 * Date: 02.06.2019 / 14:58
 */
public class PktRotateTelescope extends ASPacket<PktRotateTelescope> {

    private boolean isClockwise = false;
    private ResourceKey<Level> dim = null;
    private BlockPos pos = BlockPos.ZERO;

    public PktRotateTelescope() {}

    public PktRotateTelescope(boolean isClockwise, ResourceKey<Level> dim, BlockPos pos) {
        this.isClockwise = isClockwise;
        this.dim = dim;
        this.pos = pos;
    }

    @Nonnull
    @Override
    public Encoder<PktRotateTelescope> encoder() {
        return (packet, buffer) -> {
            buffer.writeBoolean(packet.isClockwise);
            ByteBufUtils.writeOptional(buffer, packet.dim, ByteBufUtils::writeVanillaRegistryEntry);
            ByteBufUtils.writePos(buffer, packet.pos);
        };
    }

    @Nonnull
    @Override
    public Decoder<PktRotateTelescope> decoder() {
        return buffer -> {

            PktRotateTelescope pkt = new PktRotateTelescope();

            pkt.isClockwise = buffer.readBoolean();
            pkt.dim = ByteBufUtils.readOptional(buffer, ByteBufUtils::readVanillaRegistryEntry);
            pkt.pos = ByteBufUtils.readPos(buffer);

            return pkt;
        };
    }

    @Nonnull
    @Override
    public Handler<PktRotateTelescope> handler() {

        return (packet, context, side) -> {

            context.enqueueWork(() -> {

                // CLIENT
                if (context.getDirection().getReceptionSide().isClient()) {

                    Level world = Minecraft.getInstance().level;

                    if (world != null) {

                        TileTelescope tt = MiscUtils.getTileAt(
                                world,
                                packet.pos,
                                TileTelescope.class,
                                false
                        );

                        if (tt != null) {
                            tt.setRotation(
                                    packet.isClockwise
                                            ? tt.getRotation().nextClockWise()
                                            : tt.getRotation().nextCounterClockWise()
                            );
                        }
                    }

                    if (Minecraft.getInstance().screen instanceof ScreenTelescope screen) {
                        screen.handleRotationChange(packet.isClockwise);
                    }

                    return;
                }

                // SERVER
                MinecraftServer server = ServerLifecycleHooks.getCurrentServer();

                if (server == null) {
                    return;
                }

                Level world = server.getLevel(packet.dim);

                if (world == null) {
                    return;
                }

                TileTelescope tt = MiscUtils.getTileAt(
                        world,
                        packet.pos,
                        TileTelescope.class,
                        false
                );

                if (tt != null) {

                    tt.setRotation(
                            packet.isClockwise
                                    ? tt.getRotation().nextClockWise()
                                    : tt.getRotation().nextCounterClockWise()
                    );

                    packet.replyWith(
                            new PktRotateTelescope(
                                    packet.isClockwise,
                                    packet.dim,
                                    packet.pos
                            ),
                            context
                    );
                }
            });
        };
    }
}