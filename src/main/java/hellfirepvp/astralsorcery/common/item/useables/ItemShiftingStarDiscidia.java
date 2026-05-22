/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.item.useables;

import hellfirepvp.astralsorcery.common.constellation.IMajorConstellation;

import hellfirepvp.astralsorcery.common.registry.RegistryConstellations;
import net.minecraft.world.item.Item;

import javax.annotation.Nullable;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ItemShiftingStarDiscidia
 * Created by HellFirePvP
 * Date: 22.02.2020 / 22:04
 */
public class ItemShiftingStarDiscidia extends ItemShiftingStar {

    public ItemShiftingStarDiscidia(Item.Properties properties) {
        super(properties);
    }

    @Nullable
    @Override
    public IMajorConstellation getBaseConstellation() {
        return RegistryConstellations.DISCIDIA.get();
    }
}
