/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.base.patreon;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import hellfirepvp.astralsorcery.AstralSorcery;
import net.minecraftforge.common.MinecraftForge;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PatreonDataManager
 * Created by HellFirePvP
 * Date: 30.08.2019 / 23:23
 */
public class PatreonDataManager {

    private static final String PATREON_EFFECT_URL = "http://hellfiredev.net/patreon.json";
    private static final Gson GSON = new GsonBuilder().create();

    public static void loadPatreonEffects() {
        Thread tr = new Thread(() -> {
            URLConnection conn;
            try {
                conn = new URL(PATREON_EFFECT_URL).openConnection();
            } catch (IOException e) {
                AstralSorcery.log.error("Failed to connect to patreon fileserver! Not loading patreon files...");
                e.printStackTrace();

                PatreonEffectHelper.loadingFinished = true;
                return;
            }

            PatreonData data;
            try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                data = GSON.fromJson(br, PatreonData.class);
            } catch (IOException e) {
                AstralSorcery.log.error("Failed to connect to patreon fileserver! Not loading patreon files...");
                e.printStackTrace();

                PatreonEffectHelper.loadingFinished = true;
                return;
            }

            int skipped = 0;
            // 1. Lista temporal para construir los efectos de forma segura en segundo plano
            java.util.List<PatreonData.EffectEntry> validEntries = new ArrayList<>();
            java.util.List<PatreonEffect> loadedEffects = new ArrayList<>();

            for (PatreonData.EffectEntry entry : data.getEffectList()) {
                UUID plUuid;
                PatreonEffectType type;
                try {
                    plUuid = UUID.fromString(entry.getUuid());
                    type = PatreonEffectType.valueOf(entry.getEffectClass());
                } catch (Exception exc) {
                    skipped++;
                    continue;
                }

                try {
                    // Construir el objeto en el hilo de red es 100% seguro
                    PatreonEffect pe = type.getProvider().buildEffect(plUuid, entry.getParameters());

                    loadedEffects.add(pe);
                    validEntries.add(entry); // Guardamos la entrada para recordar a qué jugador pertenece
                } catch (Exception exc) {
                    skipped++;
                }
            }

            // 2. ✨ PASO SEGURO A OPENGL: Registramos los efectos visuales en el hilo principal del cliente
            net.minecraft.client.Minecraft.getInstance().execute(() -> {
                for (int i = 0; i < loadedEffects.size(); i++) {
                    PatreonEffect pe = loadedEffects.get(i);
                    PatreonData.EffectEntry entry = validEntries.get(i);

                    try {
                        UUID plUuid = UUID.fromString(entry.getUuid());

                        // Ejecutamos la inicialización y el enganche de ticks gráficos de forma síncrona
                        pe.initialize();
                        pe.attachEventListeners(MinecraftForge.EVENT_BUS);
                        pe.attachTickListeners(AstralSorcery.getProxy().getTickManager()::register);

                        // Mapeamos los efectos en las colecciones globales
                        PatreonEffectHelper.playerEffectMap.computeIfAbsent(plUuid, uuid -> new ArrayList<>()).add(pe);
                        PatreonEffectHelper.effectMap.put(pe.getEffectUUID(), pe);
                    } catch (Exception e) {
                        AstralSorcery.log.error("Error al registrar efecto cosmético en el hilo gráfico principal: " + e.getMessage());
                    }
                }
                // Declaramos el final de la carga una vez que todo está mapeado en la RAM principal
                PatreonEffectHelper.loadingFinished = true;
            });

            if (skipped > 0) {
                AstralSorcery.log.warn("Skipped " + skipped + " patreon effects during loading due to malformed data!");
            }
            AstralSorcery.log.info("Patreon effect loading finished.");

            UUID hellfire = UUID.fromString("7f6971c5-fb58-4519-a975-b1b5766e92d1");
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }

            PatreonEffectHelper.loadingFinished = true;
        });
        tr.setName("AstralSorcery Patreon Effect Loader");
        tr.start();
    }
}
