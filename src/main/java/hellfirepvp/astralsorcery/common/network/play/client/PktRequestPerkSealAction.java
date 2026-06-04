/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.network.play.client;

import hellfirepvp.astralsorcery.client.screen.journal.ScreenJournalPerkTree;
import hellfirepvp.astralsorcery.common.data.research.ResearchManager;
import hellfirepvp.astralsorcery.common.item.useables.ItemPerkSeal;
import hellfirepvp.astralsorcery.common.network.base.ASPacket;
import hellfirepvp.astralsorcery.common.perk.AbstractPerk;
import hellfirepvp.astralsorcery.common.perk.PerkTree;
import hellfirepvp.astralsorcery.common.util.data.ByteBufUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkEvent;

import javax.annotation.Nonnull;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PktRequestPerkSealAction
 * Created by HellFirePvP
 * Date: 02.06.2019 / 14:05
 */
public class PktRequestPerkSealAction extends ASPacket<PktRequestPerkSealAction> {

    private ResourceLocation perkKey;
    private boolean doSealing;

    public PktRequestPerkSealAction() {}

    public PktRequestPerkSealAction(AbstractPerk perk, boolean seal) {
        this.perkKey = perk.getRegistryName();
        this.doSealing = seal;
    }

    @Nonnull
    @Override
    public Encoder<PktRequestPerkSealAction> encoder() {
        return (packet, buffer) -> {
            ByteBufUtils.writeResourceLocation(buffer, packet.perkKey);
            buffer.writeBoolean(packet.doSealing);
        };
    }

    @Nonnull
    @Override
    public Decoder<PktRequestPerkSealAction> decoder() {
        return buffer -> {
            PktRequestPerkSealAction pkt = new PktRequestPerkSealAction();

            pkt.perkKey = ByteBufUtils.readResourceLocation(buffer);
            pkt.doSealing = buffer.readBoolean();

            return pkt;
        };
    }

    @Nonnull
    @Override
    public Handler<PktRequestPerkSealAction> handler() {
        return (packet, context, side) -> {
            context.enqueueWork(() -> {
                if (packet.perkKey == null) {
                    return;
                }
                if (side.isClient()) {
                    Minecraft mc = Minecraft.getInstance();
                    Screen current = mc.screen;
                    if (current instanceof ScreenJournalPerkTree screen) {
                        PerkTree.PERK_TREE.getPerk(side, packet.perkKey).ifPresent(perk -> {
                            mc.execute(() -> {
                                if (packet.doSealing) {
                                    screen.playSealApplyAnimation(perk);
                                } else {
                                    screen.playSealBreakAnimation(perk);
                                }
                            });
                        });
                    }
                    return;
                }
                Player player = context.getSender();
                if (player == null) {
                    return;
                }
                PerkTree.PERK_TREE.getPerk(side, packet.perkKey).ifPresent(perk -> {
                    if (packet.doSealing) {
                        if (ItemPerkSeal.useSeal(player, true) &&
                                ResearchManager.applyPerkSeal(player, perk)) {
                            if (!ItemPerkSeal.useSeal(player, false)) {
                                ResearchManager.breakPerkSeal(player, perk);
                            } else {
                                packet.replyWith(
                                        new PktRequestPerkSealAction(perk, true),
                                        context
                                );
                            }
                        }
                    } else {
                        if (ResearchManager.breakPerkSeal(player, perk)) {
                            packet.replyWith(
                                    new PktRequestPerkSealAction(perk, false),
                                    context
                            );
                        }
                    }
                });
            });
        };
    }
}