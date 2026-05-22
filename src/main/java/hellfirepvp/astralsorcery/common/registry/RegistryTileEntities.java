/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.client.render.tile.*;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.tile.*;
import hellfirepvp.astralsorcery.common.tile.altar.TileAltar;
import hellfirepvp.astralsorcery.common.util.NameUtil;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

import static hellfirepvp.astralsorcery.common.lib.TileEntityTypesAS.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryTileEntities
 * Created by HellFirePvP
 * Date: 01.06.2019 / 13:35
 */
public class RegistryTileEntities {

    public static final DeferredRegister<BlockEntityType<?>> TILE_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, AstralSorcery.MODID);

    public static void init(IEventBus eventBus) {
        TILE_ENTITIES.register(eventBus);
    }

    // --- REGISTROS AUTOMATIZADOS ---

    public static final RegistryObject<BlockEntityType<TileAltar>> ALTAR =
            reg("altar", TileAltar::new, () -> new Block[]{
                    BlocksAS.ALTAR_DISCOVERY.get(), BlocksAS.ALTAR_ATTUNEMENT.get(),
                    BlocksAS.ALTAR_CONSTELLATION.get(), BlocksAS.ALTAR_RADIANCE.get()
            });

    public static final RegistryObject<BlockEntityType<TileSpectralRelay>> SPECTRAL_RELAY =
            reg("spectral_relay", TileSpectralRelay::new, () -> new Block[]{BlocksAS.SPECTRAL_RELAY.get()});

    public static final RegistryObject<BlockEntityType<TileAttunementAltar>> ATTUNEMENT_ALTAR =
            reg("attunement_altar", TileAttunementAltar::new, () -> new Block[]{BlocksAS.ATTUNEMENT_ALTAR.get()});

    public static final RegistryObject<BlockEntityType<TileCelestialCrystals>> CELESTIAL_CRYSTAL_CLUSTER =
            reg("celestial_crystal_cluster", TileCelestialCrystals::new, () -> new Block[]{BlocksAS.CELESTIAL_CRYSTAL_CLUSTER.get()});

    public static final RegistryObject<BlockEntityType<TileCelestialGateway>> GATEWAY =
            reg("gateway", TileCelestialGateway::new, () -> new Block[]{BlocksAS.CELESTIAL_GATEWAY.get()});

    public static final RegistryObject<BlockEntityType<TileChalice>> CHALICE =
            reg("chalice", TileChalice::new, () -> new Block[]{BlocksAS.CHALICE.get()});

    public static final RegistryObject<BlockEntityType<TileCollectorCrystal>> COLLECTOR_CRYSTAL =
            reg("collector_crystal", TileCollectorCrystal::new, () -> new Block[]{
                    BlocksAS.ROCK_COLLECTOR_CRYSTAL.get(), BlocksAS.CELESTIAL_COLLECTOR_CRYSTAL.get()
            });

    public static final RegistryObject<BlockEntityType<TileFountain>> FOUNTAIN =
            reg("fountain", TileFountain::new, () -> new Block[]{BlocksAS.FOUNTAIN.get()});

    public static final RegistryObject<BlockEntityType<TileGemCrystals>> GEM_CRYSTAL_CLUSTER =
            reg("gem_crystal_cluster", TileGemCrystals::new, () -> new Block[]{BlocksAS.GEM_CRYSTAL_CLUSTER.get()});

    public static final RegistryObject<BlockEntityType<TileIlluminator>> ILLUMINATOR =
            reg("illuminator", TileIlluminator::new, () -> new Block[]{BlocksAS.ILLUMINATOR.get()});

    public static final RegistryObject<BlockEntityType<TileInfuser>> INFUSER =
            reg("infuser", TileInfuser::new, () -> new Block[]{BlocksAS.INFUSER.get()});

    public static final RegistryObject<BlockEntityType<TileLens>> LENS =
            reg("lens", TileLens::new, () -> new Block[]{BlocksAS.LENS.get()});

    public static final RegistryObject<BlockEntityType<TileObservatory>> OBSERVATORY =
            reg("observatory", TileObservatory::new, () -> new Block[]{BlocksAS.OBSERVATORY.get()});

    public static final RegistryObject<BlockEntityType<TilePrism>> PRISM =
            reg("prism", TilePrism::new, () -> new Block[]{BlocksAS.PRISM.get()});

    public static final RegistryObject<BlockEntityType<TileRefractionTable>> REFRACTION_TABLE =
            reg("refraction_table", TileRefractionTable::new, () -> new Block[]{BlocksAS.REFRACTION_TABLE.get()});

    public static final RegistryObject<BlockEntityType<TileRitualLink>> RITUAL_LINK =
            reg("ritual_link", TileRitualLink::new, () -> new Block[]{BlocksAS.RITUAL_LINK.get()});

    public static final RegistryObject<BlockEntityType<TileRitualPedestal>> RITUAL_PEDESTAL =
            reg("ritual_pedestal", TileRitualPedestal::new, () -> new Block[]{BlocksAS.RITUAL_PEDESTAL.get()});

    public static final RegistryObject<BlockEntityType<TileTelescope>> TELESCOPE =
            reg("telescope", TileTelescope::new, () -> new Block[]{BlocksAS.TELESCOPE.get()});

    public static final RegistryObject<BlockEntityType<TileTranslucentBlock>> TRANSLUCENT_BLOCK =
            reg("translucent_block", TileTranslucentBlock::new, () -> new Block[]{BlocksAS.TRANSLUCENT_BLOCK.get()});

    public static final RegistryObject<BlockEntityType<TileTreeBeacon>> TREE_BEACON =
            reg("tree_beacon", TileTreeBeacon::new, () -> new Block[]{BlocksAS.TREE_BEACON.get()});

    public static final RegistryObject<BlockEntityType<TileTreeBeaconComponent>> TREE_BEACON_COMPONENT =
            reg("tree_beacon_component", TileTreeBeaconComponent::new, () -> new Block[]{BlocksAS.TREE_BEACON_COMPONENT.get()});

    public static final RegistryObject<BlockEntityType<TileVanishing>> VANISHING =
            reg("vanishing", TileVanishing::new, () -> new Block[]{BlocksAS.VANISHING.get()});

    public static final RegistryObject<BlockEntityType<TileWell>> WELL =
            reg("well", TileWell::new, () -> new Block[]{BlocksAS.WELL.get()});

    // --- FIN DE REGISTROS ---

    @OnlyIn(Dist.CLIENT)
    public static void initClient() {
        BlockEntityRenderers.register(ALTAR.get(), RenderAltar::new);
        BlockEntityRenderers.register(ATTUNEMENT_ALTAR.get(), RenderAttunementAltar::new);
        BlockEntityRenderers.register(CHALICE.get(), RenderChalice::new);
        BlockEntityRenderers.register(COLLECTOR_CRYSTAL.get(), RenderCollectorCrystal::new);
        BlockEntityRenderers.register(INFUSER.get(), RenderInfuser::new);
        BlockEntityRenderers.register(LENS.get(), RenderLens::new);
        BlockEntityRenderers.register(OBSERVATORY.get(), RenderObservatory::new);
        BlockEntityRenderers.register(PRISM.get(), RenderPrism::new);
        BlockEntityRenderers.register(REFRACTION_TABLE.get(), RenderRefractionTable::new);
        BlockEntityRenderers.register(RITUAL_PEDESTAL.get(), RenderRitualPedestal::new);
        BlockEntityRenderers.register(SPECTRAL_RELAY.get(), RenderSpectralRelay::new);
        BlockEntityRenderers.register(TELESCOPE.get(), RenderTelescope::new);
        BlockEntityRenderers.register(TRANSLUCENT_BLOCK.get(), RenderTileFakedState::new);
        BlockEntityRenderers.register(TREE_BEACON_COMPONENT.get(), RenderTileFakedState::new);
        BlockEntityRenderers.register(WELL.get(), RenderWell::new);
    }

    private static <T extends BlockEntity> RegistryObject<BlockEntityType<T>> reg(
            String name,
            BlockEntityType.BlockEntitySupplier<T> factory,
            Supplier<Block[]> blocks) {
        return TILE_ENTITIES.register(name, () ->
                BlockEntityType.Builder.of(factory, blocks.get()).build(null)
        );
    }
}