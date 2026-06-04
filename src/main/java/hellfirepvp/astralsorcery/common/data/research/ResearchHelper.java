/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.data.research;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import hellfirepvp.astralsorcery.common.network.PacketChannel;
import hellfirepvp.astralsorcery.common.network.play.server.PktProgressionUpdate;
import hellfirepvp.astralsorcery.common.network.play.server.PktSyncKnowledge;
import hellfirepvp.astralsorcery.common.util.MiscUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.common.util.LogicalSidedProvider;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ResearchHelper
 * Created by HellFirePvP
 * Date: 21.04.2019 / 18:00
 */
public class ResearchHelper {

    private static PlayerProgress clientProgress = new PlayerProgressTestAccess();

    private static final Map<UUID, PlayerProgress> playerProgressServer = new HashMap<>();

    @Nonnull
    public static PlayerProgress getProgress(@Nullable Player player, LogicalSide side) {
        if (side.isClient()) {
            return getClientProgress();
        } else if (player instanceof ServerPlayer) {
            return getProgressServer((ServerPlayer) player);
        } else {
            return new PlayerProgressTestAccess();
        }
    }

    @Nonnull
    public static PlayerProgress getClientProgress() {
        return clientProgress;
    }

    @Nonnull
    public static PlayerProgress getProgressServer(ServerPlayer player) {
        if (MiscUtils.isPlayerFakeMP(player)) {
            return new PlayerProgressTestAccess();
        }
        return getProgress(player.getUUID());
    }

    @Nonnull
    public static PlayerProgress getProgress(UUID uuid) {
        PlayerProgress progress = playerProgressServer.get(uuid);
        if (progress == null) {
            loadPlayerKnowledge(uuid);
            progress = playerProgressServer.get(uuid);
        }
        if (progress == null) {
            progress = new PlayerProgress(); //WELL we already try recovering.. so wtf.
        }
        return progress;
    }

    @OnlyIn(Dist.CLIENT)
    public static void updateClientResearch(@Nullable PktSyncKnowledge pkt) {
        ResearchHelper.clientProgress = new PlayerProgress();
        if (pkt != null) {
            ResearchHelper.clientProgress.receive(pkt);
        }
    }

    public static void loadPlayerKnowledge(ServerPlayer p) {
        if (!MiscUtils.isPlayerFakeMP(p)) {
            loadPlayerKnowledge(p.getUUID());
        }
    }

    private static void loadPlayerKnowledge(UUID pUUID) {
        File playerFile = getPlayerFile(pUUID);

        // 1. Verificación preventiva: Si no existe, no intentamos cargar nada,
        // simplemente inicializamos el progreso vacío.
        if (!playerFile.exists()) {
            load_unsafeFromNBT(pUUID, null);
            return;
        }

        try {
            load_unsafe(pUUID, playerFile);
        } catch (Exception e) {
            // 2. Solo si el archivo existe pero da error al leerlo (corrupción),
            // procedemos con la lógica de recuperación del backup.
            AstralSorcery.log.warn("Archivo de progreso corrupto o ilegible: " + playerFile.getName());

            File backupFile = getPlayerBackupFile(pUUID);
            if (backupFile.exists()) {
                try {
                    load_unsafe(pUUID, backupFile);
                    Files.copy(backupFile.toPath(), playerFile.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                    AstralSorcery.log.info("Progreso recuperado desde el backup correctamente.");
                    return;
                } catch (Exception e1) {
                    AstralSorcery.log.error("El backup también falló.");
                }
            }

            // 3. Si llegamos aquí, el archivo original falló y no hay backup válido.
            // Solo aquí informamos la pérdida de datos.
            informPlayersAboutProgressionLoss(pUUID);
            load_unsafeFromNBT(pUUID, null);
            savePlayerKnowledge(pUUID, true);
        }
    }

    private static void load_unsafe(UUID pUUID, File playerFile) throws Exception {
        try {
            // Intentar leer como comprimido (GZIP) - formato actual
            CompoundTag compound = NbtIo.readCompressed(playerFile);
            load_unsafeFromNBT(pUUID, compound);
        } catch (Exception e) {
            // Si falla, es posible que sea un archivo plano (uncompressed) antiguo
            // Intentamos leerlo como NBT normal sin descompresión
            try {
                CompoundTag compound = NbtIo.read(playerFile);
                load_unsafeFromNBT(pUUID, compound);

                // Opcional: Re-guardar inmediatamente para pasarlo a formato comprimido
                AstralSorcery.log.info("Archivo " + playerFile.getName() + " migrado a formato comprimido.");
                savePlayerKnowledge(pUUID, true);
            } catch (Exception e2) {
                // Si ambos fallan, el archivo está realmente corrupto
                throw new Exception("Archivo ilegible en ambos formatos", e2);
            }
        }
    }

    private static void load_unsafeFromNBT(UUID pUUID, @Nullable CompoundTag compound) {
        PlayerProgress progress = new PlayerProgress();
        if (compound != null && !compound.isEmpty()) {
            progress.load(compound);
        }
        progress.forceGainResearch(ResearchProgression.DISCOVERY);

        playerProgressServer.put(pUUID, progress);
    }

    private static void informPlayersAboutProgressionLoss(UUID pUUID) {
        // 1. Forma moderna de obtener el servidor en Forge 1.20.1
        MinecraftServer server = net.minecraftforge.server.ServerLifecycleHooks.getCurrentServer();

        if (server != null) {
            ServerPlayer player = server.getPlayerList().getPlayer(pUUID);
            if (player != null) {
                player.sendSystemMessage(Component.literal("AstralSorcery: Your progression could not be loaded and can't be recovered from backup. Please contact an administrator to lookup what went wrong and/or potentially recover your data from a backup.")
                        .withStyle(ChatFormatting.RED));
            }

            String resolvedName = player != null ? player.getGameProfile().getName() : pUUID.toString() + " (Not online)";

            // 2. Corregimos la forma de encontrar a los OPs online
            // Filtramos a los jugadores que tienen nivel de permiso 2 o superior (OP estándar)
            for (ServerPlayer admin : server.getPlayerList().getPlayers()) {
                if (server.getPlayerList().isOp(admin.getGameProfile())) {
                    admin.sendSystemMessage(Component.literal("AstralSorcery: The progression of " + resolvedName + " could not be loaded and can't be recovered from backup. Error files might be created from the unloadable progression files, check the console for additional information!")
                            .withStyle(ChatFormatting.RED));
                }
            }
        }
    }

    public static void sendConstellationDiscoveryMessage(CommandSourceStack src, IConstellation cst) {
        src.sendSystemMessage(Component.translatable("astralsorcery.progress.constellation.discover.chat",
                        cst.getConstellationName().withStyle(ChatFormatting.GRAY))
                        .withStyle(ChatFormatting.BLUE));
    }

    public static void sendConstellationMemorizationMessage(CommandSourceStack src, PlayerProgress progress, IConstellation cst) {
        src.sendSystemMessage(
                Component.translatable("astralsorcery.progress.constellation.seen.chat",
                        cst.getConstellationName().withStyle(ChatFormatting.GRAY))
                        .withStyle(ChatFormatting.BLUE));
        if (progress.getSeenConstellations().size() == 1) {
            src.sendSystemMessage(
                    Component.translatable("astralsorcery.progress.constellation.seen.track")
                            .withStyle(ChatFormatting.BLUE));
        }
    }

    public static boolean mergeApplyPlayerprogress(PlayerProgress toMergeFrom, Player player) {
        PlayerProgress progress = ResearchHelper.getProgress(player, LogicalSide.SERVER);
        if (!progress.isValid()) return false;

        progress.acceptMergeFrom(toMergeFrom);

        ResearchSyncHelper.pushProgressToClientUnsafe(progress, player);
        savePlayerKnowledge(player);
        return true;
    }

    public static void wipeKnowledge(ServerPlayer p) {
        ResearchManager.resetPerks(p);
        wipeFile(p);
        playerProgressServer.remove(p.getUUID());
        PktProgressionUpdate pkt = new PktProgressionUpdate();
        PacketChannel.CHANNEL.sendToPlayer(p, pkt);
        PktSyncKnowledge pk = new PktSyncKnowledge(PktSyncKnowledge.STATE_WIPE);
        PacketChannel.CHANNEL.sendToPlayer(p, pk);
        loadPlayerKnowledge(p);
        ResearchSyncHelper.pushProgressToClientUnsafe(getProgressServer(p), p);
    }

    private static void wipeFile(ServerPlayer player) {
        getPlayerFile(player).delete();
        ResearchIOThread.cancelSave(player.getUUID());
    }

    public static void savePlayerKnowledge(Player p) {
        if (p instanceof ServerPlayer && !MiscUtils.isPlayerFakeMP((ServerPlayer) p)) {
            savePlayerKnowledge(p.getUUID(), false);
        }
    }

    private static void savePlayerKnowledge(UUID pUUID, boolean force) {
        if (playerProgressServer.get(pUUID) == null) return;
        PlayerProgress progress = playerProgressServer.get(pUUID);
        if (force) {
            ResearchIOThread.saveNow(pUUID, progress);
        } else {
            ResearchIOThread.saveProgress(pUUID, progress.copy());
        }
    }

    public static void saveAndClearServerCache() {
        playerProgressServer.clear();
    }

    public static File getPlayerFile(Player player) {
        return getPlayerFile(player.getUUID());
    }

    public static File getPlayerFile(UUID pUUID) {
        // Solo devuelve la ruta. Si el archivo no existe, no lo crees aquí.
        return new File(getPlayerDirectory(), pUUID.toString() + ".astral");
    }

    public static boolean doesPlayerFileExist(Player player) {
        return new File(getPlayerDirectory(), player.getUUID().toString() + ".astral").exists();
    }

    public static File getPlayerBackupFile(Player player) {
        return getPlayerBackupFile(player.getUUID());
    }

    public static File getPlayerBackupFile(UUID pUUID) {
        return new File(getPlayerDirectory(), pUUID.toString() + ".astralback");
    }

    private static File getPlayerDirectory() {
        File pDir = new File(AstralSorcery.getProxy().getASServerDataDirectory(), "playerdata");
        if (!pDir.exists()) {
            pDir.mkdirs();
        }
        return pDir;
    }

}
