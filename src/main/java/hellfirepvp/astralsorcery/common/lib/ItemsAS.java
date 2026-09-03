/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.lib;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.CommonProxy;
import hellfirepvp.astralsorcery.common.fluid.ItemLiquidStarlightBucket;
import hellfirepvp.astralsorcery.common.item.*;
import hellfirepvp.astralsorcery.common.item.armor.ItemMantle;
import hellfirepvp.astralsorcery.common.item.crystal.ItemAttunedCelestialCrystal;
import hellfirepvp.astralsorcery.common.item.crystal.ItemAttunedRockCrystal;
import hellfirepvp.astralsorcery.common.item.crystal.ItemCelestialCrystal;
import hellfirepvp.astralsorcery.common.item.crystal.ItemRockCrystal;
import hellfirepvp.astralsorcery.common.item.dust.ItemIlluminationPowder;
import hellfirepvp.astralsorcery.common.item.dust.ItemNocturnalPowder;
import hellfirepvp.astralsorcery.common.item.gem.ItemPerkGemDay;
import hellfirepvp.astralsorcery.common.item.gem.ItemPerkGemNight;
import hellfirepvp.astralsorcery.common.item.gem.ItemPerkGemSky;
import hellfirepvp.astralsorcery.common.item.lens.*;
import hellfirepvp.astralsorcery.common.item.tool.*;
import hellfirepvp.astralsorcery.common.item.useables.*;
import hellfirepvp.astralsorcery.common.item.wand.*;
import hellfirepvp.astralsorcery.common.registry.RegistryBlocks;
import hellfirepvp.astralsorcery.common.registry.RegistryFluids;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ItemsAS
 * Created by HellFirePvP
 * Date: 21.07.2019 / 12:28
 */
public class ItemsAS {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, AstralSorcery.MODID);

    // --- RECURSOS BÁSICOS ---
    public static final RegistryObject<ItemLiquidStarlightBucket> BUCKET_LIQUID_STARLIGHT = ITEMS.register("liquid_starlight_bucket",
            () -> new ItemLiquidStarlightBucket(
                    RegistryFluids.LIQUID_STARLIGHT_SOURCE,
                    new Item.Properties()
                            .craftRemainder(Items.BUCKET)
                            .stacksTo(1)
            )
    );
    public static final RegistryObject<ItemAquamarine> AQUAMARINE = reg("aquamarine", () -> new ItemAquamarine(prop()));
    public static final RegistryObject<ItemResonatingGem> RESONATING_GEM = reg("resonating_gem", () -> new ItemResonatingGem(prop().rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<ItemStarmetalIngot> STARMETAL_INGOT = reg("starmetal_ingot", () -> new ItemStarmetalIngot(prop()));
    public static final RegistryObject<ItemStardust> STARDUST = reg("stardust", () -> new ItemStardust(prop()));
    public static final RegistryObject<ItemParchment> PARCHMENT = reg("parchment", () -> new ItemParchment(prop()));
    public static final RegistryObject<ItemGlassLens> GLASS_LENS = reg("glass_lens", () -> new ItemGlassLens(prop().stacksTo(1)));

    // --- CRISTALES ---
    public static final RegistryObject<ItemRockCrystal> ROCK_CRYSTAL = reg("rock_crystal", () -> new ItemRockCrystal(prop().rarity(Rarity.EPIC)));
    public static final RegistryObject<ItemCelestialCrystal> CELESTIAL_CRYSTAL = reg("celestial_crystal", () -> new ItemCelestialCrystal(prop().rarity(CommonProxy.RARITY_CELESTIAL)));
    public static final RegistryObject<ItemAttunedRockCrystal> ATTUNED_ROCK_CRYSTAL = reg("attuned_rock_crystal", () -> new ItemAttunedRockCrystal(prop().rarity(Rarity.EPIC)));
    public static final RegistryObject<ItemAttunedCelestialCrystal> ATTUNED_CELESTIAL_CRYSTAL = reg("attuned_celestial_crystal", () -> new ItemAttunedCelestialCrystal(prop().rarity(CommonProxy.RARITY_CELESTIAL)));

    // --- HERRAMIENTAS Y ÚTILES ---
    public static final RegistryObject<ItemTome> TOME = reg("tome", () -> new ItemTome(prop().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<ItemConstellationPaper> CONSTELLATION_PAPER = reg("constellation_paper", () -> new ItemConstellationPaper(prop().stacksTo(1)));
    public static final RegistryObject<ItemEnchantmentAmulet> ENCHANTMENT_AMULET = reg("enchantment_amulet", () -> new ItemEnchantmentAmulet(prop().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<ItemKnowledgeShare> KNOWLEDGE_SHARE = reg("knowledge_share", () -> new ItemKnowledgeShare(prop().stacksTo(1)));
    public static final RegistryObject<ItemChisel> CHISEL = reg("chisel", () -> new ItemChisel(prop().durability(72)));
    public static final RegistryObject<ItemResonator> RESONATOR = reg("resonator", () -> new ItemResonator(prop().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<ItemLinkingTool> LINKING_TOOL = reg("linking_tool", () -> new ItemLinkingTool(prop().stacksTo(1)));
    public static final RegistryObject<ItemHandTelescope> HAND_TELESCOPE = reg("hand_telescope", () -> new ItemHandTelescope(prop().stacksTo(1)));
    public static final RegistryObject<ItemInfusedGlass> INFUSED_GLASS = reg("infused_glass", () -> new ItemInfusedGlass(prop().durability(5)));

    // --- HERRAMIENTAS DE CRISTAL ---
    public static final RegistryObject<ItemCrystalAxe> CRYSTAL_AXE = reg("crystal_axe", () -> new ItemCrystalAxe(prop().stacksTo(1)));
    public static final RegistryObject<ItemCrystalPickaxe> CRYSTAL_PICKAXE = reg("crystal_pickaxe", () -> new ItemCrystalPickaxe(prop().stacksTo(1)));
    public static final RegistryObject<ItemCrystalShovel> CRYSTAL_SHOVEL = reg("crystal_shovel", () -> new ItemCrystalShovel(prop().stacksTo(1)));
    public static final RegistryObject<ItemCrystalSword> CRYSTAL_SWORD = reg("crystal_sword", () -> new ItemCrystalSword(prop().stacksTo(1)));
    public static final RegistryObject<ItemInfusedCrystalAxe> INFUSED_CRYSTAL_AXE = reg("infused_crystal_axe", () -> new ItemInfusedCrystalAxe(prop().stacksTo(1)));
    public static final RegistryObject<ItemInfusedCrystalPickaxe> INFUSED_CRYSTAL_PICKAXE = reg("infused_crystal_pickaxe", () -> new ItemInfusedCrystalPickaxe(prop().stacksTo(1)));
    public static final RegistryObject<ItemInfusedCrystalShovel> INFUSED_CRYSTAL_SHOVEL = reg("infused_crystal_shovel", () -> new ItemInfusedCrystalShovel(prop().stacksTo(1)));
    public static final RegistryObject<ItemInfusedCrystalSword> INFUSED_CRYSTAL_SWORD = reg("infused_crystal_sword", () -> new ItemInfusedCrystalSword(prop().stacksTo(1)));

    // --- VARITAS (WANDS) ---
    public static final RegistryObject<ItemWand> WAND = reg("wand", () -> new ItemWand(prop().stacksTo(1)));
    public static final RegistryObject<ItemIlluminationWand> ILLUMINATION_WAND = reg("illumination_wand", () -> new ItemIlluminationWand(prop().stacksTo(1)));
    public static final RegistryObject<ItemArchitectWand> ARCHITECT_WAND = reg("architect_wand", () -> new ItemArchitectWand(prop().stacksTo(1)));
    public static final RegistryObject<ItemExchangeWand> EXCHANGE_WAND = reg("exchange_wand", () -> new ItemExchangeWand(prop().stacksTo(1)));
    public static final RegistryObject<ItemGrappleWand> GRAPPLE_WAND = reg("grapple_wand", () -> new ItemGrappleWand(prop().stacksTo(1)));
    public static final RegistryObject<ItemBlinkWand> BLINK_WAND = reg("blink_wand", () -> new ItemBlinkWand(prop().stacksTo(1)));

    // --- ARMADURA Y ESPECIALES ---
    public static final RegistryObject<ItemMantle> MANTLE = reg("mantle", () -> new ItemMantle(prop().rarity(Rarity.EPIC)));
    public static final RegistryObject<ItemPerkSeal> PERK_SEAL = reg("perk_seal", () -> new ItemPerkSeal(prop().stacksTo(16)));
    public static final RegistryObject<ItemNocturnalPowder> NOCTURNAL_POWDER = reg("nocturnal_powder", () -> new ItemNocturnalPowder(prop()));
    public static final RegistryObject<ItemIlluminationPowder> ILLUMINATION_POWDER = reg("illumination_powder", () -> new ItemIlluminationPowder(prop()));

    // --- ESTRELLAS (SHIFTING STARS) ---
    public static final RegistryObject<ItemShiftingStar> SHIFTING_STAR = reg("shifting_star", () -> new ItemShiftingStar(prop().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<ItemShiftingStarAevitas> SHIFTING_STAR_AEVITAS = reg("shifting_star_aevitas", () -> new ItemShiftingStarAevitas(prop().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<ItemShiftingStarArmara> SHIFTING_STAR_ARMARA = reg("shifting_star_armara", () -> new ItemShiftingStarArmara(prop().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<ItemShiftingStarDiscidia> SHIFTING_STAR_DISCIDIA = reg("shifting_star_discidia", () -> new ItemShiftingStarDiscidia(prop().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<ItemShiftingStarEvorsio> SHIFTING_STAR_EVORSIO = reg("shifting_star_evorsio", () -> new ItemShiftingStarEvorsio(prop().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<ItemShiftingStarVicio> SHIFTING_STAR_VICIO = reg("shifting_star_vicio", () -> new ItemShiftingStarVicio(prop().stacksTo(1).rarity(Rarity.RARE)));

    // --- LENTES DE COLORES ---
    public static final RegistryObject<ItemColoredLensFire> COLORED_LENS_FIRE = reg("colored_lens_fire", () -> new ItemColoredLensFire(prop()));
    public static final RegistryObject<ItemColoredLensBreak> COLORED_LENS_BREAK = reg("colored_lens_break", () -> new ItemColoredLensBreak(prop()));
    public static final RegistryObject<ItemColoredLensGrowth> COLORED_LENS_GROWTH = reg("colored_lens_growth", () -> new ItemColoredLensGrowth(prop()));
    public static final RegistryObject<ItemColoredLensDamage> COLORED_LENS_DAMAGE = reg("colored_lens_damage", () -> new ItemColoredLensDamage(prop()));
    public static final RegistryObject<ItemColoredLensRegeneration> COLORED_LENS_REGENERATION = reg("colored_lens_regeneration", () -> new ItemColoredLensRegeneration(prop()));
    public static final RegistryObject<ItemColoredLensPush> COLORED_LENS_PUSH = reg("colored_lens_push", () -> new ItemColoredLensPush(prop()));
    public static final RegistryObject<ItemColoredLensSpectral> COLORED_LENS_SPECTRAL = reg("colored_lens_spectral", () -> new ItemColoredLensSpectral(prop()));

    // --- GEMAS DE PERKS ---
    public static final RegistryObject<ItemPerkGemSky> PERK_GEM_SKY =
            reg("perk_gem_sky", () -> new ItemPerkGemSky(prop().rarity(Rarity.UNCOMMON).stacksTo(1)));

    public static final RegistryObject<ItemPerkGemDay> PERK_GEM_DAY =
            reg("perk_gem_day", () -> new ItemPerkGemDay(prop().rarity(Rarity.UNCOMMON).stacksTo(1)));

    public static final RegistryObject<ItemPerkGemNight> PERK_GEM_NIGHT =
            reg("perk_gem_night", () -> new ItemPerkGemNight(prop().rarity(Rarity.UNCOMMON).stacksTo(1)));

    // --- HELPERS ---
    private static Item.Properties prop() {
        return new Item.Properties();
    }

    private static <I extends Item> RegistryObject<I> reg(String name, Supplier<I> sup) {
        return ITEMS.register(name, sup);
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
