/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.item;

import hellfirepvp.astralsorcery.common.CommonProxy;
import hellfirepvp.astralsorcery.common.registry.IHasRegistryName;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ItemAquamarine
 * Created by HellFirePvP
 * Date: 21.07.2019 / 11:28
 */
public class ItemAquamarine extends Item {

    // Cambiamos el constructor vacío por uno que acepte Properties
    public ItemAquamarine(Item.Properties properties) {
        super(properties);
    }

    // Eliminamos IHasRegistryName porque en 1.20.1
    // el nombre se define en el registro (ItemsAS), no en el ítem.
}