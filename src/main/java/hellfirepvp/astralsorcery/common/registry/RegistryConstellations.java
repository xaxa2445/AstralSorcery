/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.base.MoonPhase;
import hellfirepvp.astralsorcery.common.constellation.*;
import hellfirepvp.astralsorcery.common.constellation.effect.ConstellationEffectProperties;
import hellfirepvp.astralsorcery.common.constellation.star.StarLocation;
import hellfirepvp.astralsorcery.common.constellation.world.WorldContext;
import hellfirepvp.astralsorcery.common.lib.ItemsAS;
import hellfirepvp.astralsorcery.common.lib.TagsAS;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.Tags;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import static hellfirepvp.astralsorcery.common.lib.ColorsAS.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryConstellations
 * Created by HellFirePvP
 * Date: 01.06.2019 / 15:58
 */
public class RegistryConstellations {

    public static void registerSignatureItems() {

        AEVITAS.get().addSignatureItem(ItemTags.SAPLINGS);
        AEVITAS.get().addSignatureItem(TagsAS.Items.DUSTS_STARDUST);
        AEVITAS.get().addSignatureItem(Tags.Items.SEEDS_WHEAT);
        AEVITAS.get().addSignatureItem(Blocks.SUGAR_CANE);

        DISCIDIA.get().addSignatureItem(Items.FLINT);
        DISCIDIA.get().addSignatureItem(Tags.Items.INGOTS_IRON);
        DISCIDIA.get().addSignatureItem(ItemTags.ARROWS);
        DISCIDIA.get().addSignatureItem(Tags.Items.DUSTS_REDSTONE);

        ARMARA.get().addSignatureItem(Tags.Items.INGOTS_IRON);
        ARMARA.get().addSignatureItem(Tags.Items.LEATHER);
        ARMARA.get().addSignatureItem(Items.CLAY_BALL);
        ARMARA.get().addSignatureItem(Tags.Items.DUSTS_GLOWSTONE);

        VICIO.get().addSignatureItem(Tags.Items.FEATHERS);
        VICIO.get().addSignatureItem(Items.SUGAR);
        VICIO.get().addSignatureItem(Items.STRING);
        VICIO.get().addSignatureItem(ItemTags.FISHES);

        EVORSIO.get().addSignatureItem(Tags.Items.COBBLESTONE);
        EVORSIO.get().addSignatureItem(Items.FLINT);
        EVORSIO.get().addSignatureItem(Tags.Items.GUNPOWDER);
        EVORSIO.get().addSignatureItem(Blocks.TNT);


        LUCERNA.get().addSignatureItem(Tags.Items.DUSTS_GLOWSTONE);
        LUCERNA.get().addSignatureItem(Blocks.TORCH);
        LUCERNA.get().addSignatureItem(Tags.Items.DUSTS_REDSTONE);
        LUCERNA.get().addSignatureItem(ItemTags.COALS);

        MINERALIS.get().addSignatureItem(Tags.Items.ORES_IRON);
        MINERALIS.get().addSignatureItem(Tags.Items.INGOTS_GOLD);
        MINERALIS.get().addSignatureItem(Tags.Items.INGOTS_IRON);
        MINERALIS.get().addSignatureItem(Tags.Items.DUSTS_REDSTONE);

        HOROLOGIUM.get().addSignatureItem(TagsAS.Items.DUSTS_STARDUST);
        HOROLOGIUM.get().addSignatureItem(Tags.Items.GEMS_DIAMOND);
        HOROLOGIUM.get().addSignatureItem(Tags.Items.ENDER_PEARLS);
        HOROLOGIUM.get().addSignatureItem(Items.CLOCK);

        OCTANS.get().addSignatureItem(ItemTags.FISHES);
        OCTANS.get().addSignatureItem(Items.FISHING_ROD);
        OCTANS.get().addSignatureItem(Tags.Items.DYES_BLUE);
        OCTANS.get().addSignatureItem(Items.CLAY_BALL);

        BOOTES.get().addSignatureItem(Tags.Items.CROPS_WHEAT);
        BOOTES.get().addSignatureItem(Tags.Items.BONES);
        BOOTES.get().addSignatureItem(Items.APPLE);
        BOOTES.get().addSignatureItem(Tags.Items.LEATHER);

        FORNAX.get().addSignatureItem(Items.COAL);
        FORNAX.get().addSignatureItem(Tags.Items.DUSTS_REDSTONE);
        FORNAX.get().addSignatureItem(Tags.Items.INGOTS_IRON);
        FORNAX.get().addSignatureItem(Tags.Items.GUNPOWDER);

        PELOTRIO.get().addSignatureItem(Items.ROTTEN_FLESH);
        PELOTRIO.get().addSignatureItem(Items.BLAZE_POWDER);
        PELOTRIO.get().addSignatureItem(Items.APPLE);
        PELOTRIO.get().addSignatureItem(Tags.Items.EGGS);


        GELU.get().addSignatureItem(Items.SNOWBALL);
        GELU.get().addSignatureItem(Blocks.ICE);
        GELU.get().addSignatureItem(Tags.Items.GEMS_QUARTZ);
        GELU.get().addSignatureItem(Tags.Items.FEATHERS);

        ULTERIA.get().addSignatureItem(TagsAS.Items.INGOTS_STARMETAL);
        ULTERIA.get().addSignatureItem(Tags.Items.LEATHER);
        ULTERIA.get().addSignatureItem(Tags.Items.GEMS_DIAMOND);
        ULTERIA.get().addSignatureItem(Tags.Items.RODS_BLAZE);

        ALCARA.get().addSignatureItem(Tags.Items.CROPS_NETHER_WART);
        ALCARA.get().addSignatureItem(Tags.Items.ENDER_PEARLS);
        ALCARA.get().addSignatureItem(Blocks.SOUL_SAND);
        ALCARA.get().addSignatureItem(ItemTags.COALS);

        VORUX.get().addSignatureItem(Items.BLAZE_POWDER);
        VORUX.get().addSignatureItem(ItemsAS.NOCTURNAL_POWDER.get());
        VORUX.get().addSignatureItem(Tags.Items.GUNPOWDER);
        VORUX.get().addSignatureItem(Items.NETHER_BRICK);

    }

    public static final ResourceKey<Registry<IConstellation>> KEY_CONSTELLATIONS =
            ResourceKey.createRegistryKey(new ResourceLocation("astralsorcery", "constellations"));

    // 2. Creamos el DEFERRED_REGISTER usando esa LLAVE
    public static final DeferredRegister<IConstellation> CONSTELLATIONS =
            DeferredRegister.create(KEY_CONSTELLATIONS, "astralsorcery");

    public static void register(IEventBus eventBus) {
        CONSTELLATIONS.register(eventBus);
    }


    public static final RegistryObject<IMajorConstellation> DISCIDIA = CONSTELLATIONS.register("discidia", () -> {
        Constellation.Major c = new Constellation.Major("discidia", CONSTELLATION_DISCIDIA);
        StarLocation sl1 = c.addStar(9, 25);
        StarLocation sl2 = c.addStar(6, 18);
        StarLocation sl3 = c.addStar(13, 16);
        StarLocation sl4 = c.addStar(15, 9);
        StarLocation sl5 = c.addStar(22, 8);
        StarLocation sl6 = c.addStar(27, 2);
        c.addConnection(sl1, sl2);
        c.addConnection(sl2, sl3);
        c.addConnection(sl1, sl3);
        c.addConnection(sl3, sl4);
        c.addConnection(sl3, sl5);
        c.addConnection(sl4, sl5);
        c.addConnection(sl5, sl6);
        return (IMajorConstellation) c;
    });

    public static final RegistryObject<IMajorConstellation> ARMARA = CONSTELLATIONS.register("armara", () -> {
        Constellation.Major c = new Constellation.Major("armara", CONSTELLATION_ARMARA);
        StarLocation sl1 = c.addStar(26, 26);
        StarLocation sl2 = c.addStar(24, 15);
        StarLocation sl3 = c.addStar(16, 22);
        StarLocation sl4 = c.addStar(20, 5);
        StarLocation sl5 = c.addStar(15, 4);
        StarLocation sl6 = c.addStar(8, 12);
        StarLocation sl7 = c.addStar(5, 18);
        c.addConnection(sl1, sl2);
        c.addConnection(sl2, sl3);
        c.addConnection(sl1, sl3);
        c.addConnection(sl2, sl4);
        c.addConnection(sl4, sl5);
        c.addConnection(sl5, sl6);
        c.addConnection(sl3, sl6);
        c.addConnection(sl6, sl7);
        return (IMajorConstellation) c;
    });

    public static final RegistryObject<IMajorConstellation> VICIO = CONSTELLATIONS.register("vicio", () ->{
        Constellation.Major c = new Constellation.Major("vicio", CONSTELLATION_VICIO);
        StarLocation sl1 = c.addStar(13, 11);
        StarLocation sl2 = c.addStar(26, 10);
        StarLocation sl3 = c.addStar(23, 4);
        StarLocation sl4 = c.addStar(4, 6);
        StarLocation sl5 = c.addStar(5, 20);
        StarLocation sl6 = c.addStar(12, 25);
        c.addConnection(sl1, sl2);
        c.addConnection(sl2, sl3);
        c.addConnection(sl1, sl3);
        c.addConnection(sl1, sl4);
        c.addConnection(sl4, sl5);
        c.addConnection(sl5, sl6);
        c.addConnection(sl6, sl1);
        return (IMajorConstellation) c;
    });

    public static final RegistryObject<IMajorConstellation> AEVITAS = CONSTELLATIONS.register("aevitas", () ->{
        Constellation.Major c = new Constellation.Major("aevitas", CONSTELLATION_AEVITAS);
        StarLocation sl1 = c.addStar(13, 4);
        StarLocation sl2 = c.addStar(15, 18);
        StarLocation sl3 = c.addStar(10, 27);
        StarLocation sl4 = c.addStar(27, 24);
        StarLocation sl5 = c.addStar(24, 19);
        StarLocation sl6 = c.addStar(25, 10);
        StarLocation sl7 = c.addStar(3, 6);
        c.addConnection(sl1, sl2);
        c.addConnection(sl2, sl3);
        c.addConnection(sl3, sl4);
        c.addConnection(sl4, sl5);
        c.addConnection(sl5, sl6);
        c.addConnection(sl6, sl1);
        c.addConnection(sl1, sl7);
        return (IMajorConstellation) c;
    });

    public static final RegistryObject<IMajorConstellation> EVORSIO = CONSTELLATIONS.register("evorsio", () ->{
        Constellation.Major c = new Constellation.Major("evorsio", CONSTELLATION_EVORSIO);
        StarLocation sl1 = c.addStar( 27, 17);
        StarLocation sl2 = c.addStar( 19, 23);
        StarLocation sl3 = c.addStar( 25, 27);
        StarLocation sl4 = c.addStar( 22, 12);
        StarLocation sl5 = c.addStar( 13, 3);
        StarLocation sl6 = c.addStar( 16, 11);
        StarLocation sl7 = c.addStar( 6, 5);
        c.addConnection(sl1, sl2);
        c.addConnection(sl1, sl3);
        c.addConnection(sl1, sl4);
        c.addConnection(sl4, sl5);
        c.addConnection(sl4, sl6);
        c.addConnection(sl6, sl7);
        return (IMajorConstellation) c;
    });

    public static final RegistryObject<IWeakConstellation> LUCERNA = CONSTELLATIONS.register("lucerna", () ->{
        Constellation.Weak c = new Constellation.Weak("lucerna", CONSTELLATION_LUCERNA);
        StarLocation sl1 = c.addStar(19, 4);
        StarLocation sl2 = c.addStar(25, 14);
        StarLocation sl3 = c.addStar(22, 22);
        StarLocation sl4 = c.addStar(15, 25);
        StarLocation sl5 = c.addStar(8, 23);
        StarLocation sl6 = c.addStar(4, 12);
        c.addConnection(sl1, sl2);
        c.addConnection(sl2, sl3);
        c.addConnection(sl3, sl4);
        c.addConnection(sl4, sl5);
        c.addConnection(sl5, sl6);
        return (IWeakConstellation) c;
    });

    public static final RegistryObject<IWeakConstellation> MINERALIS = CONSTELLATIONS.register("mineralis", () ->{
        Constellation.Weak c = new Constellation.Weak("mineralis", CONSTELLATION_MINERALIS);
        StarLocation sl1 = c.addStar(17, 2);
        StarLocation sl2 = c.addStar(19, 10);
        StarLocation sl3 = c.addStar(13, 7);
        StarLocation sl4 = c.addStar(15, 15);
        StarLocation sl5 = c.addStar(22, 19);
        StarLocation sl6 = c.addStar(11, 25);
        StarLocation sl7 = c.addStar(18, 28);
        c.addConnection(sl1, sl2);
        c.addConnection(sl1, sl3);
        c.addConnection(sl4, sl2);
        c.addConnection(sl4, sl3);
        c.addConnection(sl4, sl5);
        c.addConnection(sl4, sl6);
        c.addConnection(sl7, sl5);
        c.addConnection(sl7, sl6);
        return (IWeakConstellation) c;
    });

    public static final RegistryObject<IWeakConstellation> HOROLOGIUM = CONSTELLATIONS.register("horologium", () ->{
        Constellation.WeakSpecial c = new Constellation.WeakSpecial("horologium", CONSTELLATION_HOROLOGIUM){
            @Override
            public boolean doesShowUp(Level world, long day) {
                WorldContext ctx = SkyHandler.getContext(world);
                return ctx != null && ctx.getCelestialEventHandler().getSolarEclipse().isActiveDay();
            }

            @Override
            public float getDistribution(Level world, long day, boolean showsUp) {
                return showsUp ? 1F : 0.25F;
            }
        };
        StarLocation sl1 = c.addStar(28, 6);
        StarLocation sl2 = c.addStar(22, 10);
        StarLocation sl3 = c.addStar(16, 6);
        StarLocation sl4 = c.addStar(10,4);
        StarLocation sl5 = c.addStar(6, 8);
        StarLocation sl6 = c.addStar(3, 27);
        c.addConnection(sl1, sl2);
        c.addConnection(sl2, sl3);
        c.addConnection(sl3, sl4);
        c.addConnection(sl4, sl5);
        c.addConnection(sl5, sl6);
        return (IWeakConstellation) c;
    });

    public static final RegistryObject<IWeakConstellation> OCTANS = CONSTELLATIONS.register("octans", () ->{
        Constellation.Weak c = new Constellation.Weak("octans", CONSTELLATION_OCTANS);
        StarLocation sl1 = c.addStar(25, 25);
        StarLocation sl2 = c.addStar(17, 5);
        StarLocation sl3 = c.addStar(11, 10);
        StarLocation sl4 = c.addStar(4, 6);
        c.addConnection(sl1, sl2);
        c.addConnection(sl1, sl3);
        c.addConnection(sl2, sl3);
        c.addConnection(sl3, sl4);
        return (IWeakConstellation) c;
    });

    public static final RegistryObject<IWeakConstellation> BOOTES = CONSTELLATIONS.register("bootes", () ->{
        Constellation.Weak c = new Constellation.Weak("bootes", CONSTELLATION_BOOTES);
        StarLocation sl1 = c.addStar(9, 22);
        StarLocation sl2 = c.addStar(3, 14);
        StarLocation sl3 = c.addStar(22, 27);
        StarLocation sl4 = c.addStar(16, 5);
        StarLocation sl5 = c.addStar(26, 3);
        StarLocation sl6 = c.addStar(24, 11);
        c.addConnection(sl1, sl2);
        c.addConnection(sl1, sl3);
        c.addConnection(sl1, sl4);
        c.addConnection(sl1, sl6);
        c.addConnection(sl4, sl5);
        c.addConnection(sl5, sl6);
        return c;
    });

    public static  final  RegistryObject<IWeakConstellation> FORNAX = CONSTELLATIONS.register("fornax", () ->{
        Constellation.Weak c = new Constellation.Weak("fornax", CONSTELLATION_FORNAX);
        StarLocation sl1 = c.addStar(18, 29);
        StarLocation sl2 = c.addStar(28, 18);
        StarLocation sl3 = c.addStar(21, 13);
        StarLocation sl4 = c.addStar(16, 18);
        StarLocation sl5 = c.addStar(19, 6);
        StarLocation sl6 = c.addStar(13, 2);
        StarLocation sl7 = c.addStar(9, 21);
        StarLocation sl8 = c.addStar(2, 17);
        c.addConnection(sl1, sl2);
        c.addConnection(sl2, sl3);
        c.addConnection(sl3, sl4);
        c.addConnection(sl4, sl1);
        c.addConnection(sl3, sl5);
        c.addConnection(sl5, sl6);
        c.addConnection(sl4, sl7);
        c.addConnection(sl7, sl8);

        return (IWeakConstellation) c;
    });

    public static final RegistryObject<IWeakConstellation> PELOTRIO = CONSTELLATIONS.register("pelotrio", () ->{
        Constellation.WeakSpecial c = new Constellation.WeakSpecial("pelotrio", CONSTELLATION_PELOTRIO){
            public boolean doesShowUp(Level world, long day) {
                MoonPhase phase = MoonPhase.fromWorld(world);
                return phase == MoonPhase.NEW || phase == MoonPhase.FULL;
            }

            @Override
            public float getDistribution(Level world, long day, boolean showingUp) {
                if (showingUp) return 1F;
                MoonPhase current = MoonPhase.fromWorld(world);
                if (current == MoonPhase.WANING_1_2 || current == MoonPhase.WAXING_1_2) {
                    return 0.3F;
                }
                return 0.65F;
            }
        };
        StarLocation sl1 = c.addStar(17,24);
        StarLocation sl2 = c.addStar(27,25);
        StarLocation sl3 = c.addStar(22,8);
        StarLocation sl4 = c.addStar(14,14);
        StarLocation sl5 = c.addStar(8,29);
        StarLocation sl6 = c.addStar(3, 8);
        StarLocation sl7 = c.addStar(9,10);
        c.addConnection(sl1, sl2);
        c.addConnection(sl2, sl3);
        c.addConnection(sl3, sl4);
        c.addConnection(sl4, sl1);
        c.addConnection(sl1, sl5);
        c.addConnection(sl5, sl6);
        c.addConnection(sl6, sl7);
        c.addConnection(sl7, sl4);
        return (IWeakConstellation) c;
    });

    public static final  RegistryObject<IMinorConstellation> GELU = CONSTELLATIONS.register("gelu", () ->{
        Constellation.Minor c = new Constellation.Minor("gelu", CONSTELLATION_GELU, MoonPhase.NEW, MoonPhase.WANING_1_4, MoonPhase.WAXING_1_2){
            @Override
            public void affectConstellationEffect(ConstellationEffectProperties properties) {
                properties.multiplyPotency(1.4F);
                properties.multiplySize(2);
            }
        };
        StarLocation sl1 = c.addStar(21, 28);
        StarLocation sl2 = c.addStar(27, 13);
        StarLocation sl3 = c.addStar(29, 4);
        StarLocation sl4 = c.addStar(12, 14);
        StarLocation sl5 = c.addStar(3, 12);
        StarLocation sl6 = c.addStar(9, 21);
        c.addConnection(sl1, sl2);
        c.addConnection(sl2, sl3);
        c.addConnection(sl3, sl4);
        c.addConnection(sl4, sl5);
        c.addConnection(sl5, sl6);
        c.addConnection(sl6, sl1);
        return (IMinorConstellation) c;
    });

    public static final RegistryObject<IMinorConstellation> ULTERIA = CONSTELLATIONS.register("ulteria", () ->{
        Constellation.Minor c = new Constellation.Minor("ulteria", CONSTELLATION_ULTERIA, MoonPhase.WANING_1_2, MoonPhase.WANING_3_4, MoonPhase.NEW) {

        };
        StarLocation sl1 = c.addStar(4, 28);
        StarLocation sl2 = c.addStar(7, 22);
        StarLocation sl3 = c.addStar(9, 14);
        StarLocation sl4 = c.addStar(21, 15);
        StarLocation sl5 = c.addStar(15,8);
        StarLocation sl6 = c.addStar(24, 3);
        c.addConnection(sl1, sl2);
        c.addConnection(sl2, sl3);
        c.addConnection(sl3, sl4);
        c.addConnection(sl3, sl5);
        c.addConnection(sl4, sl5);
        c.addConnection(sl5, sl6);

        return (IMinorConstellation) c;
    });

    public static final RegistryObject<IMinorConstellation> ALCARA = CONSTELLATIONS.register("alcara", () ->{
        Constellation.Minor c = new Constellation.Minor("alcara", CONSTELLATION_ALCARA, MoonPhase.WANING_1_2, MoonPhase.WAXING_1_2) {
            @Override
            public void affectConstellationEffect(ConstellationEffectProperties properties) {
                properties.setCorrupted(true);
                properties.multiplySize(1.2F);
            }
        };
        StarLocation sl1 = c.addStar(24, 27);
        StarLocation sl2 = c.addStar(17, 16);
        StarLocation sl3 = c.addStar(12, 9);
        StarLocation sl4 = c.addStar(23, 9);
        StarLocation sl5 = c.addStar(21, 2);
        StarLocation sl6 = c.addStar(10, 21);
        StarLocation sl7 = c.addStar(3, 20);
        c.addConnection(sl1, sl2);
        c.addConnection(sl2, sl3);
        c.addConnection(sl2, sl4);
        c.addConnection(sl4, sl5);
        c.addConnection(sl5, sl3);
        c.addConnection(sl2, sl6);
        c.addConnection(sl6, sl7);
        c.addConnection(sl7, sl3);
        return (IMinorConstellation) c;
    });

    public static final  RegistryObject<IMinorConstellation> VORUX = CONSTELLATIONS.register("vorux", () ->{
        Constellation.Minor c = new Constellation.Minor("vorux", CONSTELLATION_VORUX, MoonPhase.FULL, MoonPhase.WAXING_3_4, MoonPhase.WANING_3_4) {
            @Override
            public void affectConstellationEffect(ConstellationEffectProperties properties) {
                properties.multiplyEffectAmplifier(0.8F);
                properties.multiplyPotency(5F);
                properties.multiplySize(1.2F);
            }
        };
        StarLocation sl1 = c.addStar(7, 29);
        StarLocation sl2 = c.addStar(15, 12);
        StarLocation sl3 = c.addStar(23, 7);
        StarLocation sl4 = c.addStar(28, 14);
        StarLocation sl5 = c.addStar(3, 6);
        c.addConnection(sl1, sl2);
        c.addConnection(sl2, sl3);
        c.addConnection(sl3, sl4);
        c.addConnection(sl2, sl5);
        return (IMinorConstellation) c;
    });
}

