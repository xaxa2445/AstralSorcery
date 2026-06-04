/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.data.research.PlayerProgress;
import hellfirepvp.astralsorcery.common.lib.PerkAttributeTypesAS;
import hellfirepvp.astralsorcery.common.perk.PerkConverter;
import hellfirepvp.astralsorcery.common.perk.modifier.PerkAttributeModifier;
import hellfirepvp.astralsorcery.common.perk.type.ModifierType;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static hellfirepvp.astralsorcery.common.lib.PerkCustomModifiersAS.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryPerkCustomModifiers
 * Created by HellFirePvP
 * Date: 14.08.2020 / 17:11
 */
public class RegistryPerkCustomModifiers {

    private RegistryPerkCustomModifiers() {}

    // 1. ResourceKey de la base de datos de nuestros modificadores personalizados
    public static final ResourceKey<Registry<PerkAttributeModifier>> KEY_PERK_ATTRIBUTE_MODIFIERS =
            ResourceKey.createRegistryKey(AstralSorcery.key("perk_attribute_modifiers"));

    // 2. El DeferredRegister maestro enganchado al bus de Forge
    public static final DeferredRegister<PerkAttributeModifier> REGISTER =
            DeferredRegister.create(KEY_PERK_ATTRIBUTE_MODIFIERS, AstralSorcery.MODID);

    private static final List<PerkAttributeModifier> EFFECTS = new ArrayList<>();

    public static void addModifier(PerkAttributeModifier effect) {
        EFFECTS.add(effect);
    }

    public static Collection<PerkAttributeModifier> getModifier() {
        return Collections.unmodifiableCollection(EFFECTS);
    }

    public static final RegistryObject<PerkAttributeModifier> FOCUS_GELU = REGISTER.register("focus_gelu", () ->
            new PerkAttributeModifier(AstralSorcery.key("focus_gelu"),
                    () -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_PERK_EFFECT.get(), ModifierType.ADDED_MULTIPLY, 0.02F) {
                @Override
                protected void initModifier() {
                    super.initModifier();
                    this.setAbsolute();
                }

                @Override
                public float getValue(Player player, PlayerProgress progress) {
                    return getRawValue() * progress.getPerkData().getEffectGrantingPerks().size();
                }

                @Override
                public boolean hasDisplayString() {
                    return false;
                }
            });

    // Foco Ulteria: Incrementa la experiencia ganada basado en tus puntos de perks disponibles sin gastar
    public static final RegistryObject<PerkAttributeModifier> FOCUS_ULTERIA = REGISTER.register("focus_ulteria", () ->
            new PerkAttributeModifier(AstralSorcery.key("focus_ulteria"),
                    () -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_PERK_EXP.get(), ModifierType.STACKING_MULTIPLY, 1F + 0.05F) {
                @Override
                protected void initModifier() {
                    super.initModifier();
                    this.setAbsolute();
                }

                @Override
                public float getValue(Player player, PlayerProgress progress) {
                    // 1.20.1: Usamos player.level().isClientSide() en sustitución de accesos antiguos de mundos
                    LogicalSide side = player.level().isClientSide() ? LogicalSide.CLIENT : LogicalSide.SERVER;
                    return 1F + (0.05F * progress.getPerkData().getAvailablePerkPoints(player, side));
                }

                @Override
                public boolean hasDisplayString() {
                    return false;
                }
            });

    // Foco Vorux: Variante matemática del incremento de efecto estelar
    public static final RegistryObject<PerkAttributeModifier> FOCUS_VORUX = REGISTER.register("focus_vorux", () ->
            new PerkAttributeModifier(AstralSorcery.key("focus_vorux"),
                    () -> RegistryPerkAttributeTypes.ATTR_TYPE_INC_PERK_EFFECT.get(), ModifierType.ADDED_MULTIPLY, 0.01F) {
                @Override
                protected void initModifier() {
                    super.initModifier();
                    this.setAbsolute();
                }

                @Override
                public float getValue(Player player, PlayerProgress progress) {
                    return getRawValue() * progress.getPerkData().getEffectGrantingPerks().size();
                }

                @Override
                public boolean hasDisplayString() {
                    return false;
                }
            });

    public static void register(IEventBus modEventBus) {
        REGISTER.register(modEventBus);
    }
}
