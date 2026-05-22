/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.structure.types;

import hellfirepvp.astralsorcery.common.util.data.Vector3;
import hellfirepvp.observerlib.api.ChangeSubscriber;
import hellfirepvp.observerlib.api.ObserverHelper;
import hellfirepvp.observerlib.api.util.BlockArray;
import hellfirepvp.observerlib.common.change.ChangeObserverStructure;
import hellfirepvp.observerlib.common.change.ObserverProviderStructure;
import net.minecraft.core.BlockPos; // IMPORTANTE: net.minecraft.core
import net.minecraft.network.chat.Component; // ITextComponent -> Component
import net.minecraft.resources.ResourceLocation; // net.minecraft.util -> net.minecraft.resources
import net.minecraft.world.level.Level; // net.minecraft.world -> net.minecraft.world.level
import javax.annotation.Nullable;
import java.util.function.Supplier;

import javax.annotation.Nullable;
import java.util.function.Supplier;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: StructureType
 * Created by HellFirePvP
 * Date: 30.05.2019 / 15:07
 */
public class StructureType  {

    private final ResourceLocation name;
    private final Supplier<?> structureSupplier;

    public StructureType(ResourceLocation name, Supplier<?> structureSupplier) {
        this.name = name != null ? name : hellfirepvp.astralsorcery.AstralSorcery.key("none");
        this.structureSupplier = structureSupplier;
    }

    public BlockArray getStructure() {
        if (this.structureSupplier == null) {
            return new BlockArray();
        }

        Object obj = this.structureSupplier.get();
        // Cuando Astral Sorcery pida la estructura en caliente durante el juego,
        // evaluamos y casteamos de forma segura el objeto real (que siempre será un BlockArray)
        if (obj instanceof BlockArray) {
            return (BlockArray) obj;
        }
        return new BlockArray();
    }

    public Component getDisplayName() {
        return Component.translatable(String.format("structure.%s.%s.name", name.getNamespace(), name.getPath()));
    }

    public ChangeSubscriber<ChangeObserverStructure> observe(Level world, BlockPos pos) {
        return ObserverHelper.getHelper().observeArea(world, pos, new ObserverProviderStructure(getRegistryName()));
    }


    public final StructureType setRegistryName(ResourceLocation name) {
        return this;
    }

    @Nullable
    public ResourceLocation getRegistryName() {
        return this.name;
    }

    public Class<StructureType> getRegistryType() {
        return StructureType.class;
    }

    public static final class Empty extends StructureType {
        public Empty() {
            // Pasamos null en ambos campos para identificar que es la versión de registro
            super(null, null);
        }

        @Override
        public BlockArray getStructure() {
            return new BlockArray(); // Estructura vacía
        }

        @Override
        public ChangeSubscriber<ChangeObserverStructure> observe(Level world, BlockPos pos) {
            return null; // El observador vacío no hace nada
        }
    }
}
