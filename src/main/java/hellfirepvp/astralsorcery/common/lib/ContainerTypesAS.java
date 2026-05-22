/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.lib;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.container.*;
import hellfirepvp.astralsorcery.common.container.factory.*;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ContainerTypesAS
 * Created by HellFirePvP
 * Date: 09.08.2019 / 21:22
 */
public class ContainerTypesAS {

    private ContainerTypesAS() {}

    public static final DeferredRegister<MenuType<?>> CONTAINERS =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, AstralSorcery.MODID);

    private static final RegistryObject<MenuType<ContainerTome>> TOME_REG = CONTAINERS.register("tome",
            () -> new MenuType<>(new ContainerTomeProvider.Factory(), FeatureFlags.DEFAULT_FLAGS));

    private static final RegistryObject<MenuType<ContainerObservatory>> OBSERVATORY_REG = CONTAINERS.register("observatory",
            () -> new MenuType<>(new ContainerObservatoryProvider.Factory(), FeatureFlags.DEFAULT_FLAGS));

    private static final RegistryObject<MenuType<ContainerAltarDiscovery>> ALTAR_DISCOVERY_REG = CONTAINERS.register("altar_discovery",
            () -> new MenuType<>(new ContainerAltarDiscoveryProvider.Factory(), FeatureFlags.DEFAULT_FLAGS));

    private static final RegistryObject<MenuType<ContainerAltarAttunement>> ALTAR_ATTUNEMENT_REG = CONTAINERS.register("altar_attunement",
            () -> new MenuType<>(new ContainerAltarAttunementProvider.Factory(), FeatureFlags.DEFAULT_FLAGS));

    private static final RegistryObject<MenuType<ContainerAltarConstellation>> ALTAR_CONSTELLATION_REG = CONTAINERS.register("altar_constellation",
            () -> new MenuType<>(new ContainerAltarConstellationProvider.Factory(), FeatureFlags.DEFAULT_FLAGS));

    private static final RegistryObject<MenuType<ContainerAltarTrait>> ALTAR_RADIANCE_REG = CONTAINERS.register("altar_radiance",
            () -> new MenuType<>(new ContainerAltarRadianceProvider.Factory(), FeatureFlags.DEFAULT_FLAGS));

    public static MenuType<ContainerTome> TOME() { return TOME_REG.get(); }
    public static MenuType<ContainerObservatory> OBSERVATORY() { return OBSERVATORY_REG.get(); }

    public static MenuType<ContainerAltarDiscovery> ALTAR_DISCOVERY() { return ALTAR_DISCOVERY_REG.get(); }
    public static MenuType<ContainerAltarAttunement> ALTAR_ATTUNEMENT() { return ALTAR_ATTUNEMENT_REG.get(); }
    public static MenuType<ContainerAltarConstellation> ALTAR_CONSTELLATION() { return ALTAR_CONSTELLATION_REG.get(); }
    public static MenuType<ContainerAltarTrait> ALTAR_RADIANCE() { return ALTAR_RADIANCE_REG.get(); }

}
