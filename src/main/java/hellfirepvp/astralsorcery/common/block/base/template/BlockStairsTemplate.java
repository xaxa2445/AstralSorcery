/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.block.base.template;

import hellfirepvp.astralsorcery.common.block.base.CustomItemBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;
import java.util.function.Supplier;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: BlockStairsTemplate
 * Created by HellFirePvP
 * Date: 21.07.2019 / 10:34
 */
public class BlockStairsTemplate extends StairBlock implements CustomItemBlock {

    private final Supplier<BlockState> baseStateSupplier;

    // Cambiamos el parámetro a Supplier<BlockState>
    public BlockStairsTemplate(Supplier<BlockState> baseStateSupplier, Properties properties) {
        // Ejecutamos el supplier para el constructor de la superclase.
        // En el ciclo de DeferredRegister de Forge, cuando se evalúa el Supplier del registro,
        // los bloques ya han sido instanciados en los mapas internos, haciendo seguro el .get()
        super(baseStateSupplier.get(), properties);
        this.baseStateSupplier = baseStateSupplier;
    }
}
