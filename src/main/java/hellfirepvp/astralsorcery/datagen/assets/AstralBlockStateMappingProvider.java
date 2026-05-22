/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.datagen.assets;

import com.google.common.collect.Iterables;
import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.block.blackmarble.BlockBlackMarblePillar;
import hellfirepvp.astralsorcery.common.block.infusedwood.BlockInfusedWoodColumn;
import hellfirepvp.astralsorcery.common.block.marble.BlockMarblePillar;
import hellfirepvp.astralsorcery.common.block.tile.BlockLens;
import hellfirepvp.astralsorcery.common.block.tile.BlockPrism;
import hellfirepvp.astralsorcery.common.block.tile.BlockStructural;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.registry.RegistryFluids;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.client.model.generators.*;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import org.apache.commons.lang3.ArrayUtils;

import java.util.Collection;

import static hellfirepvp.astralsorcery.common.util.NameUtil.prefixPath;
import static hellfirepvp.astralsorcery.common.util.NameUtil.suffixPath;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: AstralBlockStateMappingProvider
 * Created by HellFirePvP
 * Date: 09.03.2020 / 20:13
 */
public class AstralBlockStateMappingProvider extends BlockStateProvider {

    public AstralBlockStateMappingProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, AstralSorcery.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        this.simpleBlockState(RegistryFluids.LIQUID_STARLIGHT_BLOCK.get());

        this.simpleBlockState(BlocksAS.MARBLE_ARCH.get());
        this.simpleBlockState(BlocksAS.MARBLE_BRICKS.get());
        this.simpleBlockState(BlocksAS.MARBLE_CHISELED.get());
        this.simpleBlockState(BlocksAS.MARBLE_ENGRAVED.get());
        this.pillarModel(BlocksAS.MARBLE_PILLAR.get(), BlockMarblePillar.PILLAR_TYPE,
                BlockMarblePillar.PillarType.MIDDLE,
                BlockMarblePillar.PillarType.TOP,
                BlockMarblePillar.PillarType.BOTTOM);
        this.simpleBlockState(BlocksAS.MARBLE_RAW.get());
        this.simpleBlockState(BlocksAS.MARBLE_RUNED.get());
        this.simpleSlabs(BlocksAS.MARBLE_SLAB.get(), model(key(BlocksAS.MARBLE_BRICKS.get())));
        this.simpleStairs(BlocksAS.MARBLE_STAIRS.get());

        this.simpleBlockState(BlocksAS.BLACK_MARBLE_ARCH.get());
        this.simpleBlockState(BlocksAS.BLACK_MARBLE_BRICKS.get());
        this.simpleBlockState(BlocksAS.BLACK_MARBLE_CHISELED.get());
        this.simpleBlockState(BlocksAS.BLACK_MARBLE_ENGRAVED.get());
        this.pillarModel(BlocksAS.BLACK_MARBLE_PILLAR.get(), BlockBlackMarblePillar.PILLAR_TYPE,
                BlockBlackMarblePillar.PillarType.MIDDLE,
                BlockBlackMarblePillar.PillarType.TOP,
                BlockBlackMarblePillar.PillarType.BOTTOM);
        this.simpleBlockState(BlocksAS.BLACK_MARBLE_RAW.get());
        this.simpleBlockState(BlocksAS.BLACK_MARBLE_RUNED.get());
        this.simpleSlabs(BlocksAS.BLACK_MARBLE_SLAB.get(), model(key(BlocksAS.BLACK_MARBLE_BRICKS.get())));
        this.simpleStairs(BlocksAS.BLACK_MARBLE_STAIRS.get());

        this.simpleBlockState(BlocksAS.INFUSED_WOOD.get());
        this.simpleBlockState(BlocksAS.INFUSED_WOOD_ARCH.get());
        this.pillarModel(BlocksAS.INFUSED_WOOD_COLUMN.get(), BlockInfusedWoodColumn.PILLAR_TYPE,
                BlockInfusedWoodColumn.PillarType.MIDDLE,
                BlockInfusedWoodColumn.PillarType.TOP,
                BlockInfusedWoodColumn.PillarType.BOTTOM);
        this.simpleBlockState(BlocksAS.INFUSED_WOOD_ENGRAVED.get());
        this.simpleBlockState(BlocksAS.INFUSED_WOOD_ENRICHED.get());
        this.simpleBlockState(BlocksAS.INFUSED_WOOD_INFUSED.get());
        this.simpleBlockState(BlocksAS.INFUSED_WOOD_PLANKS.get());
        this.simpleSlabs(BlocksAS.INFUSED_WOOD_SLAB.get(), model(key(BlocksAS.INFUSED_WOOD_PLANKS.get())));
        this.simpleStairs(BlocksAS.INFUSED_WOOD_STAIRS.get());

        this.multiLayerBlockState(BlocksAS.AQUAMARINE_SAND_ORE.get());
        this.multiLayerBlockState(BlocksAS.ROCK_CRYSTAL_ORE.get());
        this.multiLayerBlockState(BlocksAS.STARMETAL_ORE.get());
        this.simpleBlockState(BlocksAS.STARMETAL.get());
        this.simpleBlockState(BlocksAS.GLOW_FLOWER.get());

        this.multiLayerBlockState(BlocksAS.SPECTRAL_RELAY.get());
        this.simpleBlockState(BlocksAS.ALTAR_DISCOVERY.get());
        this.simpleBlockState(BlocksAS.ALTAR_ATTUNEMENT.get());
        this.simpleBlockState(BlocksAS.ALTAR_CONSTELLATION.get());
        this.simpleBlockState(BlocksAS.ALTAR_RADIANCE.get());
        this.simpleBlockState(BlocksAS.ATTUNEMENT_ALTAR.get());
        this.allStateSuffixMultiLayerModel(BlocksAS.CELESTIAL_CRYSTAL_CLUSTER.get());
        this.allStateSuffixMultiLayerModel(BlocksAS.GEM_CRYSTAL_CLUSTER.get());
        this.multiLayerBlockState(BlocksAS.ROCK_COLLECTOR_CRYSTAL.get());
        this.multiLayerBlockState(BlocksAS.CELESTIAL_COLLECTOR_CRYSTAL.get());
        this.getVariantBuilder(BlocksAS.LENS.get())
                .partialState().with(BlockLens.PLACED_AGAINST, Direction.UP)
                    .addModels(new ConfiguredModel(model(AstralSorcery.key("lens_base")), 180, 0, false))
                .partialState().with(BlockLens.PLACED_AGAINST, Direction.DOWN)
                    .addModels(new ConfiguredModel(model(AstralSorcery.key("lens_base")), 0, 0, false))
                .partialState().with(BlockLens.PLACED_AGAINST, Direction.NORTH)
                    .addModels(new ConfiguredModel(model(AstralSorcery.key("lens_base")), 90, 180, false))
                .partialState().with(BlockLens.PLACED_AGAINST, Direction.SOUTH)
                    .addModels(new ConfiguredModel(model(AstralSorcery.key("lens_base")), 90, 0, false))
                .partialState().with(BlockLens.PLACED_AGAINST, Direction.EAST)
                    .addModels(new ConfiguredModel(model(AstralSorcery.key("lens_base")), 90, 270, false))
                .partialState().with(BlockLens.PLACED_AGAINST, Direction.WEST)
                    .addModels(new ConfiguredModel(model(AstralSorcery.key("lens_base")), 90, 90, false));

        ResourceLocation prism = key(BlocksAS.PRISM.get());
        ResourceLocation prismColored = suffixPath(prism, "_colored");
        this.getMultipartBuilder(BlocksAS.PRISM.get())
                .part().modelFile(multiLayerModel(prism)).rotationX(180).addModel().condition(BlockPrism.PLACED_AGAINST, Direction.UP).end()
                .part().modelFile(multiLayerModel(prismColored)).rotationX(180).addModel().condition(BlockPrism.PLACED_AGAINST, Direction.UP).condition(BlockPrism.HAS_COLORED_LENS, true).end()
                .part().modelFile(multiLayerModel(prism)).addModel().condition(BlockPrism.PLACED_AGAINST, Direction.DOWN).end()
                .part().modelFile(multiLayerModel(prismColored)).addModel().condition(BlockPrism.PLACED_AGAINST, Direction.DOWN).condition(BlockPrism.HAS_COLORED_LENS, true).end()
                .part().modelFile(multiLayerModel(prism)).rotationX(90).rotationY(180).addModel().condition(BlockPrism.PLACED_AGAINST, Direction.NORTH).end()
                .part().modelFile(multiLayerModel(prismColored)).rotationX(90).rotationY(180).addModel().condition(BlockPrism.PLACED_AGAINST, Direction.NORTH).condition(BlockPrism.HAS_COLORED_LENS, true).end()
                .part().modelFile(multiLayerModel(prism)).rotationX(90).addModel().condition(BlockPrism.PLACED_AGAINST, Direction.SOUTH).end()
                .part().modelFile(multiLayerModel(prismColored)).rotationX(90).addModel().condition(BlockPrism.PLACED_AGAINST, Direction.SOUTH).condition(BlockPrism.HAS_COLORED_LENS, true).end()
                .part().modelFile(multiLayerModel(prism)).rotationX(90).rotationY(270).addModel().condition(BlockPrism.PLACED_AGAINST, Direction.EAST).end()
                .part().modelFile(multiLayerModel(prismColored)).rotationX(90).rotationY(270).addModel().condition(BlockPrism.PLACED_AGAINST, Direction.EAST).condition(BlockPrism.HAS_COLORED_LENS, true).end()
                .part().modelFile(multiLayerModel(prism)).rotationX(90).rotationY(90).addModel().condition(BlockPrism.PLACED_AGAINST, Direction.WEST).end()
                .part().modelFile(multiLayerModel(prismColored)).rotationX(90).rotationY(90).addModel().condition(BlockPrism.PLACED_AGAINST, Direction.WEST).condition(BlockPrism.HAS_COLORED_LENS, true).end();

        this.simpleBlock(BlocksAS.REFRACTION_TABLE.get(), this.modelAS("refraction_table_particle"));
        this.multiLayerBlockState(BlocksAS.RITUAL_LINK.get());
        this.multiLayerBlockState(BlocksAS.RITUAL_PEDESTAL.get());
        this.multiLayerBlockState(BlocksAS.ILLUMINATOR.get());
        this.multiLayerBlockState(BlocksAS.INFUSER.get());
        this.simpleBlockState(BlocksAS.CHALICE.get());
        this.simpleBlockState(BlocksAS.TELESCOPE.get());
        this.simpleBlockState(BlocksAS.OBSERVATORY.get());
        this.simpleBlockState(BlocksAS.WELL.get());
        this.simpleBlockState(BlocksAS.TREE_BEACON.get());
        this.simpleBlock(BlocksAS.TREE_BEACON_COMPONENT.get(), this.modelNothing());
        this.multiLayerBlockState(BlocksAS.CELESTIAL_GATEWAY.get());
        this.simpleBlockState(BlocksAS.FOUNTAIN.get());
        this.multiLayerBlockState(BlocksAS.FOUNTAIN_PRIME_LIQUID.get());
        this.multiLayerBlockState(BlocksAS.FOUNTAIN_PRIME_VORTEX.get());
        this.multiLayerBlockState(BlocksAS.FOUNTAIN_PRIME_ORE.get());

        this.getVariantBuilder(BlocksAS.FLARE_LIGHT.get()).forAllStates(state -> ArrayUtils.toArray(new ConfiguredModel(this.modelNothing())));
        this.simpleBlock(BlocksAS.TRANSLUCENT_BLOCK.get(), this.modelNothing());
        this.simpleBlock(BlocksAS.VANISHING.get(), this.modelNothing());
        this.getVariantBuilder(BlocksAS.STRUCTURAL.get())
                .partialState().with(BlockStructural.BLOCK_TYPE, BlockStructural.BlockType.TELESCOPE)
                .addModels(new ConfiguredModel(model(key(BlocksAS.TELESCOPE.get()))))
                .partialState().with(BlockStructural.BLOCK_TYPE, BlockStructural.BlockType.DUMMY)
                .addModels(new ConfiguredModel(modelNothing()));
    }

    private <T extends Comparable<T>> void pillarModel(Block b, Property<T> pillarType, T middle, T top, T bottom) {
        ResourceLocation key = key(b);
        this.getVariantBuilder(b)
                .partialState().with(pillarType, middle).addModels(new ConfiguredModel(model(key)))
                .partialState().with(pillarType, top).addModels(new ConfiguredModel(model(suffixPath(key, "_top"))))
                .partialState().with(pillarType, bottom).addModels(new ConfiguredModel(model(suffixPath(key, "_bottom"))));
    }

    private <T extends Comparable<T>> void allStateSuffixModel(Block b) {
        Collection<Property<?>> properties = b.getStateDefinition().getProperties();
        if (properties.size() != 1) {
            throw new IllegalArgumentException("Can only make path-suffix enumeration for blockstates with exactly 1 property!");
        }

        ResourceLocation key = key(b);
        Property<T> property = (Property<T>) Iterables.getFirst(properties, null);
        VariantBlockStateBuilder builder = this.getVariantBuilder(b);
        for (T value : property.getPossibleValues()) {
            builder.partialState().with(property, value)
                    .addModels(new ConfiguredModel(model(suffixPath(key, "_" + value.toString()))));
        }
    }

    private <T extends Comparable<T>> void allStateSuffixMultiLayerModel(Block b) {
        Collection<Property<?>> properties = b.getStateDefinition().getProperties();
        if (properties.size() != 1) {
            throw new IllegalArgumentException("Can only make path-suffix enumeration for blockstates with exactly 1 property!");
        }

        ResourceLocation key = key(b);
        Property<T> property = (Property<T>) Iterables.getFirst(properties, null);
        VariantBlockStateBuilder builder = this.getVariantBuilder(b);
        for (T value : property.getPossibleValues()) {
            builder.partialState().with(property, value)
                    .addModels(new ConfiguredModel(multiLayerModel(suffixPath(key, "_" + value.toString()))));
        }
    }

    private void simpleSlabs(SlabBlock b, ModelFile doubleSlabModel) {
        ResourceLocation key = key(b);
        this.slabBlock(b, model(key), model(suffixPath(key, "_top")), doubleSlabModel);
    }

    private void simpleStairs(StairBlock b) {
        ResourceLocation key = key(b);
        this.stairsBlock(b, model(key), model(suffixPath(key, "_inner")), model(suffixPath(key, "_outer")));
    }

    @Override
    public void simpleBlock(Block b, ModelFile targetModel) {
        // 1.20.1: Usamos la implementación de Forge o la personalizamos
        // La implementación base de Forge ya hace esto:
        // getVariantBuilder(b).partialState().setModels(new ConfiguredModel(targetModel));
        super.simpleBlock(b, targetModel);
    }

    private void multiLayerBlockState(Block b) {
        // Ahora llamamos a nuestro método corregido
        this.simpleBlock(b, multiLayerModel(key(b)));
    }

    private void simpleBlockState(Block b) {
        // Si quieres usar tu lógica de prefijo 'block/', usa el método corregido
        this.simpleBlock(b, model(key(b)));
    }

    private ModelFile modelNothing() {
        return modelAS("base/nothing");
    }

    private ModelFile modelAS(String name) {
        return model(AstralSorcery.key(name));
    }

    private ResourceLocation key(Block b) {
        return ForgeRegistries.BLOCKS.getKey(b);
    }

    private ModelFile model(ResourceLocation name) {
        return new ModelFile.UncheckedModelFile(prefixPath(name, "block/"));
    }

    private ModelFile multiLayerModel(ResourceLocation name) {
        return new ModelFile.UncheckedModelFile(prefixPath(name, "block/"));
    }
}
