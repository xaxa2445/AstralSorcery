/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.perk.type;

import com.google.common.collect.Maps;
import hellfirepvp.astralsorcery.common.lib.RegistriesAS;
import hellfirepvp.astralsorcery.common.perk.modifier.PerkAttributeModifier;
import hellfirepvp.astralsorcery.common.perk.reader.PerkAttributeReader;
import hellfirepvp.astralsorcery.common.perk.source.ModifierSource; // Corregido typo ModifierSfource
import hellfirepvp.astralsorcery.common.registry.RegistryPerkAttributeReaders;
import hellfirepvp.astralsorcery.common.registry.RegistryPerkAttributeTypes;
import hellfirepvp.astralsorcery.common.util.ReadWriteLockable;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.LogicalSide;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.*;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PerkAttributeType
 * Created by HellFirePvP
 * Date: 08.08.2019 / 16:56
 */
public class PerkAttributeType implements ReadWriteLockable {

    protected static final RandomSource rand = RandomSource.create();
    protected ResourceLocation registryName;

    //May be used by subclasses to more efficiently track who's got a perk applied
    private final Map<LogicalSide, Set<UUID>> applicationCache = Maps.newHashMap();
    private final ReadWriteLock accessLock = new ReentrantReadWriteLock(true);
    private final boolean isOnlyMultiplicative;

    protected PerkAttributeType(ResourceLocation key) {
        this(key, false);
    }

    protected PerkAttributeType(ResourceLocation key, boolean isMultiplicative) {
        // --- PROTECCIÓN PARA EL CONSTRUCTOR ---
        if (key == null) {
            this.registryName = hellfirepvp.astralsorcery.AstralSorcery.key("none");
            this.isOnlyMultiplicative = false;
            return;
        }

        this.registryName = key;
        this.isOnlyMultiplicative = isMultiplicative;

        this.init();
        this.attachListeners(MinecraftForge.EVENT_BUS);
    }

    public ResourceLocation getID() {
        return this.getRegistryName();
    }

    public PerkAttributeType setRegistryName(ResourceLocation name) {
        this.registryName = name;
        return this;
    }

    public ResourceLocation getRegistryName() {
        return registryName;
    }

    public static PerkAttributeType makeDefault(ResourceLocation name, boolean isMultiplicative) {
        return new PerkAttributeType(name, isMultiplicative);
    }

    public boolean isMultiplicative() {
        return isOnlyMultiplicative;
    }

    public Component getTranslatedName() {
        return Component.translatable(this.getUnlocalizedName());
    }

    public String getUnlocalizedName() {
        return String.format("perk.attribute.%s.%s.name",
                this.getRegistryName().getNamespace(), this.getRegistryName().getPath());
    }

    protected void init() {}

    protected void attachListeners(IEventBus eventBus) {}

    protected LogicalSide getSide(Entity entity) {
        // entityWorld().isRemote() -> level().isClientSide()
        return entity.level().isClientSide() ? LogicalSide.CLIENT : LogicalSide.SERVER;
    }

    @Nullable
    public PerkAttributeReader getReader() {
        ResourceLocation registryName = this.getRegistryName();
        if (registryName == null) return null;

        // 2. Buscamos en las entradas de tu DeferredRegister el lector que coincida con esa ID
        return RegistryPerkAttributeReaders.REGISTER.getEntries().stream()
                .filter(ro -> ro.getId().equals(registryName))
                .map(net.minecraftforge.registries.RegistryObject::get)
                .findFirst()
                .orElse(null);
    }

    @Nonnull
    public PerkAttributeModifier createModifier(float modifier, ModifierType mode) {
        if (isMultiplicative() && mode == ModifierType.ADDITION) {
            throw new IllegalArgumentException("Tried creating addition-modifier for a multiplicative-only modifier!");
        }
        return new PerkAttributeModifier(() -> this, mode, modifier);
    }

    public void onApply(Player player, LogicalSide side, ModifierSource source) {
        this.write(() -> {
            applicationCache.computeIfAbsent(side, s -> new HashSet<>()).add(player.getUUID());
        });
    }

    public void onRemove(Player player, LogicalSide side, boolean removedCompletely, ModifierSource source) {
        if (removedCompletely) {
            this.write(() -> {
                applicationCache.getOrDefault(side, Collections.emptySet()).remove(player.getUUID());
            });
        }
    }

    //Called if no modifiers of this type were applied on the player, but now there is at least 1 added.
    //Called before any modifiers are actually applied!
    public void onModeApply(Player player, ModifierType mode, LogicalSide side) {}

    //Called if no more modifiers of this type are applied on the player.
    //Called after that last modifier is removed!
    public void onModeRemove(Player player, ModifierType mode, LogicalSide side, boolean removedCompletely) {}

    public boolean hasTypeApplied(Player player, LogicalSide side) {
        return this.read(() -> applicationCache.getOrDefault(side, Collections.emptySet()).contains(player.getUUID()));
    }

    private void clear(LogicalSide side) {
        this.write(() -> {
            this.applicationCache.remove(side);
        });
    }

    public static void clearCache(net.minecraftforge.fml.LogicalSide side) {
        // Recorremos las entradas de tu DeferredRegister moderno
        for (net.minecraftforge.registries.RegistryObject<PerkAttributeType> ro : RegistryPerkAttributeTypes.REGISTER.getEntries()) {
            // Extraemos el objeto real y ejecutamos su limpieza de caché
            ro.get().clear(side);
        }
    }

    @Override
    public ReadWriteLock getLock() {
        return this.accessLock;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PerkAttributeType that = (PerkAttributeType) o;
        return Objects.equals(this.getRegistryName(), that.getRegistryName());
    }

    @Override
    public int hashCode() {
        return this.getRegistryName().hashCode();
    }

    public static final class Empty extends PerkAttributeType {
        public Empty() {
            super(null);
        }

        @Override
        public void onApply(Player player, LogicalSide side, ModifierSource source) {
            // No hacer nada
        }

        @Override
        @Nullable
        public PerkAttributeReader getReader() {
            return null;
        }
    }
}
