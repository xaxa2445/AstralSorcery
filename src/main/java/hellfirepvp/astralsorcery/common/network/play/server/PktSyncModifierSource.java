/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.network.play.server;

import hellfirepvp.astralsorcery.common.network.base.ASPacket;
import hellfirepvp.astralsorcery.common.perk.PerkEffectHelper;
import hellfirepvp.astralsorcery.common.perk.source.ModifierSource;
import hellfirepvp.astralsorcery.common.util.data.ByteBufUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.network.NetworkEvent;

import javax.annotation.Nonnull;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PktSyncModifierSource
 * Created by HellFirePvP
 * Date: 01.04.2020 / 21:45
 */
public class PktSyncModifierSource extends ASPacket<PktSyncModifierSource> {

    private ModifierSource source, newSource;
    private ActionType actionType;

    public PktSyncModifierSource() {}

    private PktSyncModifierSource(ModifierSource source, ModifierSource newSource, ActionType actionType) {
        this.source = source;
        this.newSource = newSource;
        this.actionType = actionType;
    }

    public static PktSyncModifierSource add(ModifierSource source) {
        return new PktSyncModifierSource(source, null, ActionType.ADD);
    }

    public static PktSyncModifierSource remove(ModifierSource source) {
        return new PktSyncModifierSource(source, null, ActionType.REMOVE);
    }

    public static PktSyncModifierSource update(ModifierSource existing, ModifierSource newSource) {
        return new PktSyncModifierSource(existing, newSource, ActionType.UPDATE);
    }

    @Nonnull
    @Override
    public Encoder<PktSyncModifierSource> encoder() {
        return (packet, buffer) -> {
            ByteBufUtils.writeOptional(buffer, packet.source, ByteBufUtils::writeModifierSource);
            ByteBufUtils.writeOptional(buffer, packet.newSource, ByteBufUtils::writeModifierSource);
            ByteBufUtils.writeEnumValue(buffer, packet.actionType);
        };
    }

    @Nonnull
    @Override
    public Decoder<PktSyncModifierSource> decoder() {
        return buffer -> {
            PktSyncModifierSource pkt = new PktSyncModifierSource();

            pkt.source = ByteBufUtils.readOptional(buffer, ByteBufUtils::readModifierSource);
            pkt.newSource = ByteBufUtils.readOptional(buffer, ByteBufUtils::readModifierSource);
            pkt.actionType = ByteBufUtils.readEnumValue(buffer, PktSyncModifierSource.ActionType.class);
            return pkt;
        };
    }

    @Nonnull
    @Override
    public Handler<PktSyncModifierSource> handler() {
        return (packet, context, side) -> {
            if (side.isClient()) {
                handleClient(packet, context);
            }
        };
    }

    @OnlyIn(Dist.CLIENT)
    private void handleClient(PktSyncModifierSource packet, NetworkEvent.Context context) {
        context.enqueueWork(() -> {
            Player player = Minecraft.getInstance().player;
            if (player != null) {
                switch (packet.actionType) {
                    case UPDATE -> PerkEffectHelper.updateSource(player, LogicalSide.CLIENT, packet.source, packet.newSource);
                    case ADD -> PerkEffectHelper.modifySource(player, LogicalSide.CLIENT, packet.source, PerkEffectHelper.Action.ADD);
                    case REMOVE -> PerkEffectHelper.modifySource(player, LogicalSide.CLIENT, packet.source, PerkEffectHelper.Action.REMOVE);
                }
            }
        });
    }

    private static enum ActionType {

        ADD,
        REMOVE,
        UPDATE;

    }
}
