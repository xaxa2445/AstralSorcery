/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.screen.journal.progression;

import hellfirepvp.astralsorcery.client.lib.TexturesAS;
import hellfirepvp.astralsorcery.client.resource.AbstractRenderableTexture;
import hellfirepvp.astralsorcery.common.data.research.ResearchProgression;

import javax.annotation.Nonnull;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: JournalProgressionClusterMapping
 * Created by HellFirePvP
 * Date: 03.08.2019 / 17:25
 */
public class JournalProgressionClusterMapping {

    private static final Map<ResearchProgression, JournalCluster> CLUSTER_MAPPING = new EnumMap<>(ResearchProgression.class);

    static {
        init();
    }

    private static void init() {
        register(ResearchProgression.DISCOVERY, new JournalCluster(TexturesAS.TEX_GUI_CLUSTER_DISCOVERY, TexturesAS.TEX_GUI_CLUSTER_DISCOVERY, -2, -2, 0, 0));
        register(ResearchProgression.BASIC_CRAFT, new JournalCluster(TexturesAS.TEX_GUI_CLUSTER_BASICCRAFT, TexturesAS.TEX_GUI_CLUSTER_BASICCRAFT, 0, 1, 3, 3));
        register(ResearchProgression.ATTUNEMENT, new JournalCluster(TexturesAS.TEX_GUI_CLUSTER_ATTUNEMENT, TexturesAS.TEX_GUI_CLUSTER_ATTUNEMENT, 2, -2, 4, 0));
        register(ResearchProgression.CONSTELLATION, new JournalCluster(TexturesAS.TEX_GUI_CLUSTER_CONSTELLATION, TexturesAS.TEX_GUI_CLUSTER_CONSTELLATION, 4, 0, 7, 2));
        register(ResearchProgression.RADIANCE, new JournalCluster(TexturesAS.TEX_GUI_CLUSTER_RADIANCE, TexturesAS.TEX_GUI_CLUSTER_RADIANCE, 5, -3, 8, -1));
        register(ResearchProgression.BRILLIANCE, new JournalCluster(TexturesAS.TEX_GUI_CLUSTER_BRILLIANCE, TexturesAS.TEX_GUI_CLUSTER_BRILLIANCE, 8, -1, 10, 1));
    }

    public static void register(ResearchProgression prog, JournalCluster cluster) {
        CLUSTER_MAPPING.put(prog, cluster);
    }

    @Nonnull
    public static JournalCluster getClusterMapping(ResearchProgression progression) {
        JournalCluster cluster = CLUSTER_MAPPING.get(progression);
        if (cluster == null) {
            // Un logging más descriptivo para depuración en el entorno de desarrollo
            throw new IllegalStateException("ResearchProgression " + progression.name() + " no ha sido registrado en el clúster del diario.");
        }
        return cluster;
    }

}
