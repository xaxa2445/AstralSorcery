/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.network.play.client;

import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import hellfirepvp.astralsorcery.common.data.research.PlayerProgress;
import hellfirepvp.astralsorcery.common.data.research.ResearchHelper;
import hellfirepvp.astralsorcery.common.data.research.ResearchManager;
import hellfirepvp.astralsorcery.common.lib.RegistriesAS;
import hellfirepvp.astralsorcery.common.network.base.ASPacket;
import hellfirepvp.astralsorcery.common.util.data.ByteBufUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.registries.ForgeRegistries;

import javax.annotation.Nonnull;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PktDiscoverConstellation
 * Created by HellFirePvP
 * Date: 02.06.2019 / 13:40
 */
public class PktDiscoverConstellation extends ASPacket<PktDiscoverConstellation> {

    private IConstellation constellation;

    public PktDiscoverConstellation() {}

    public PktDiscoverConstellation(IConstellation constellation) {
        this.constellation = constellation;
    }

    @Nonnull
    @Override
    public Encoder<PktDiscoverConstellation> encoder() {
        return (packet, buffer) -> {
            // Escribe directamente el nombre de la constelación.
            // No necesitamos escribir el nombre del registro, ¡ya sabemos que es una constelación!
            buffer.writeResourceLocation(packet.constellation.getRegistryName());
        };
    }

    @Nonnull
    @Override
    public Decoder<PktDiscoverConstellation> decoder() {
        return buffer -> {
            ResourceLocation id = buffer.readResourceLocation();
            // Acceso directo y seguro al registro de constelaciones
            IConstellation cst = RegistriesAS.REGISTRY_CONSTELLATIONS.getValue(id);
            return new PktDiscoverConstellation(cst);
        };
    }

    @Nonnull
    @Override
    public Handler<PktDiscoverConstellation> handler() {
        return (packet, context, side) -> {
            System.out.println("DEBUG: Paquete de descubrimiento recibido para: " + packet.constellation);
            context.enqueueWork(() -> {
                // Esta estructura es la forma nativa de Astral Sorcery
                if (side == LogicalSide.SERVER) {
                    Player player = context.getSender();
                    if (player == null) return;

                    PlayerProgress prog = ResearchHelper.getProgress(player, LogicalSide.SERVER);

                    if (prog.isValid() &&
                            packet.constellation.canDiscover(player, prog) &&
                            ResearchManager.discoverConstellation(packet.constellation, player)) {

                        // Aquí llamamos al método que notifica al jugador
                        ResearchHelper.sendConstellationDiscoveryMessage(player.createCommandSourceStack() ,packet.constellation);

                        System.out.println("DEBUG: Procesando descubrimiento en el servidor...");
                    }
                }
            });
        };
    }
}
