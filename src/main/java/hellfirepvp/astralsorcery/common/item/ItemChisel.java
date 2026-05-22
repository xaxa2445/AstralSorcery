/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.item;

import hellfirepvp.astralsorcery.common.CommonProxy;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ItemChisel
 * Created by HellFirePvP
 * Date: 15.05.2020 / 15:01
 */
public class ItemChisel extends Item {

    public ItemChisel(Item.Properties properties) {
        super(properties);
    }

    @Override
    public int getEnchantmentValue() {
        // En 1.20.1, el método base ya no suele recibir el ItemStack
        // a menos que sea una implementación específica de Forge.
        return 3;
    }

    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        // Mantenemos la lógica: permite Fortuna aunque no sea una herramienta estándar
        return super.canApplyAtEnchantingTable(stack, enchantment)
                || enchantment == Enchantments.BLOCK_FORTUNE;
    }
}
