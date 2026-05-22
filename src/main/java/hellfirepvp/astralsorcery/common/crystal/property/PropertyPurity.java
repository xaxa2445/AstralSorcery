/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.crystal.property;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.crystal.CrystalProperty;
import hellfirepvp.astralsorcery.common.data.research.ResearchProgression;
import net.minecraft.resources.ResourceLocation;

import static hellfirepvp.astralsorcery.common.registry.RegistryCrystalPropertyUsages.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: PropertyPurity
 * Created by HellFirePvP
 * Date: 02.02.2019 / 16:30
 */
public class PropertyPurity extends CrystalProperty {

    private ResourceLocation registryName;

    public PropertyPurity() {
        super(AstralSorcery.key("purity"));
        this.setRequiredResearch(ResearchProgression.BASIC_CRAFT);

        this.addUsage(ctx -> ctx.uses(USE_LENS_TRANSFER.get()));
        this.addModifier((value, originalValue, propertyLevel, context) ->
                context.withUse(USE_LENS_TRANSFER.get(), value, () -> value * (1.0 + ((1.0 / 6.0) * propertyLevel))));
        this.addUsage(ctx -> ctx.uses(USE_COLLECTOR_CRYSTAL.get()));
        this.addUsage(ctx -> ctx.uses(USE_RITUAL_EFFECT.get()));
        this.addUsage(ctx -> ctx.uses(USE_RITUAL_RANGE.get()));
        this.addModifier((value, originalValue, propertyLevel, context) -> {
            if (context.uses(USE_COLLECTOR_CRYSTAL.get()) ||
                    context.uses(USE_RITUAL_EFFECT.get()) ||
                    context.uses(USE_RITUAL_RANGE.get())) {
                return value * (1.0 + (0.4 * propertyLevel));
            }
            return value;
        });
    }

    @Override
    public int getMaxTier() {
        return 2;
    }

    @Override
    public void setRegistryName(ResourceLocation id) {
        this.registryName = id;
    }

    @Override
    public ResourceLocation getRegistryName() {
        return this.registryName;
    }
}
