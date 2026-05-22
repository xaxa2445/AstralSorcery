/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.lib;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.registry.RegistryLoot;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: LootAS
 * Created by HellFirePvP
 * Date: 02.05.2020 / 15:41
 */
public class LootAS {

    private LootAS() {}

    public static final ResourceLocation SHRINE_CHEST = AstralSorcery.key("shrine_chest");

    public static final ResourceLocation STARFALL_SHOOTING_STAR_REWARD = AstralSorcery.key("gameplay/starfall/shooting_star");

    public static class Functions {

        public static LootItemFunctionType LINEAR_LUCK_BONUS() {
            return RegistryLoot.LINEAR_LUCK_BONUS.get();
        }

        public static LootItemFunctionType RANDOM_CRYSTAL_PROPERTIES() {
            return RegistryLoot.RANDOM_CRYSTAL_PROPERTIES.get();
        }

        public static LootItemFunctionType COPY_CRYSTAL_PROPERTIES() {
            return RegistryLoot.COPY_CRYSTAL_PROPERTIES.get();
        }

        public static LootItemFunctionType COPY_CONSTELLATION() {
            return RegistryLoot.COPY_CONSTELLATION.get();
        }

        public static LootItemFunctionType COPY_GATEWAY_COLOR() {
            return RegistryLoot.COPY_GATEWAY_COLOR.get();
        }

    }
}
