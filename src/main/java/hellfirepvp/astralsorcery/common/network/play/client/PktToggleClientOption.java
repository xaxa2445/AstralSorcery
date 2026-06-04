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
import hellfirepvp.astralsorcery.common.data.research.ResearchManager;
import hellfirepvp.astralsorcery.common.network.base.ASPacket;
import hellfirepvp.astralsorcery.common.util.data.ByteBufUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.network.NetworkEvent;

import javax.annotation.Nonnull;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PktToggleClientOption
 * Created by HellFirePvP
 * Date: 13.05.2020 / 19:25
 */
public class PktToggleClientOption extends ASPacket<PktToggleClientOption> {

    private Option option;

    public PktToggleClientOption() {}

    public PktToggleClientOption(Option option) {
        this.option = option;
    }

    @Nonnull
    @Override
    public Encoder<PktToggleClientOption> encoder() {
        return (pkt, buf) ->
                ByteBufUtils.writeEnumValue(buf, pkt.option);
    }

    @Nonnull
    @Override
    public Decoder<PktToggleClientOption> decoder() {
        return buf ->
                new PktToggleClientOption(
                        ByteBufUtils.readEnumValue(buf, Option.class)
                );
    }

    @Nonnull
    @Override
    public Handler<PktToggleClientOption> handler() {

        return (packet, context, side) -> {

            context.enqueueWork(() -> {

                ServerPlayer player = context.getSender();

                if (player == null) {
                    return;
                }

                switch (packet.option) {

                    case DISABLE_PERK_ABILITIES -> {

                        if (ResearchManager.togglePerkAbilities(player)) {

                            PlayerProgress prog =
                                    ResearchHelper.getProgressServer(player);

                            if (!prog.isValid()) {
                                return;
                            }

                            Component status;

                            if (prog.doPerkAbilities()) {

                                status = Component.translatable(
                                        "astralsorcery.progress.perk_abilities.enable"
                                ).withStyle(ChatFormatting.GREEN);

                            } else {

                                status = Component.translatable(
                                        "astralsorcery.progress.perk_abilities.disable"
                                ).withStyle(ChatFormatting.RED);
                            }

                            player.sendSystemMessage(
                                    Component.translatable(
                                            "astralsorcery.progress.perk_abilities",
                                            status
                                    ).withStyle(ChatFormatting.GRAY)
                            );
                        }
                    }
                }
            });
        };
    }

    public enum Option {

        DISABLE_PERK_ABILITIES

    }
}
