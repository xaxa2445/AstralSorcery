/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.screen.journal.progression;

import hellfirepvp.astralsorcery.client.resource.AbstractRenderableTexture;

import java.awt.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: JournalCluster
 * Created by HellFirePvP
 * Date: 03.08.2019 / 17:52
 */
public class JournalCluster {
    public final AbstractRenderableTexture cloudTexture, clusterBackgroundTexture;
    public final int x, y, width, height; // En lugar de extender AWT Rectangle
    public final int maxX, maxY;

    public JournalCluster(AbstractRenderableTexture cloudTexture, AbstractRenderableTexture clusterBackgroundTexture,
                          int leftMost, int upperMost, int rightMost, int lowerMost) {
        this.cloudTexture = cloudTexture;
        this.clusterBackgroundTexture = clusterBackgroundTexture;
        this.x = leftMost;
        this.y = upperMost;
        this.width = rightMost - leftMost;
        this.height = lowerMost - upperMost;
        this.maxX = rightMost;
        this.maxY = lowerMost;
    }
}
