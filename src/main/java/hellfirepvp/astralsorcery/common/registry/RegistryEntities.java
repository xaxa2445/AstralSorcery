/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.client.render.entity.RenderEntityEmpty;
import hellfirepvp.astralsorcery.client.render.entity.RenderEntityGrapplingHook;
import hellfirepvp.astralsorcery.client.render.entity.RenderEntityItemHighlighted;
import hellfirepvp.astralsorcery.client.render.entity.RenderEntitySpectralTool;
import hellfirepvp.astralsorcery.common.entity.EntityFlare;
import hellfirepvp.astralsorcery.common.entity.EntityIlluminationSpark;
import hellfirepvp.astralsorcery.common.entity.EntityNocturnalSpark;
import hellfirepvp.astralsorcery.common.entity.EntitySpectralTool;
import hellfirepvp.astralsorcery.common.entity.item.EntityCrystal;
import hellfirepvp.astralsorcery.common.entity.item.EntityItemExplosionResistant;
import hellfirepvp.astralsorcery.common.entity.item.EntityItemHighlighted;
import hellfirepvp.astralsorcery.common.entity.item.EntityStarmetal;
import hellfirepvp.astralsorcery.common.entity.technical.EntityGrapplingHook;
import hellfirepvp.astralsorcery.common.entity.technical.EntityObservatoryHelper;
import hellfirepvp.astralsorcery.common.lib.EntityTypesAS;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryEntities
 * Created by HellFirePvP
 * Date: 17.08.2019 / 08:47
 */
public class RegistryEntities {

    private RegistryEntities() {}

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, AstralSorcery.MODID);

    public static final RegistryObject<EntityType<EntityNocturnalSpark>> NOCTURNAL_SPARK =
            ENTITY_TYPES.register("nocturnal_spark", () -> EntityType.Builder.<EntityNocturnalSpark>of(EntityNocturnalSpark::new, MobCategory.MISC)
                    .noSummon().fireImmune().setUpdateInterval(1).setShouldReceiveVelocityUpdates(true).setTrackingRange(32).sized(0.25F, 0.25F).build("nocturnal_spark"));

    public static final RegistryObject<EntityType<EntityIlluminationSpark>> ILLUMINATION_SPARK =
            ENTITY_TYPES.register("illumination_spark", () -> EntityType.Builder.<EntityIlluminationSpark>of(EntityIlluminationSpark::new, MobCategory.MISC)
                    .noSummon().fireImmune().setUpdateInterval(1).setShouldReceiveVelocityUpdates(true).setTrackingRange(32).sized(0.1F, 0.1F).build("illumination_spark"));

    public static final RegistryObject<EntityType<EntityFlare>> FLARE =
            ENTITY_TYPES.register("flare", () -> EntityType.Builder.<EntityFlare>of(EntityFlare::new, MobCategory.MISC)
                    .fireImmune().setUpdateInterval(1).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).sized(0.4F, 0.4F).build("flare"));

    public static final RegistryObject<EntityType<EntitySpectralTool>> SPECTRAL_TOOL =
            ENTITY_TYPES.register("spectral_tool", () -> EntityType.Builder.<EntitySpectralTool>of(EntitySpectralTool::new, MobCategory.MISC)
                    .noSummon().fireImmune().setUpdateInterval(1).setShouldReceiveVelocityUpdates(true).setTrackingRange(32).sized(0.6F, 0.8F).build("spectral_tool"));

    // Items
    public static final RegistryObject<EntityType<EntityItemHighlighted>> ITEM_HIGHLIGHT =
            ENTITY_TYPES.register("item_highlighted", () -> EntityType.Builder.<EntityItemHighlighted>of(EntityItemHighlighted::new, MobCategory.MISC)
                    .noSummon().setUpdateInterval(1).setShouldReceiveVelocityUpdates(true).setTrackingRange(16).sized(0.25F, 0.25F).build("item_highlighted"));

    public static final RegistryObject<EntityType<EntityItemExplosionResistant>> ITEM_EXPLOSION_RESISTANT =
            ENTITY_TYPES.register("item_explosion_resistant", () -> EntityType.Builder.<EntityItemExplosionResistant>of(EntityItemExplosionResistant::new, MobCategory.MISC)
                    .noSummon().setUpdateInterval(1).setShouldReceiveVelocityUpdates(true).setTrackingRange(16).sized(0.25F, 0.25F).build("item_explosion_resistant"));

    public static final RegistryObject<EntityType<EntityCrystal>> ITEM_CRYSTAL =
            ENTITY_TYPES.register("item_crystal", () -> EntityType.Builder.<EntityCrystal>of(EntityCrystal::new, MobCategory.MISC)
                    .noSummon().setUpdateInterval(1).setShouldReceiveVelocityUpdates(true).setTrackingRange(16).sized(0.5F, 0.5F).build("item_crystal"));

    public static final RegistryObject<EntityType<EntityStarmetal>> ITEM_STARMETAL_INGOT =
            ENTITY_TYPES.register("item_starmetal", () -> EntityType.Builder.<EntityStarmetal>of(EntityStarmetal::new, MobCategory.MISC)
                    .noSummon().setUpdateInterval(1).setShouldReceiveVelocityUpdates(true).setTrackingRange(16).sized(0.5F, 0.5F).build("item_starmetal"));

    // Tech
    public static final RegistryObject<EntityType<EntityObservatoryHelper>> OBSERVATORY_HELPER =
            ENTITY_TYPES.register("observatory_helper", () -> EntityType.Builder.<EntityObservatoryHelper>of(EntityObservatoryHelper::new, MobCategory.MISC)
                    .noSummon().setUpdateInterval(1).setShouldReceiveVelocityUpdates(true).setTrackingRange(16).sized(0.1F, 0.1F).build("observatory_helper"));

    public static final RegistryObject<EntityType<EntityGrapplingHook>> GRAPPLING_HOOK =
            ENTITY_TYPES.register("grappling_hook", () -> EntityType.Builder.<EntityGrapplingHook>of(EntityGrapplingHook::new, MobCategory.MISC)
                    .noSummon().fireImmune().setUpdateInterval(1).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).sized(0.1F, 0.1F).build("grappling_hook"));



    @OnlyIn(Dist.CLIENT)
    public static void initClient() {
        // En la 1.20.1 usamos EntityRenderers.register en lugar de RenderingRegistry
        // Usamos .get() porque tus variables ahora son RegistryObjects

        EntityRenderers.register(NOCTURNAL_SPARK.get(), RenderEntityEmpty::new);
        EntityRenderers.register(ILLUMINATION_SPARK.get(), RenderEntityEmpty::new);
        EntityRenderers.register(FLARE.get(), RenderEntityEmpty::new);
        EntityRenderers.register(SPECTRAL_TOOL.get(), RenderEntitySpectralTool::new);

        EntityRenderers.register(ITEM_HIGHLIGHT.get(), RenderEntityItemHighlighted::new);
        EntityRenderers.register(ITEM_EXPLOSION_RESISTANT.get(), RenderEntityItemHighlighted::new);
        EntityRenderers.register(ITEM_CRYSTAL.get(), RenderEntityItemHighlighted::new);

        // Este mantiene la lambda para el ItemRenderer de Minecraft
        EntityRenderers.register(ITEM_STARMETAL_INGOT.get(), (context) ->
                new net.minecraft.client.renderer.entity.ItemEntityRenderer(context));

        EntityRenderers.register(OBSERVATORY_HELPER.get(), RenderEntityEmpty::new);
        EntityRenderers.register(GRAPPLING_HOOK.get(), RenderEntityGrapplingHook::new);
    }

    public static void initAttributes(EntityAttributeCreationEvent event) {
        event.put(FLARE.get(), EntityFlare.createAttributes().build());
        event.put(SPECTRAL_TOOL.get(), EntitySpectralTool.createAttributes().build());
    }

    public static void register(net.minecraftforge.eventbus.api.IEventBus modEventBus) {
        ENTITY_TYPES.register(modEventBus);
    }
}
