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
 * Class: PropertyShape
 * Created by HellFirePvP
 * Date: 02.02.2019 / 17:18
 */
public class PropertyShape extends CrystalProperty {

    ResourceLocation registryName;

    public PropertyShape() {
        super(AstralSorcery.key("shape"));
        this.setRequiredResearch(ResearchProgression.BASIC_CRAFT);

        this.addUsage(ctx -> ctx.uses(USE_TOOL_EFFECTIVENESS.get()));
        this.addModifier(((value, originalValue, propertyLevel, context) -> {
            if (context.uses(USE_TOOL_EFFECTIVENESS.get())) {
                return value * (1.0 + (0.1F * Math.min(propertyLevel, 6)));
            }
            return value;
        }));
        this.addUsage(ctx -> ctx.uses(USE_COLLECTOR_CRYSTAL.get()));
        this.addUsage(ctx -> ctx.uses(USE_RITUAL_EFFECT.get()));
        this.addModifier((value, originalValue, propertyLevel, context) -> {
            if (context.uses(USE_COLLECTOR_CRYSTAL.get()) ||
                    context.uses(USE_RITUAL_EFFECT.get())) {
                return value * (1.0 + (0.25F * propertyLevel));
            }
            return value;
        });
        this.addUsage(ctx -> ctx.uses(USE_LENS_EFFECT.get()));
        this.addModifier(((value, originalValue, propertyLevel, context) -> {
            if (context.uses(USE_LENS_EFFECT.get())) {
                return value * (1.0 + (0.2F * Math.min(propertyLevel, this.getMaxTier())));
            }
            return value;
        }));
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
