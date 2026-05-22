/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.lib;

import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: MaterialsAS
 * Created by HellFirePvP
 * Date: 30.05.2019 / 22:58
 */
public class MaterialsAS {

    private MaterialsAS() {}

    public static BlockBehaviour.Properties marble() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.TERRACOTTA_WHITE)
                .sound(SoundType.STONE)
                .requiresCorrectToolForDrops();
    }

    public static BlockBehaviour.Properties blackMarble() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_BLACK)
                .sound(SoundType.STONE)
                .requiresCorrectToolForDrops();
    }

    public static BlockBehaviour.Properties infusedWood() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.WOOD)
                .sound(SoundType.WOOD)
                .ignitedByLava();
    }
}
