/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.network.play.client;

import hellfirepvp.astralsorcery.common.data.research.PlayerProgress;
import hellfirepvp.astralsorcery.common.data.research.ResearchHelper;
import hellfirepvp.astralsorcery.common.network.base.ASPacket;
import hellfirepvp.astralsorcery.common.perk.AbstractPerk;
import hellfirepvp.astralsorcery.common.perk.PerkTree;
import hellfirepvp.astralsorcery.common.perk.node.socket.GemSocketItem;
import hellfirepvp.astralsorcery.common.perk.node.socket.GemSocketPerk;
import hellfirepvp.astralsorcery.common.util.data.ByteBufUtils;
import hellfirepvp.astralsorcery.common.util.item.ItemUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fml.LogicalSide;

import javax.annotation.Nonnull;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PktPerkGemModification
 * Created by HellFirePvP
 * Date: 02.06.2019 / 13:55
 */
public class PktPerkGemModification extends ASPacket<PktPerkGemModification> {

    private int action = 0;

    private ResourceLocation perkKey = null;
    private int slotId = -1;

    public PktPerkGemModification() {}

    public static PktPerkGemModification insertItem(AbstractPerk perk, int slotId) {
        PktPerkGemModification pkt = new PktPerkGemModification();
        pkt.action = 0;
        pkt.perkKey = perk.getRegistryName();
        pkt.slotId = slotId;
        return pkt;
    }

    public static PktPerkGemModification dropItem(AbstractPerk perk) {
        PktPerkGemModification pkt = new PktPerkGemModification();
        pkt.action = 1;
        pkt.perkKey = perk.getRegistryName();
        return pkt;
    }

    @Nonnull
    @Override
    public Encoder<PktPerkGemModification> encoder() {
        return (packet, buffer) -> {
            buffer.writeInt(packet.action);
            ByteBufUtils.writeOptional(buffer, packet.perkKey, ByteBufUtils::writeResourceLocation);
            buffer.writeInt(packet.slotId);
        };
    }

    @Nonnull
    @Override
    public Decoder<PktPerkGemModification> decoder() {
        return buffer -> {

            PktPerkGemModification pkt = new PktPerkGemModification();

            pkt.action = buffer.readInt();
            pkt.perkKey = ByteBufUtils.readOptional(buffer, ByteBufUtils::readResourceLocation);
            pkt.slotId = buffer.readInt();

            return pkt;
        };
    }

    @Nonnull
    @Override
    public Handler<PktPerkGemModification> handler() {
        return (packet, context, side) -> {

            context.enqueueWork(() -> {

                Player player = context.getSender();

                if (player == null) {
                    return;
                }

                if (packet.perkKey == null) {
                    return;
                }

                if (packet.action < 0 || packet.action > 1) {
                    return;
                }

                PerkTree.PERK_TREE.getPerk(side, packet.perkKey).ifPresent(perk -> {

                    if (!(perk instanceof GemSocketPerk socketPerk)) {
                        return;
                    }

                    switch (packet.action) {

                        case 0 -> tryInsertPerk(socketPerk, player, packet);

                        case 1 -> {
                            if (socketPerk.hasItem(player, LogicalSide.SERVER)) {
                                socketPerk.dropItemToPlayer(player);
                            }
                        }
                    }
                });
            });
        };
    }

    private void tryInsertPerk(
            GemSocketPerk socketPerk,
            Player player,
            PktPerkGemModification packet
    ) {

        if (packet.slotId < 0 || packet.slotId >= player.getInventory().getContainerSize()) {
            return;
        }

        PlayerProgress prog = ResearchHelper.getProgress(player, LogicalSide.SERVER);

        if (!prog.isValid()) {
            return;
        }

        ItemStack stack = player.getInventory().getItem(packet.slotId);

        if (stack.isEmpty()) {
            return;
        }

        ItemStack toInsert = ItemUtils.copyStackWithSize(stack, 1);

        if (toInsert.isEmpty()) {
            return;
        }

        if (!(toInsert.getItem() instanceof GemSocketItem socketItem)) {
            return;
        }

        if (socketItem.canBeInserted(
                toInsert,
                socketPerk,
                player,
                prog,
                LogicalSide.SERVER
        ) &&
                !socketPerk.hasItem(player, LogicalSide.SERVER) &&
                socketPerk.setContainedItem(player, LogicalSide.SERVER, toInsert)) {

            player.getInventory().setItem(
                    packet.slotId,
                    ItemUtils.copyStackWithSize(stack, stack.getCount() - 1)
            );
        }
    }
}