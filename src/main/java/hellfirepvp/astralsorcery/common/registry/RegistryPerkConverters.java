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
import hellfirepvp.astralsorcery.common.perk.node.focus.KeyGelu;
import hellfirepvp.astralsorcery.common.perk.reader.PerkAttributeReader;
import hellfirepvp.astralsorcery.common.perk.source.ModifierSource;
import hellfirepvp.astralsorcery.common.perk.type.ModifierType;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryPerkConverters
 * Created by HellFirePvP
 * Date: 14.08.2020 / 16:01
 */
public class RegistryPerkConverters {

    private RegistryPerkConverters() {}

    // 1. ResourceKey de la base de datos de nuestros convertidores personalizados
    public static final ResourceKey<Registry<PerkConverter>> KEY_PERK_ATTRIBUTE_CONVERTERS =
            ResourceKey.createRegistryKey(AstralSorcery.key("perk_attribute_converters"));

    // 2. El DeferredRegister maestro enganchado al bus de Forge
    public static final DeferredRegister<PerkConverter> REGISTER =
            DeferredRegister.create(KEY_PERK_ATTRIBUTE_CONVERTERS, AstralSorcery.MODID);

    private static final List<PerkConverter> EFFECTS = new ArrayList<>();

    public static void addConverter(PerkConverter effect) {
        EFFECTS.add(effect);
    }

    public static Collection<PerkConverter> getConverter() {
        return Collections.unmodifiableCollection(EFFECTS);
    }

    public static final RegistryObject<PerkConverter> IDENTITY = REGISTER.register("identity", () ->
            new PerkConverter(AstralSorcery.key("identity")) {
                @Nonnull
                @Override
                public PerkAttributeModifier convertModifier(Player player, PlayerProgress progress, PerkAttributeModifier modifier, @Nullable ModifierSource owningSource) {
                    return modifier;
                }
            });

    public static final RegistryObject<PerkConverter> FOCUS_ALCARA = REGISTER.register("focus_alcara", () ->
            new PerkConverter(AstralSorcery.key("focus_alcara")) {
                @Nonnull
                @Override
                public PerkAttributeModifier convertModifier(Player player, PlayerProgress progress, PerkAttributeModifier modifier, @Nullable ModifierSource owningSource) {
                    // Comparamos IDs en lugar de objetos vivos
                    if (modifier.getAttributeType().getID().equals(AstralSorcery.key("miningsize"))) {
                        return modifier.convertModifier(RegistryPerkAttributeTypes.ATTR_TYPE_INC_PERK_EFFECT.get(), modifier.getMode(), modifier.getValue(player, progress));
                    }
                    return modifier;
                }
            });

    public static final RegistryObject<PerkConverter> FOCUS_GELU = REGISTER.register("focus_gelu", () ->
            new PerkConverter(AstralSorcery.key("focus_gelu")) {
                @Nonnull
                @Override
                public PerkAttributeModifier convertModifier(Player player, PlayerProgress progress, PerkAttributeModifier modifier, @Nullable ModifierSource owningSource) {
                    // Comparamos IDs
                    if (modifier.getAttributeType().getID().equals(AstralSorcery.key("perkeffect")) &&
                            owningSource != null && !(owningSource instanceof KeyGelu)) {
                        return modifier.convertModifier(RegistryPerkAttributeTypes.ATTR_TYPE_INC_PERK_EFFECT.get(), ModifierType.STACKING_MULTIPLY, 1F);
                    }
                    return modifier;
                }
            });

    public static void register(IEventBus modEventBus) {
        REGISTER.register(modEventBus);
    }
}
