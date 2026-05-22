/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.crystal;

import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import hellfirepvp.astralsorcery.common.crystal.property.PropertyConstellation;
import hellfirepvp.astralsorcery.common.lib.RegistriesAS;
import hellfirepvp.astralsorcery.common.registry.RegistryCrystalProperties;

import javax.annotation.Nullable;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: CrystalPropertyRegistry
 * Created by HellFirePvP
 * Date: 29.01.2019 / 21:34
 */
public class CrystalPropertyRegistry {

    public static final CrystalPropertyRegistry INSTANCE = new CrystalPropertyRegistry();

    private CrystalPropertyRegistry() {}

    @Nullable
    public CrystalProperty getConstellationProperty(IConstellation cst) {
        return RegistryCrystalProperties.PROPERTIES_REGISTER.getEntries().stream()
                .map(net.minecraftforge.registries.RegistryObject::get)
                .filter(prop -> prop instanceof PropertyConstellation)
                .map(prop -> (PropertyConstellation) prop)
                .filter(prop -> prop.getConstellation() == cst)
                .map(prop -> (CrystalProperty) prop)
                .findFirst()
                .orElse(null);
    }

}
