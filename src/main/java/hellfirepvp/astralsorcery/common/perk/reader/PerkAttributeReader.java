/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.perk.reader;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.perk.PerkAttributeMap;
import hellfirepvp.astralsorcery.common.perk.type.ModifierType;
import hellfirepvp.astralsorcery.common.perk.type.PerkAttributeType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.LogicalSide;

import java.text.DecimalFormat;
import java.util.function.Supplier;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PerkAttributeReader
 * Created by HellFirePvP
 * Date: 09.08.2019 / 07:47
 */
public abstract class PerkAttributeReader {

    private static final DecimalFormat percentageFormat = new DecimalFormat("0.00");

    private final Supplier<PerkAttributeType> type; // Cambiado a Supplier
    private final ResourceLocation id;

    /**
     * Create a new attribute reader for a specific attribute type.
     * See {@link PerkAttributeType#getReader()} for the default usage
     *
     * @param type the type this reader correlates with.
     */
    protected PerkAttributeReader(String name, java.util.function.Supplier<PerkAttributeType> type) {
        // --- PROTECCIÓN PARA EL CONSTRUCTOR ---
        if (name == null || type == null) {
            this.id = hellfirepvp.astralsorcery.AstralSorcery.key("none");
            this.type = () -> null;
            return;
        }
        this.id = hellfirepvp.astralsorcery.AstralSorcery.key(name);
        this.type = type;
    }

    /**
     * Get the type this reader parses
     * @return the type
     */

    public PerkAttributeType getAttributeType() {
        return type.get();
    }
    public final PerkAttributeType getType() {
        return type.get();
    }

    public ResourceLocation getRegistryName() {
        return id;
    }

    /**
     * Returns a string representation of the current attribute.
     *
     * Return string should be the currently active value, properly formatted as
     * percentage or flat value depending on its representation.
     *
     * @param statMap The player's current stat map
     * @param player The player
     * @return A string representation of the attribute's value
     */
    @OnlyIn(Dist.CLIENT)
    public abstract PerkStatistic getStatistics(PerkAttributeMap statMap, Player player);

    /**
     * Return the default value the perks or other things scale off of.
     *
     * @param statMap The player's current stat map
     * @param player The player
     * @param side The current side
     * @return The default value as it would be without any modifiers.
     */
    public abstract double getDefaultValue(PerkAttributeMap statMap, Player player, LogicalSide side);

    /**
     * Return the modifier (multiplier or addition) for the given mode.
     *
     * @param statMap The player's current stat map
     * @param player The player
     * @param side The current side
     * @param mode The mode to get the modifier for
     * @return The currently applying modifier value for the given mode.
     */
    public abstract double getModifierValueForMode(PerkAttributeMap statMap, Player player, LogicalSide side,
                                                   ModifierType mode);

    public static String formatDecimal(double decimal) {
        return percentageFormat.format(decimal);
    }

    public static final class Empty extends PerkAttributeReader {
        public Empty() {
            // Pasamos null para activar el bloque de seguridad
            super(null, null);
        }

        @Override
        @OnlyIn(Dist.CLIENT)
        public PerkStatistic getStatistics(PerkAttributeMap statMap, Player player) {
            return null; // O una estadística vacía si tienes la clase
        }

        @Override
        public double getDefaultValue(PerkAttributeMap statMap, Player player, LogicalSide side) {
            return 0;
        }

        @Override
        public double getModifierValueForMode(PerkAttributeMap statMap, Player player, LogicalSide side, ModifierType mode) {
            return 0;
        }
    }

}
