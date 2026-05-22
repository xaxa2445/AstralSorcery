/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.structure;

import hellfirepvp.astralsorcery.common.block.marble.BlockMarblePillar;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.lib.StructureTypesAS;
import hellfirepvp.astralsorcery.common.registry.RegistryFluids;
import hellfirepvp.astralsorcery.common.registry.RegistryStructureTypes;
import hellfirepvp.astralsorcery.common.tile.TileCollectorCrystal;
import hellfirepvp.observerlib.api.block.MatchableState;
import hellfirepvp.observerlib.api.block.SimpleMatchableBlock;
import hellfirepvp.observerlib.api.util.PatternBlockArray;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nonnull;
import java.util.Map;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PatternEnhancedCollectorCrystal
 * Created by HellFirePvP
 * Date: 10.08.2019 / 23:13
 */
public class PatternEnhancedCollectorCrystal extends PatternBlockArray {

    private boolean initialized = false; // Control de ingeniería para carga única

    public PatternEnhancedCollectorCrystal() {
        super(RegistryStructureTypes.PTYPE_ENHANCED_COLLECTOR_CRYSTAL.get().getRegistryName());

    }

    @Override
    @Nonnull
    public Map<BlockPos, MatchableState> getContents() {
        if (!initialized) {
            // Verificamos que los bloques de Astral ya existan en Forge
            if (BlocksAS.MARBLE_CHISELED.isPresent() && RegistryFluids.LIQUID_STARLIGHT_BLOCK.isPresent()) {
                makeStructure();
                initialized = true;
            }
        }
        return super.getContents();
    }

    private void makeStructure() {

        if (!BlocksAS.MARBLE_CHISELED.isPresent() || !RegistryFluids.LIQUID_STARLIGHT_BLOCK.isPresent()) {
            return;
        }

        BlockState chiseled = BlocksAS.MARBLE_CHISELED.get().defaultBlockState();
        BlockState raw = BlocksAS.MARBLE_RAW.get().defaultBlockState();
        BlockState runed = BlocksAS.MARBLE_RUNED.get().defaultBlockState();
        BlockState engraved = BlocksAS.MARBLE_ENGRAVED.get().defaultBlockState();

        addBlockCube(raw, -1, -5, -1, 1, -5, 1);
        for (int xx = -1; xx <= 1; xx++) {
            for (int zz = -1; zz <= 1; zz++) {
                for (int yy = -1; yy <= 1; yy++) {
                    this.addBlock(MatchableState.REQUIRES_AIR, xx, yy, zz);
                }
            }
        }
        for (BlockPos offset : TileCollectorCrystal.OFFSETS_LIQUID_STARLIGHT) {
            addBlock(RegistryFluids.LIQUID_STARLIGHT_BLOCK.get().defaultBlockState(), offset.getX(), offset.getY(), offset.getZ());
        }

        addBlock(BlocksAS.CELESTIAL_COLLECTOR_CRYSTAL.get().defaultBlockState(), 0, 0, 0);

        addBlock(chiseled, 0, -2, 0);
        addBlock(getPillarState(BlockMarblePillar.PillarType.MIDDLE), 0, -3, 0);
        addBlock(engraved, 0, -4, 0);

        addBlock(chiseled, -2, -4, -2);
        addBlock(chiseled, -2, -4,  2);
        addBlock(chiseled,  2, -4,  2);
        addBlock(chiseled,  2, -4, -2);
        addBlock(engraved, -2, -3, -2);
        addBlock(engraved, -2, -3,  2);
        addBlock(engraved,  2, -3,  2);
        addBlock(engraved,  2, -3, -2);

        addBlock(runed, -2, -4, -1);
        addBlock(runed, -2, -4,  0);
        addBlock(runed, -2, -4,  1);
        addBlock(runed,  2, -4, -1);
        addBlock(runed,  2, -4,  0);
        addBlock(runed,  2, -4,  1);
        addBlock(runed, -1, -4, -2);
        addBlock(runed,  0, -4, -2);
        addBlock(runed,  1, -4, -2);
        addBlock(runed, -1, -4,  2);
        addBlock(runed,  0, -4,  2);
        addBlock(runed,  1, -4,  2);
    }

    private MatchableState getPillarState(BlockMarblePillar.PillarType type) {
        return new SimpleMatchableBlock(BlocksAS.MARBLE_PILLAR.get()) {
            @Nonnull
            @Override
            public BlockState getDescriptiveState(long tick) {
                return BlocksAS.MARBLE_PILLAR.get().defaultBlockState().setValue(BlockMarblePillar.PILLAR_TYPE, type);
            }
        };
    }
}
