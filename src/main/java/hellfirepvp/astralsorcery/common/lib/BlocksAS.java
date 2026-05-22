/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.lib;

import hellfirepvp.astralsorcery.common.block.base.template.BlockSlabTemplate;
import hellfirepvp.astralsorcery.common.block.base.template.BlockStairsTemplate;
import hellfirepvp.astralsorcery.common.block.blackmarble.*;
import hellfirepvp.astralsorcery.common.block.foliage.BlockGlowFlower;
import hellfirepvp.astralsorcery.common.block.infusedwood.*;
import hellfirepvp.astralsorcery.common.block.marble.*;
import hellfirepvp.astralsorcery.common.block.ore.BlockAquamarineSandOre;
import hellfirepvp.astralsorcery.common.block.ore.BlockRockCrystalOre;
import hellfirepvp.astralsorcery.common.block.ore.BlockStarmetal;
import hellfirepvp.astralsorcery.common.block.ore.BlockStarmetalOre;
import hellfirepvp.astralsorcery.common.block.tile.*;
import hellfirepvp.astralsorcery.common.block.tile.altar.BlockAltarAttunement;
import hellfirepvp.astralsorcery.common.block.tile.altar.BlockAltarConstellation;
import hellfirepvp.astralsorcery.common.block.tile.altar.BlockAltarDiscovery;
import hellfirepvp.astralsorcery.common.block.tile.altar.BlockAltarRadiance;
import hellfirepvp.astralsorcery.common.block.tile.crystal.BlockCelestialCollectorCrystal;
import hellfirepvp.astralsorcery.common.block.tile.crystal.BlockRockCollectorCrystal;
import hellfirepvp.astralsorcery.common.block.tile.fountain.BlockFountainPrime;
import hellfirepvp.astralsorcery.common.fluid.BlockLiquidStarlight;
import hellfirepvp.astralsorcery.common.registry.RegistryFluids;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraftforge.registries.RegistryObject;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: BlocksAS
 * Created by HellFirePvP
 * Date: 01.06.2019 / 13:16
 */
public class BlocksAS {

    private BlocksAS() {}

    // Mármol Blanco
    public static RegistryObject<BlockMarbleArch>          MARBLE_ARCH;
    public static RegistryObject<BlockMarbleBricks>        MARBLE_BRICKS;
    public static RegistryObject<BlockMarbleChiseled>      MARBLE_CHISELED;
    public static RegistryObject<BlockMarbleEngraved>      MARBLE_ENGRAVED;
    public static RegistryObject<BlockMarblePillar>        MARBLE_PILLAR;
    public static RegistryObject<BlockMarbleRaw>           MARBLE_RAW;
    public static RegistryObject<BlockMarbleRuned>         MARBLE_RUNED;
    public static RegistryObject<BlockSlabTemplate>        MARBLE_SLAB;
    public static RegistryObject<BlockStairsTemplate>      MARBLE_STAIRS;

    // Mármol Negro
    public static RegistryObject<BlockBlackMarbleArch>     BLACK_MARBLE_ARCH;
    public static RegistryObject<BlockBlackMarbleBricks>   BLACK_MARBLE_BRICKS;
    public static RegistryObject<BlockBlackMarbleChiseled> BLACK_MARBLE_CHISELED;
    public static RegistryObject<BlockBlackMarbleEngraved> BLACK_MARBLE_ENGRAVED;
    public static RegistryObject<BlockBlackMarblePillar>   BLACK_MARBLE_PILLAR;
    public static RegistryObject<BlockBlackMarbleRaw>     BLACK_MARBLE_RAW;
    public static RegistryObject<BlockBlackMarbleRuned>    BLACK_MARBLE_RUNED;
    public static RegistryObject<BlockSlabTemplate>        BLACK_MARBLE_SLAB;
    public static RegistryObject<BlockStairsTemplate>      BLACK_MARBLE_STAIRS;

    // Madera Imbuida
    public static RegistryObject<BlockInfusedWood>         INFUSED_WOOD;
    public static RegistryObject<BlockInfusedWoodArch>     INFUSED_WOOD_ARCH;
    public static RegistryObject<BlockInfusedWoodColumn>   INFUSED_WOOD_COLUMN;
    public static RegistryObject<BlockInfusedWoodEngraved> INFUSED_WOOD_ENGRAVED;
    public static RegistryObject<BlockInfusedWoodEnriched> INFUSED_WOOD_ENRICHED;
    public static RegistryObject<BlockInfusedWoodInfused>  INFUSED_WOOD_INFUSED;
    public static RegistryObject<BlockInfusedWoodPlanks>   INFUSED_WOOD_PLANKS;
    public static RegistryObject<BlockStairsTemplate>      INFUSED_WOOD_STAIRS;
    public static RegistryObject<BlockSlabTemplate>        INFUSED_WOOD_SLAB;

    // Minerales
    public static RegistryObject<BlockAquamarineSandOre> AQUAMARINE_SAND_ORE;
    public static RegistryObject<BlockRockCrystalOre>    ROCK_CRYSTAL_ORE;
    public static RegistryObject<BlockStarmetalOre>      STARMETAL_ORE;
    public static RegistryObject<BlockStarmetal>         STARMETAL;
    public static RegistryObject<BlockGlowFlower>        GLOW_FLOWER;

    // Máquinas y Tiles
    public static RegistryObject<BlockSpectralRelay>             SPECTRAL_RELAY;
    public static RegistryObject<BlockAltarDiscovery>            ALTAR_DISCOVERY;
    public static RegistryObject<BlockAltarAttunement>           ALTAR_ATTUNEMENT;
    public static RegistryObject<BlockAltarConstellation>        ALTAR_CONSTELLATION;
    public static RegistryObject<BlockAltarRadiance>             ALTAR_RADIANCE;
    public static RegistryObject<BlockAttunementAltar>           ATTUNEMENT_ALTAR;
    public static RegistryObject<BlockCelestialCrystalCluster>   CELESTIAL_CRYSTAL_CLUSTER;
    public static RegistryObject<BlockGemCrystalCluster>         GEM_CRYSTAL_CLUSTER;
    public static RegistryObject<BlockRockCollectorCrystal>      ROCK_COLLECTOR_CRYSTAL;
    public static RegistryObject<BlockCelestialCollectorCrystal> CELESTIAL_COLLECTOR_CRYSTAL;
    public static RegistryObject<BlockLens>                      LENS;
    public static RegistryObject<BlockPrism>                     PRISM;
    public static RegistryObject<BlockRitualLink>                RITUAL_LINK;
    public static RegistryObject<BlockRitualPedestal>            RITUAL_PEDESTAL;
    public static RegistryObject<BlockInfuser>                   INFUSER;
    public static RegistryObject<BlockChalice>                   CHALICE;
    public static RegistryObject<BlockWell>                      WELL;
    public static RegistryObject<BlockIlluminator>               ILLUMINATOR;
    public static RegistryObject<BlockTelescope>                 TELESCOPE;
    public static RegistryObject<BlockObservatory>               OBSERVATORY;
    public static RegistryObject<BlockRefractionTable>           REFRACTION_TABLE;
    public static RegistryObject<BlockTreeBeacon>                TREE_BEACON;
    public static RegistryObject<BlockTreeBeaconComponent>       TREE_BEACON_COMPONENT;
    public static RegistryObject<BlockCelestialGateway>          CELESTIAL_GATEWAY;
    public static RegistryObject<BlockFountain>                  FOUNTAIN;
    public static RegistryObject<BlockFountainPrime>             FOUNTAIN_PRIME_LIQUID;
    public static RegistryObject<BlockFountainPrime>             FOUNTAIN_PRIME_VORTEX;
    public static RegistryObject<BlockFountainPrime>             FOUNTAIN_PRIME_ORE;

    // Bloques Técnicos
    public static RegistryObject<BlockFlareLight>                FLARE_LIGHT;
    public static RegistryObject<BlockTranslucentBlock>          TRANSLUCENT_BLOCK;
    public static RegistryObject<BlockVanishing>                 VANISHING;
    public static RegistryObject<BlockStructural>                STRUCTURAL;

}
