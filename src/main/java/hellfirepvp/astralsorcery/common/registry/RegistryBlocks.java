    /*******************************************************************************
     * HellFirePvP / Astral Sorcery 2022
     *
     * All rights reserved.
     * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
     * For further details, see the License file there.
     ******************************************************************************/

    package hellfirepvp.astralsorcery.common.registry;

    import com.google.common.collect.Lists;
    import hellfirepvp.astralsorcery.AstralSorcery;
    import hellfirepvp.astralsorcery.common.block.base.BlockDynamicColor;
    import hellfirepvp.astralsorcery.common.block.base.CustomItemBlock;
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
    import hellfirepvp.astralsorcery.common.block.tile.fountain.BlockFountainPrimeLiquid;
    import hellfirepvp.astralsorcery.common.block.tile.fountain.BlockFountainPrimeOre;
    import hellfirepvp.astralsorcery.common.block.tile.fountain.BlockFountainPrimeVortex;
    import hellfirepvp.astralsorcery.common.util.NameUtil;
    import net.minecraft.resources.ResourceLocation;
    import net.minecraft.world.level.block.Block;
    import net.minecraft.world.level.block.state.BlockState;
    import net.minecraft.world.level.block.state.BlockBehaviour;
    import net.minecraft.world.level.material.MapColor;
    import net.minecraftforge.api.distmarker.Dist;
    import net.minecraftforge.api.distmarker.OnlyIn;
    import net.minecraftforge.client.event.RegisterColorHandlersEvent;
    import net.minecraftforge.eventbus.api.IEventBus;
    import net.minecraftforge.registries.DeferredRegister;
    import net.minecraftforge.registries.ForgeRegistries;
    import net.minecraftforge.registries.RegistryObject;

    import java.util.ArrayList;
    import java.util.LinkedList;
    import java.util.List;
    import java.util.function.Supplier;

    import static hellfirepvp.astralsorcery.common.lib.BlocksAS.*;

    /**
     * This class is part of the Astral Sorcery Mod
     * The complete source code for this mod can be found on github.
     * Class: RegistryBlocks
     * Created by HellFirePvP
     * Date: 31.05.2019 / 21:44
     */
    public class RegistryBlocks {

        public static final DeferredRegister<Block> BLOCKS =
                DeferredRegister.create(ForgeRegistries.BLOCKS, AstralSorcery.MODID);

        public static final List<RegistryObject<? extends Block>> ITEM_BLOCKS = new ArrayList<>();

        private static final List<BlockDynamicColor> COLOR_BLOCKS = new ArrayList<>();
        private static boolean registeredToBus = false;
        private static boolean blocksRegistered = false;

        public static void init(IEventBus bus) {
            if (!registeredToBus) {
                BLOCKS.register(bus);
                registeredToBus = true;
            }
            registerBlocks();
        }

        public static void registerBlocks() {
            if (blocksRegistered) {
                return;
            }

            // Mármol
            MARBLE_ARCH           = reg("marble_arch", BlockMarbleArch::new);
            MARBLE_BRICKS         = reg("marble_bricks", BlockMarbleBricks::new);
            MARBLE_CHISELED       = reg("marble_chiseled", BlockMarbleChiseled::new);
            MARBLE_ENGRAVED       = reg("marble_engraved", BlockMarbleEngraved::new);
            MARBLE_PILLAR         = reg("marble_pillar", BlockMarblePillar::new);
            MARBLE_RAW            = reg("marble_raw", BlockMarbleRaw::new);
            MARBLE_RUNED          = reg("marble_runed", BlockMarbleRuned::new);

            // El .get().defaultBlockState() es necesario porque ahora son RegistryObjects
            MARBLE_STAIRS         = reg("marble_stairs", () -> new BlockStairsTemplate(
                    () -> MARBLE_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).strength(1.5F, 6.0F)));

            // Losas (Añadimos el suplidor del estado base como primer parámetro)
            MARBLE_SLAB           = reg("marble_slab", () -> new BlockSlabTemplate(
                    () -> MARBLE_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).strength(1.5F, 6.0F)));

            // Mármol Negro
            BLACK_MARBLE_ARCH     = reg("black_marble_arch", BlockBlackMarbleArch::new);
            BLACK_MARBLE_BRICKS   = reg("black_marble_bricks", BlockBlackMarbleBricks::new);
            BLACK_MARBLE_CHISELED = reg("black_marble_chiseled", BlockBlackMarbleChiseled::new);
            BLACK_MARBLE_ENGRAVED = reg("black_marble_engraved", BlockBlackMarbleEngraved::new);
            BLACK_MARBLE_PILLAR   = reg("black_marble_pillar", BlockBlackMarblePillar::new);
            BLACK_MARBLE_RAW      = reg("black_marble_raw", BlockBlackMarbleRaw::new);
            BLACK_MARBLE_RUNED    = reg("black_marble_runed", BlockBlackMarbleRuned::new);
            BLACK_MARBLE_STAIRS   = reg("black_marble_stairs", () -> new BlockStairsTemplate(
                    () -> BLACK_MARBLE_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(1.5F, 6.0F)));

            BLACK_MARBLE_SLAB     = reg("black_marble_slab", () -> new BlockSlabTemplate(
                    () -> BLACK_MARBLE_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(1.5F, 6.0F)));

            // Madera
            INFUSED_WOOD          = reg("infused_wood", BlockInfusedWood::new);
            INFUSED_WOOD_PLANKS   = reg("infused_wood_planks", BlockInfusedWoodPlanks::new);
            INFUSED_WOOD_STAIRS   = reg("infused_wood_stairs", () -> new BlockStairsTemplate(
                    () -> INFUSED_WOOD_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.0F, 3.0F)));

            INFUSED_WOOD_SLAB     = reg("infused_wood_slab", () -> new BlockSlabTemplate(
                    () -> INFUSED_WOOD_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.0F, 3.0F)));
            // Variantes de madera imbuida
            INFUSED_WOOD_ARCH     = reg("infused_wood_arch", BlockInfusedWoodArch::new);
            INFUSED_WOOD_COLUMN   = reg("infused_wood_column", BlockInfusedWoodColumn::new);
            INFUSED_WOOD_ENGRAVED = reg("infused_wood_engraved", BlockInfusedWoodEngraved::new);
            INFUSED_WOOD_ENRICHED = reg("infused_wood_enriched", BlockInfusedWoodEnriched::new);
            INFUSED_WOOD_INFUSED  = reg("infused_wood_infused", BlockInfusedWoodInfused::new);

            // Ores
            AQUAMARINE_SAND_ORE   = reg("aquamarine_sand_ore", BlockAquamarineSandOre::new);
            ROCK_CRYSTAL_ORE      = reg("rock_crystal_ore", BlockRockCrystalOre::new);
            STARMETAL_ORE         = reg("starmetal_ore", BlockStarmetalOre::new);
            STARMETAL             = reg("starmetal", BlockStarmetal::new);
            GLOW_FLOWER           = reg("glow_flower", BlockGlowFlower::new);

            // Máquinas (Blocks con Tile Entities)
            SPECTRAL_RELAY              = reg("spectral_relay", BlockSpectralRelay::new);
            ALTAR_DISCOVERY             = reg("altar_discovery", BlockAltarDiscovery::new);
            ALTAR_ATTUNEMENT            = reg("altar_attunement", BlockAltarAttunement::new);
            ALTAR_CONSTELLATION         = reg("altar_constellation", BlockAltarConstellation::new);
            ALTAR_RADIANCE              = reg("altar_radiance", BlockAltarRadiance::new);
            ATTUNEMENT_ALTAR            = reg("attunement_altar", BlockAttunementAltar::new);
            CELESTIAL_CRYSTAL_CLUSTER   = reg("celestial_crystal_cluster", BlockCelestialCrystalCluster::new);
            GEM_CRYSTAL_CLUSTER         = reg("gem_crystal_cluster", BlockGemCrystalCluster::new);
            ROCK_COLLECTOR_CRYSTAL      = reg("rock_collector_crystal", BlockRockCollectorCrystal::new);
            CELESTIAL_COLLECTOR_CRYSTAL = reg("celestial_collector_crystal", BlockCelestialCollectorCrystal::new);
            LENS                        = reg("lens", BlockLens::new);
            PRISM                       = reg("prism", BlockPrism::new);
            RITUAL_LINK                 = reg("ritual_link", BlockRitualLink::new);
            RITUAL_PEDESTAL             = reg("ritual_pedestal", BlockRitualPedestal::new);
            INFUSER                     = reg("infuser", BlockInfuser::new);
            CHALICE                     = reg("chalice", BlockChalice::new);
            WELL                        = reg("well", BlockWell::new);
            ILLUMINATOR                 = reg("illuminator", BlockIlluminator::new);
            TELESCOPE                   = reg("telescope", BlockTelescope::new);
            OBSERVATORY                 = reg("observatory", BlockObservatory::new);
            REFRACTION_TABLE            = reg("refraction_table", BlockRefractionTable::new);
            TREE_BEACON                 = reg("tree_beacon", BlockTreeBeacon::new);
            TREE_BEACON_COMPONENT       = reg("tree_beacon_component", BlockTreeBeaconComponent::new);
            CELESTIAL_GATEWAY           = reg("celestial_gateway", BlockCelestialGateway::new);
            FOUNTAIN                    = reg("fountain", BlockFountain::new);
            FOUNTAIN_PRIME_LIQUID       = reg("fountain_prime_liquid", BlockFountainPrimeLiquid::new);
            FOUNTAIN_PRIME_VORTEX       = reg("fountain_prime_vortex", BlockFountainPrimeVortex::new);
            FOUNTAIN_PRIME_ORE          = reg("fountain_prime_ore", BlockFountainPrimeOre::new);

            // Técnicos
            FLARE_LIGHT         = reg("flare_light", BlockFlareLight::new);
            TRANSLUCENT_BLOCK   = reg("translucent_block", BlockTranslucentBlock::new);
            VANISHING           = reg("vanishing", BlockVanishing::new);
            STRUCTURAL          = reg("structural", BlockStructural::new);
            blocksRegistered = true;
        }

        private static <T extends Block> RegistryObject<T> reg(String name, Supplier<T> blockSupplier) {
            RegistryObject<T> obj = BLOCKS.register(name, blockSupplier);

            // En lugar de onRegistration, usamos la lógica de filtrado por nombre o tipo
            // Nota: No podemos evaluar 'instanceof' aquí porque el bloque aún no se ha instanciado.
            // La solución más limpia es filtrar por nombre o simplemente añadir todos y manejar
            // las excepciones en ItemsAS.

            // Si el nombre no es de un bloque técnico, lo mandamos a la lista de items
            if (!name.equals("flare_light") && !name.equals("structural") && !name.equals("vanishing")) {
                // Guardamos el RegistryObject, no el Block directamente, para respetar el ciclo de vida
                ITEM_BLOCKS.add(obj);
            }

            return obj;
        }

        public static void registerColors(RegisterColorHandlersEvent.Block event) {
            // Aquí registramos los bloques que implementan BlockDynamicColor
            BLOCKS.getEntries().forEach(regObj -> {
                Block block = regObj.get();
                if (block instanceof BlockDynamicColor dynamic) {
                    event.register((state, level, pos, tint) -> dynamic.getColor(state, level, pos, tint), block);
                }
            });
        }
    }
