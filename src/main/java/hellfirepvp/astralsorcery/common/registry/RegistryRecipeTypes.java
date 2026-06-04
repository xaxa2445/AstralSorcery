/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.crafting.helper.IHandlerRecipe;
import hellfirepvp.astralsorcery.common.crafting.helper.RecipeCraftingContext;
import hellfirepvp.astralsorcery.common.crafting.helper.ResolvingRecipeType;
import hellfirepvp.astralsorcery.common.crafting.nojson.AttunementCraftingRegistry;
import hellfirepvp.astralsorcery.common.crafting.nojson.LiquidStarlightCraftingRegistry;
import hellfirepvp.astralsorcery.common.crafting.nojson.WorldFreezingRegistry;
import hellfirepvp.astralsorcery.common.crafting.nojson.WorldMeltableRegistry;
import hellfirepvp.astralsorcery.common.crafting.recipe.*;
import hellfirepvp.astralsorcery.common.crafting.recipe.altar.effect.*;
import hellfirepvp.astralsorcery.common.crystal.calc.PropertyUsage;
import hellfirepvp.astralsorcery.common.lib.RegistriesAS;
import hellfirepvp.astralsorcery.common.util.NameUtil;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegisterEvent;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static hellfirepvp.astralsorcery.common.lib.AltarRecipeEffectsAS.*;
import static hellfirepvp.astralsorcery.common.lib.RecipeTypesAS.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryRecipeTypes
 * Created by HellFirePvP
 * Date: 13.08.2019 / 19:10
 */
public class RegistryRecipeTypes {

    private RegistryRecipeTypes() {}

    public static final ResourceKey<Registry<AltarRecipeEffect>> KEY_ALTAR_EFFECTS =
            ResourceKey.createRegistryKey(AstralSorcery.key("altar_effects"));

    // 2. El DeferredRegister amarrado a tu llave personalizada
    private static final DeferredRegister<AltarRecipeEffect> ALTAR_EFFECTS_REGISTER =
            DeferredRegister.create(KEY_ALTAR_EFFECTS, AstralSorcery.MODID);

    private static final List<AltarRecipeEffect> EFFECTS = new ArrayList<>();

    public static void addEffect(AltarRecipeEffect effect) {
        EFFECTS.add(effect);
    }

    public static Collection<AltarRecipeEffect> getUsage() {
        return Collections.unmodifiableCollection(EFFECTS);
    }

    public static java.util.Collection<net.minecraftforge.registries.RegistryObject<AltarRecipeEffect>> getEffects() {
        return ALTAR_EFFECTS_REGISTER.getEntries();
    }

    public static final RegistryObject<AltarRecipeEffect> BUILTIN_ATTUNEMENT_SPARKLE =
            ALTAR_EFFECTS_REGISTER.register("builtin_attunement_sparkle", BuiltInEffectAttunementSparkle::new);

    public static final RegistryObject<AltarRecipeEffect> BUILTIN_CONSTELLATION_LINES =
            ALTAR_EFFECTS_REGISTER.register("builtin_constellation_lines", BuiltInEffectConstellationLines::new);

    public static final RegistryObject<AltarRecipeEffect> BUILTIN_CONSTELLATION_FINISH =
            ALTAR_EFFECTS_REGISTER.register("builtin_constellation_finish", BuiltInEffectConstellationFinish::new);

    public static final RegistryObject<AltarRecipeEffect> BUILTIN_DISCOVERY_CENTRAL_BEAM =
            ALTAR_EFFECTS_REGISTER.register("builtin_discovery_central_beam", BuiltInEffectDiscoveryCentralBeam::new);

    public static final RegistryObject<AltarRecipeEffect> BUILTIN_TRAIT_FOCUS_CIRCLE =
            ALTAR_EFFECTS_REGISTER.register("builtin_trait_focus_circle", BuiltInEffectTraitFocusCircle::new);

    public static final RegistryObject<AltarRecipeEffect> BUILTIN_TRAIT_RELAY_HIGHLIGHT =
            ALTAR_EFFECTS_REGISTER.register("builtin_trait_relay_highlight", BuiltInEffectTraitRelayHighlight::new);

    public static final RegistryObject<AltarRecipeEffect> ALTAR_DEFAULT_LIGHTBEAM =
            ALTAR_EFFECTS_REGISTER.register("altar_default_lightbeam", EffectAltarDefaultLightbeams::new);

    public static final RegistryObject<AltarRecipeEffect> ALTAR_DEFAULT_SPARKLE =
            ALTAR_EFFECTS_REGISTER.register("altar_default_sparkle", EffectAltarDefaultSparkle::new);

    public static final RegistryObject<AltarRecipeEffect> ALTAR_FOCUS_SPARKLE =
            ALTAR_EFFECTS_REGISTER.register("altar_focus_sparkle", EffectAltarFocusSparkle::new);

    public static final RegistryObject<AltarRecipeEffect> ALTAR_RANDOM_SPARKLE =
            ALTAR_EFFECTS_REGISTER.register("altar_random_sparkle", EffectAltarRandomSparkle::new);

    public static final RegistryObject<AltarRecipeEffect> FOCUS_DUST_SWIRL =
            ALTAR_EFFECTS_REGISTER.register("focus_dust_swirl", EffectFocusDustSwirl::new);

    public static final RegistryObject<AltarRecipeEffect> FOCUS_EDGE =
            ALTAR_EFFECTS_REGISTER.register("focus_edge", EffectFocusEdge::new);

    public static final RegistryObject<AltarRecipeEffect> GATEWAY_EDGE =
            ALTAR_EFFECTS_REGISTER.register("gateway_edge", EffectGatewayEdge::new);

    public static final RegistryObject<AltarRecipeEffect> LARGE_DUST_SWIRL =
            ALTAR_EFFECTS_REGISTER.register("large_dust_swirl", EffectLargeDustSwirl::new);

    public static final RegistryObject<AltarRecipeEffect> LIQUID_BURST =
            ALTAR_EFFECTS_REGISTER.register("liquid_burst", EffectLiquidBurst::new);

    public static final RegistryObject<AltarRecipeEffect> LUMINESCENCE_FLARE =
            ALTAR_EFFECTS_REGISTER.register("luminescence_flare", EffectLuminescenceFlare::new);

    public static final RegistryObject<AltarRecipeEffect> PILLAR_LIGHTBEAMS =
            ALTAR_EFFECTS_REGISTER.register("pillar_lightbeams", EffectPillarLightbeams::new);

    public static final RegistryObject<AltarRecipeEffect> PILLAR_SPARKLE =
            ALTAR_EFFECTS_REGISTER.register("pillar_sparkle", EffectPillarSparkle::new);

    public static final RegistryObject<AltarRecipeEffect> UPGRADE_ALTAR =
            ALTAR_EFFECTS_REGISTER.register("upgrade_altar", EffectUpgradeAltar::new);

    public static final RegistryObject<AltarRecipeEffect> VORTEX_PLANE =
            ALTAR_EFFECTS_REGISTER.register("vortex_plane", EffectVortexPlane::new);

    public static void register(IEventBus modEventBus) {
        ALTAR_EFFECTS_REGISTER.register(modEventBus);
    }

    public static void init() {
        TYPE_WELL = new ResolvingRecipeType<>("well", WellLiquefaction.class, (recipe, context) -> recipe.matches(context.getInput()));
        TYPE_INFUSION = new ResolvingRecipeType<>("infuser", LiquidInfusion.class, (recipe, context) ->
                recipe.matches(context.getInfuser(), context.getCrafter(), context.getSide()));
        TYPE_BLOCK_TRANSMUTATION = new ResolvingRecipeType<>("block_transmutation", BlockTransmutation.class, (recipe, context) ->
                recipe.matches(context.getWorld(), context.getPos(), context.getState(), context.getConstellation()));
        TYPE_ALTAR = new ResolvingRecipeType<>("altar", SimpleAltarRecipe.class, (recipe, context) ->
                recipe.matches(context.getSide(), context.getCrafter(), context.getAltar(), context.ignoreStarlightRequirement()));
        TYPE_LIQUID_INTERACTION = new ResolvingRecipeType<>("liquid_interaction", LiquidInteraction.class, (recipe, context) ->
                recipe.matches(context.getContentTank1(), context.getContentTank2()));

        //Other, non-json recipes/recipe-ish conversions
        LiquidStarlightCraftingRegistry.INSTANCE.init();
        AttunementCraftingRegistry.INSTANCE.init();
        WorldMeltableRegistry.INSTANCE.init();
        WorldFreezingRegistry.INSTANCE.init();
    }
    public static void onRegisterRecipeTypes(RegisterEvent event) {
        event.register(Registries.RECIPE_TYPE, (RegisterEvent.RegisterHelper<RecipeType<?>> helper) -> {
            helper.register(TYPE_WELL.getRegistryName(), TYPE_WELL.getType());
            helper.register(TYPE_INFUSION.getRegistryName(), TYPE_INFUSION.getType());
            helper.register(TYPE_BLOCK_TRANSMUTATION.getRegistryName(), TYPE_BLOCK_TRANSMUTATION.getType());
            helper.register(TYPE_ALTAR.getRegistryName(), TYPE_ALTAR.getType());
            helper.register(TYPE_LIQUID_INTERACTION.getRegistryName(), TYPE_LIQUID_INTERACTION.getType());
        });
    }
}
