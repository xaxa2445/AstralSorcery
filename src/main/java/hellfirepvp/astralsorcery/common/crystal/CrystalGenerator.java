/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.crystal;

import com.google.common.collect.Lists;
import hellfirepvp.astralsorcery.common.lib.RegistriesAS;
import hellfirepvp.astralsorcery.common.registry.RegistryCrystalProperties;
import hellfirepvp.astralsorcery.common.util.MiscUtils;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;


import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

import static hellfirepvp.astralsorcery.common.registry.RegistryCrystalProperties.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: CrystalGenerator
 * Created by HellFirePvP
 * Date: 03.02.2019 / 10:08
 */
public class CrystalGenerator {

    private static final int COUNT_PHYSICAL_PROPERTY_TIERS = 5;
    private static final float CHANCE_PHYSICAL_PROPERTIES = 0.65F;
    private static final List<CrystalProperty> PHYSICAL_PROPERTIES = Lists.newArrayList(
            PROPERTY_SIZE.get(),
            PROPERTY_SHAPE.get(),
            PROPERTY_PURITY.get()
    );

    private static final int COUNT_USAGE_PROPERTY_TIERS = 4;
    private static final float CHANCE_USAGE_PROPERTIES = 0.55F;
    private static final List<CrystalProperty> USAGE_PROPERTIES = Lists.newArrayList(
            PROPERTY_TOOL_DURABILITY.get(),
            PROPERTY_TOOL_EFFICIENCY.get(),

            PROPERTY_RITUAL_RANGE.get(),
            PROPERTY_RITUAL_EFFECT.get(),
            PROPERTY_COLLECTOR_COLLECTION_RATE.get()
    );

    private static final Random RAND = new Random();

    @Nonnull
    public static CrystalAttributes upgradeProperties(ItemStack stack) {
        return upgradeProperties(stack, RAND);
    }

    @Nonnull
    public static CrystalAttributes upgradeProperties(ItemStack stack, Random random) {
        if (!(stack.getItem() instanceof CrystalAttributeItem)) {
            return generateNewAttributes(stack, random);
        }
        CrystalAttributes attr = ((CrystalAttributeItem) stack.getItem()).getAttributes(stack);
        if (attr == null) {
            return generateNewAttributes(stack, random);
        }
        if (!(stack.getItem() instanceof CrystalAttributeGenItem)) {
            return attr; //Can't upgrade 'to' something then.
        }
        int existing = attr.getTotalTierLevel();
        int expected = Mth.clamp(existing + 1,
                ((CrystalAttributeGenItem) stack.getItem()).getGeneratedPropertyTiers(),
                ((CrystalAttributeGenItem) stack.getItem()).getMaxPropertyTiers());
        int generate = expected - attr.getTotalTierLevel();

        CrystalAttributes.Builder builder = CrystalAttributes.Builder.newBuilder(false);
        builder.addAll(attr);
        for (int i = 0; i < generate; i++) {
            // Creamos la lista temporal mapeando los RegistryObject a sus instancias reales
            Collection<CrystalProperty> remaining = RegistryCrystalProperties.PROPERTIES_REGISTER.getEntries().stream()
                    .map(net.minecraftforge.registries.RegistryObject::get)
                    .collect(java.util.stream.Collectors.toCollection(java.util.ArrayList::new));

            while (!addRandomProperty(builder, remaining, random)) {}
        }

        return builder.build();
    }

    @Nullable
    public static CrystalProperty getRandomProperty() {
        return getRandomProperty((RandomSource) RAND);
    }

    @Nullable
    public static CrystalProperty getRandomProperty(RandomSource random) {
        if (random.nextFloat() <= CHANCE_PHYSICAL_PROPERTIES) {
            return MiscUtils.getRandomEntry(PHYSICAL_PROPERTIES, random);
        }
        if (random.nextFloat() <= CHANCE_USAGE_PROPERTIES) {
            return MiscUtils.getRandomEntry(USAGE_PROPERTIES, random);
        }

        Collection<CrystalProperty> remaining = RegistryCrystalProperties.PROPERTIES_REGISTER.getEntries().stream()
                .map(net.minecraftforge.registries.RegistryObject::get)
                .collect(java.util.stream.Collectors.toCollection(java.util.ArrayList::new));
        remaining.removeAll(USAGE_PROPERTIES);
        remaining.removeAll(PHYSICAL_PROPERTIES);
        return MiscUtils.getRandomEntry(remaining, random);
    }

    @Nonnull
    public static CrystalAttributes generateNewAttributes(ItemStack item) {
        return generateNewAttributes(item, RAND);
    }

    @Nonnull
    public static CrystalAttributes generateNewAttributes(ItemStack item, Random random) {
        int toGenerate = 4;
        if (item.getItem() instanceof CrystalAttributeGenItem) {
            toGenerate = ((CrystalAttributeGenItem) item.getItem()).getGeneratedPropertyTiers();
        }
        CrystalAttributes.Builder attrBuilder = CrystalAttributes.Builder.newBuilder(false);

        int totalAdded = 0;
        for (int x = 0; x < COUNT_PHYSICAL_PROPERTY_TIERS; x++) {
            if (totalAdded >= toGenerate) {
                break;
            }
            if (random.nextFloat() <= CHANCE_PHYSICAL_PROPERTIES) {
                while (!addRandomProperty(attrBuilder, PHYSICAL_PROPERTIES, random)) {}
                totalAdded++;
            }
        }
        for (int x = 0; x < COUNT_USAGE_PROPERTY_TIERS; x++) {
            if (totalAdded >= toGenerate) {
                break;
            }
            if (random.nextFloat() <= CHANCE_USAGE_PROPERTIES) {
                while (!addRandomProperty(attrBuilder, USAGE_PROPERTIES, random)) {}
                totalAdded++;
            }
        }

        Collection<CrystalProperty> remaining = RegistryCrystalProperties.PROPERTIES_REGISTER.getEntries().stream()
                .map(net.minecraftforge.registries.RegistryObject::get)
                .collect(java.util.stream.Collectors.toCollection(java.util.ArrayList::new));

        remaining.removeAll(USAGE_PROPERTIES);
        remaining.removeAll(PHYSICAL_PROPERTIES);
        while (totalAdded < toGenerate) {
            while (!addRandomProperty(attrBuilder, remaining, random)) {}
            totalAdded++;
        }

        return attrBuilder.build();
    }

    private static boolean addRandomProperty(CrystalAttributes.Builder builder, Collection<CrystalProperty> properties,
                                             Random random) {
        List<CrystalProperty> existing = builder.getProperties();
        existing.removeIf(o -> !properties.contains(o));
        existing.removeIf(property -> builder.getPropertyLvl(property, 0) >= property.getMaxTier());
        CrystalProperty propExisting = MiscUtils.getRandomEntry(existing, (RandomSource) random);
        CrystalProperty prop = (random.nextFloat() <= 0.85F && propExisting != null) ? propExisting :
                MiscUtils.getRandomEntry(properties, (RandomSource) random);
        int existingLvl = builder.getPropertyLvl(prop, 0);
        if (existingLvl < prop.getMaxTier()) {
            builder.addProperty(prop, 1);
            return true;
        }
        return false;
    }

}
