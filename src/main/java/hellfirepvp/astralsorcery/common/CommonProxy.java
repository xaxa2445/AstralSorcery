/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common;

import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.auxiliary.BlockBreakHelper;
import hellfirepvp.astralsorcery.common.auxiliary.charge.AlignmentChargeHandler;
import hellfirepvp.astralsorcery.common.auxiliary.gateway.CelestialGatewayHandler;
import hellfirepvp.astralsorcery.common.auxiliary.link.LinkHandler;
import hellfirepvp.astralsorcery.common.base.Mods;
import hellfirepvp.astralsorcery.common.base.patreon.PatreonDataManager;
import hellfirepvp.astralsorcery.common.base.patreon.manager.PatreonManager;
import hellfirepvp.astralsorcery.common.cmd.CommandAstralSorcery;
import hellfirepvp.astralsorcery.common.constellation.SkyHandler;
import hellfirepvp.astralsorcery.common.constellation.effect.ConstellationEffectRegistry;
import hellfirepvp.astralsorcery.common.constellation.mantle.MantleEffectRegistry;
import hellfirepvp.astralsorcery.common.crafting.recipe.altar.AltarRecipeTypeHandler;
import hellfirepvp.astralsorcery.common.data.config.CommonConfig;
import hellfirepvp.astralsorcery.common.data.config.ServerConfig;
import hellfirepvp.astralsorcery.common.data.config.base.BaseConfiguration;
import hellfirepvp.astralsorcery.common.data.config.base.ConfigRegistries;
import hellfirepvp.astralsorcery.common.data.config.entry.*;
import hellfirepvp.astralsorcery.common.data.config.entry.common.CommonGeneralConfig;
import hellfirepvp.astralsorcery.common.data.config.registry.*;
import hellfirepvp.astralsorcery.common.data.research.ResearchIOThread;
import hellfirepvp.astralsorcery.common.data.sync.SyncDataHolder;
import hellfirepvp.astralsorcery.common.enchantment.amulet.AmuletRandomizeHelper;
import hellfirepvp.astralsorcery.common.enchantment.amulet.PlayerAmuletHandler;
import hellfirepvp.astralsorcery.common.event.PlayerAffectionFlags;
import hellfirepvp.astralsorcery.common.event.handler.*;
import hellfirepvp.astralsorcery.common.event.helper.*;
import hellfirepvp.astralsorcery.common.fluid.ASFluidTypes;
import hellfirepvp.astralsorcery.common.integration.IntegrationCraftTweaker;
import hellfirepvp.astralsorcery.common.integration.IntegrationCurios;
import hellfirepvp.astralsorcery.common.item.armor.ArmorMaterialImbuedLeather;
import hellfirepvp.astralsorcery.common.network.PacketChannel;
import hellfirepvp.astralsorcery.common.network.play.server.PktOpenGui;
import hellfirepvp.astralsorcery.common.perk.PerkAttributeLimiter;
import hellfirepvp.astralsorcery.common.perk.PerkCooldownHelper;
import hellfirepvp.astralsorcery.common.perk.PerkLevelManager;
import hellfirepvp.astralsorcery.common.perk.PerkTree;
import hellfirepvp.astralsorcery.common.perk.data.PerkTreeLoader;
import hellfirepvp.astralsorcery.common.perk.data.PerkTypeHandler;
import hellfirepvp.astralsorcery.common.perk.source.ModifierManager;
import hellfirepvp.astralsorcery.common.perk.tick.PerkTickHelper;
import hellfirepvp.astralsorcery.common.registry.*;
import hellfirepvp.astralsorcery.common.starlight.network.StarlightNetworkRegistry;
import hellfirepvp.astralsorcery.common.starlight.network.StarlightTransmissionHandler;
import hellfirepvp.astralsorcery.common.starlight.network.StarlightUpdateHandler;
import hellfirepvp.astralsorcery.common.starlight.network.TransmissionChunkTracker;
import hellfirepvp.astralsorcery.common.tile.TileTreeBeacon;
import hellfirepvp.astralsorcery.common.util.BlockDropCaptureAssist;
import hellfirepvp.astralsorcery.common.util.DamageSourceUtil;
import hellfirepvp.astralsorcery.common.util.ServerLifecycleListener;
import hellfirepvp.astralsorcery.common.util.collision.CollisionManager;
import hellfirepvp.astralsorcery.common.util.time.TimeStopController;
import hellfirepvp.observerlib.common.event.BlockChangeNotifier;
import hellfirepvp.observerlib.common.util.tick.ITickHandler;
import hellfirepvp.observerlib.common.util.tick.TickManager;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.server.*;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.InterModEnqueueEvent;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent; // Nuevo sistema
import net.minecraftforge.server.ServerLifecycleHooks;

import java.io.File;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

import static hellfirepvp.astralsorcery.common.lib.ItemsAS.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: CommonProxy
 * Created by HellFirePvP
 * Date: 19.04.2019 / 18:38
 */
public class CommonProxy {

    public static final UUID FAKEPLAYER_UUID = UUID.fromString("b0c3097f-8391-4b4b-a89a-553ef730b13a");

    // CAMBIO CRÍTICO: En 1.20.1 las Tabs se registran vía DeferredRegister o evento.
    // Aquí las definimos como llaves para el evento BuildCreativeModeTabContentsEvent.
    public static ResourceKey<CreativeModeTab> TAB_AS = ResourceKey.create(Registries.CREATIVE_MODE_TAB, new ResourceLocation(AstralSorcery.MODID, "main"));

    public static final Rarity RARITY_CELESTIAL = Rarity.create("AS_CELESTIAL", ChatFormatting.BLUE);
    public static final Rarity RARITY_ARTIFACT = Rarity.create("AS_ARTIFACT", ChatFormatting.GOLD);
    public static final Rarity RARITY_VESTIGE = Rarity.create("AS_VESTIGE", ChatFormatting.RED);

    private CommonScheduler commonScheduler;
    private final List<ServerLifecycleListener> serverLifecycleListeners = Lists.newArrayList();

    private CommonConfig commonConfig;
    private ServerConfig serverConfig;
    private TickManager tickManager = null;

    public void initialize() {
        AstralSorcery.log.info("CommonProxy.initialize() - entering");
        this.commonScheduler = new CommonScheduler();

        this.commonConfig = new CommonConfig();
        this.serverConfig = new ServerConfig();

        AstralSorcery.log.info("CommonProxy.initialize() - initializing registries and handlers");
        RegistryData.init();
        RegistryGameRules.init();
        PacketChannel.registerPackets();
        RegistryIngredientTypes.init();
        RegistryAdvancements.init();
        AltarRecipeTypeHandler.init();
        PerkTypeHandler.init();
        ModifierManager.init();
        AstralSorcery.log.info("se van a registrar los signature items");
        //RegistryConstellations.registerSignatureItems();
        RegistryArgumentTypes.init();

        AstralSorcery.log.info("CommonProxy.initialize() - building configurations and registries");
        this.initializeConfigurations();
        ConfigRegistries.getRegistries().buildDataRegistries(this.serverConfig);

        if (this.tickManager == null) {
            AstralSorcery.log.warn("CommonProxy.initialize() - tickManager was null, creating new TickManager");
            this.tickManager = new TickManager();
        }
        this.attachTickListeners(tickManager::register);

        AstralSorcery.log.info("CommonProxy.initialize() - registering server lifecycle listeners");
        this.serverLifecycleListeners.add(ResearchIOThread.getInstance());
        this.serverLifecycleListeners.add(ServerLifecycleListener.wrap(EventHandlerCache::onServerStart, EventHandlerCache::onServerStop));
        this.serverLifecycleListeners.add(ServerLifecycleListener.wrap(CelestialGatewayHandler.INSTANCE::onServerStart, CelestialGatewayHandler.INSTANCE::onServerStop));
        this.serverLifecycleListeners.add(ServerLifecycleListener.start(PerkTree.PERK_TREE::setupServerPerkTree));
        this.serverLifecycleListeners.add(ServerLifecycleListener.start(PerkLevelManager::loadPerkLevels));
        this.serverLifecycleListeners.add(ServerLifecycleListener.stop(BlockBreakHelper::clearServerCache));
        this.serverLifecycleListeners.add(ServerLifecycleListener.stop(TileTreeBeacon.TreeWatcher::clearServerCache));
        this.serverLifecycleListeners.add(ServerLifecycleListener.stop(PlayerAffectionFlags::clearServerCache));

        SyncDataHolder.initialize();
        this.commonConfig.buildConfiguration();
        AstralSorcery.log.info("CommonProxy.initialize() - completed");
    }

    public void attachLifecycle(IEventBus modEventBus) {
        AstralSorcery.log.info("CommonProxy.attachLifecycle() - attaching lifecycle listeners to mod event bus");

        // 2. LISTENERS DE EVENTOS (Lógica)
        modEventBus.addListener(this::onCommonSetup);
        modEventBus.addListener(this::onEnqueueIMC);
        modEventBus.addListener(BaseConfiguration::refreshConfiguration);

        // 3. REGISTROS MANUALES / SISTEMA ANTIGUO
        AstralSorcery.log.debug("CommonProxy.attachLifecycle() - registering manual registry handlers");


        modEventBus.addListener(RegistryEntities::initAttributes);
        AstralSorcery.log.info("CommonProxy.attachLifecycle() - listeners attached");
    }

    public void attachEventHandlers(IEventBus eventBus) {
        AstralSorcery.log.info("CommonProxy.attachEventHandlers() - attaching event handlers");
        // Si el del padre es nulo, lo instanciamos nosotros YA.
        if (this.tickManager == null) {
            AstralSorcery.log.warn("CommonProxy.attachEventHandlers() - TickManager llegó nulo a Astral. Reparando...");
            this.tickManager = new TickManager();
        }

        // Ahora llamamos al método del TickManager que me pasaste
        this.tickManager.attachListeners(eventBus);

        // Y registramos los listeners específicos de Astral
        AstralSorcery.log.debug("CommonProxy.attachEventHandlers() - registering tick listeners");
        this.attachTickListeners(this.tickManager::register);

        eventBus.addListener(this::onRegisterCommands);
        // BuildCreativeModeTabContentsEvent se dispara en MinecraftForge.EVENT_BUS (bus de juego),
        // por lo que registrar este listener en el mod event bus puede no recibir el evento.
        // Registramos buildContents en el bus de juego aquí (eventBus proviene del invocador y
        // en llamada normal será el MinecraftForge.EVENT_BUS) para asegurarnos de recibirlo.
        eventBus.addListener(this::onServerStop);
        eventBus.addListener(this::onServerStopping);
        eventBus.addListener(this::onServerStarting);
        eventBus.addListener(this::onServerStarted);
        eventBus.addListener(this::onRegisterReloadListeners);

        AstralSorcery.log.info("CommonProxy.attachEventHandlers() - added core event listeners");

        EventHandlerInteract.attachListeners(eventBus);
        EventHandlerCache.attachListeners(eventBus);
        EventHandlerBlockStorage.attachListeners(eventBus);
        EventHandlerMisc.attachListeners(eventBus);
        EventHelperSpawnDeny.attachListeners(eventBus);
        EventHelperInvulnerability.attachListeners(eventBus);
        EventHelperEntityFreeze.attachListeners(eventBus);
        EventHelperDamageCancelling.attachListeners(eventBus);
        PerkAttributeLimiter.attachListeners(eventBus);

        eventBus.addListener(PlayerAmuletHandler::onEnchantmentAdd);
        eventBus.addListener(BlockDropCaptureAssist.INSTANCE::onDrop);
        eventBus.addListener(CelestialGatewayHandler.INSTANCE::onWorldInit);
        eventBus.addListener(EventPriority.LOW, TileTreeBeacon.TreeWatcher::onGrow);

        tickManager.attachListeners(eventBus);
        AstralSorcery.log.debug("CommonProxy.attachEventHandlers() - tickManager listeners attached");
        TransmissionChunkTracker.INSTANCE.attachListeners(eventBus);

        BlockChangeNotifier.addListener(new EventHandlerAutoLink());
        AstralSorcery.log.debug("CommonProxy.attachEventHandlers() - BlockChangeNotifier listener added");

        Mods.CRAFTTWEAKER.executeIfPresent(() -> () -> IntegrationCraftTweaker.attachListeners(eventBus));
        AstralSorcery.log.info("CommonProxy.attachEventHandlers() - completed attaching event handlers");
    }

    public void attachTickListeners(Consumer<ITickHandler> registrar) {
        registrar.accept(this.commonScheduler);
        registrar.accept(StarlightTransmissionHandler.getInstance());
        registrar.accept(StarlightUpdateHandler.getInstance());
        registrar.accept(SyncDataHolder.getTickInstance());
        registrar.accept(LinkHandler.getInstance());
        registrar.accept(SkyHandler.getInstance());
        registrar.accept(PlayerAmuletHandler.INSTANCE);
        registrar.accept(PerkTickHelper.INSTANCE);
        registrar.accept(PatreonManager.INSTANCE);
        registrar.accept(TimeStopController.INSTANCE);
        registrar.accept(AlignmentChargeHandler.INSTANCE);
        registrar.accept(ModifierManager.INSTANCE);
        registrar.accept(EventHelperEnchantmentTick.INSTANCE);

        EventHelperTemporaryFlight.attachTickListener(registrar);
        EventHelperSpawnDeny.attachTickListener(registrar);
        EventHelperInvulnerability.attachTickListener(registrar);
        EventHelperEntityFreeze.attachTickListener(registrar);
        PerkCooldownHelper.attachTickListeners(registrar);
        PlayerAffectionFlags.attachTickListeners(registrar);
    }

    protected void initializeConfigurations() {
        ConfigRegistries.getRegistries().addDataRegistry(FluidRarityRegistry.INSTANCE);
        ConfigRegistries.getRegistries().addDataRegistry(TechnicalEntityRegistry.INSTANCE);
        ConfigRegistries.getRegistries().addDataRegistry(TileAccelerationBlacklistRegistry.INSTANCE);
        ConfigRegistries.getRegistries().addDataRegistry(AmuletEnchantmentRegistry.INSTANCE);
        ConfigRegistries.getRegistries().addDataRegistry(WeightedPerkAttributeRegistry.INSTANCE);
        ConfigRegistries.getRegistries().addDataRegistry(OreItemRarityRegistry.VOID_TRASH_REWARD);
        ConfigRegistries.getRegistries().addDataRegistry(OreBlockRarityRegistry.STONE_ENRICHMENT);
        ConfigRegistries.getRegistries().addDataRegistry(OreBlockRarityRegistry.MINERALIS_RITUAL);
        ConfigRegistries.getRegistries().addDataRegistry(EntityTransmutationRegistry.INSTANCE);

        ToolsConfig.CONFIG.newSubSection(WandsConfig.CONFIG);
        MachineryConfig.CONFIG.newSubSection(TileTreeBeacon.Config.CONFIG);

        this.serverConfig.addConfigEntry(GeneralConfig.CONFIG);
        this.serverConfig.addConfigEntry(ToolsConfig.CONFIG);
        this.serverConfig.addConfigEntry(EntityConfig.CONFIG);
        this.serverConfig.addConfigEntry(CraftingConfig.CONFIG);
        this.serverConfig.addConfigEntry(LightNetworkConfig.CONFIG);
        this.serverConfig.addConfigEntry(LogConfig.CONFIG);
        this.serverConfig.addConfigEntry(PerkConfig.CONFIG);
        this.serverConfig.addConfigEntry(AmuletRandomizeHelper.CONFIG);
        this.serverConfig.addConfigEntry(MachineryConfig.CONFIG);

        RegistryPerks.initConfig(PerkConfig.CONFIG::newSubSection);

        this.commonConfig.addConfigEntry(CommonGeneralConfig.CONFIG);
        this.commonConfig.addConfigEntry(WorldGenConfig.CONFIG);

        ConstellationEffectRegistry.addConfigEntries(this.serverConfig);
        MantleEffectRegistry.addConfigEntries(this.serverConfig);
    }

    public hellfirepvp.observerlib.common.util.tick.TickManager getTickManager() {
        if (this.tickManager == null) {
            // 1. Obtenemos el proxy de ObserverLib (ya sabemos que es un CommonProxy o ClientProxy)
            hellfirepvp.observerlib.common.CommonProxy observerProxy = hellfirepvp.observerlib.ObserverLib.getProxy();

            if (observerProxy != null) {
                try {
                    // 2. Buscamos el campo privado 'tickManager' en la clase CommonProxy
                    java.lang.reflect.Field field = hellfirepvp.observerlib.common.CommonProxy.class.getDeclaredField("tickManager");

                    // 3. Rompemos el candado de visibilidad de Java
                    field.setAccessible(true);

                    // 4. Extraemos la instancia exacta que se creó en el initialize() de ObserverLib
                    this.tickManager = (hellfirepvp.observerlib.common.util.tick.TickManager) field.get(observerProxy);

                } catch (NoSuchFieldException e) {
                    AstralSorcery.log.error("No se encontró el campo 'tickManager' en CommonProxy de ObserverLib.");
                } catch (IllegalAccessException e) {
                    AstralSorcery.log.error("No se pudo acceder al campo 'tickManager' en ObserverLib por restricciones de seguridad.");
                } catch (Exception e) {
                    AstralSorcery.log.error("Error inesperado al extraer el TickManager: " + e.getMessage());
                }
            }
        }
        return this.tickManager;
    }

    // Utils

    public FakePlayer getASFakePlayerServer(ServerLevel world) {
        return FakePlayerFactory.get(world, new GameProfile(FAKEPLAYER_UUID, "AS-FakePlayer"));
    }

    public File getASServerDataDirectory() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) return null;

        File dir = server.getWorldPath(LevelResource.ROOT).resolve(AstralSorcery.MODID).toFile();
        if (!dir.exists()) dir.mkdirs();
        return dir;
    }

    public void scheduleClientside(Runnable r, int tickDelay) {}

    public void scheduleClientside(Runnable r) {
        this.scheduleClientside(r, 0);
    }

    public void scheduleDelayed(Runnable r, int tickDelay) {
        this.commonScheduler.addRunnable(r, tickDelay);
    }

    public void scheduleDelayed(Runnable r) {
        this.scheduleDelayed(r, 0);
    }

    // GUI stuff

    public void openGuiClient(GuiType type, CompoundTag data) {
        //No-Op
    }

    public void openGui(Player player, GuiType type, Object... data) {
        if (player instanceof ServerPlayer && !(player instanceof FakePlayer)) {
            PktOpenGui pkt = new PktOpenGui(type, type.serializeArguments(data));
            PacketChannel.CHANNEL.sendToPlayer(player, pkt);
        }
    }

    // Mod events

    public void onCommonSetup(FMLCommonSetupEvent event) {
        AstralSorcery.log.info("CommonProxy.onCommonSetup() - enqueueing common setup work");
        event.enqueueWork(() -> {
            AstralSorcery.log.info("CommonProxy.onCommonSetup() - running common setup work");
            this.serverConfig.buildConfiguration();
            RegistryCapabilities.init(MinecraftForge.EVENT_BUS);
            StarlightNetworkRegistry.setupRegistry();
            CollisionManager.init();
            AstralSorcery.log.info("CommonProxy.onCommonSetup() - completed common setup work");
        });
    }

    private void onRegisterCommands(RegisterCommandsEvent event) {
        CommandAstralSorcery.register(event.getDispatcher());
    }

    private void onEnqueueIMC(InterModEnqueueEvent event) {
        Mods.CURIOS.executeIfPresent(() -> IntegrationCurios::initIMC);
    }

    // Generic events

    private void onRegisterReloadListeners(AddReloadListenerEvent event) {
        event.addListener(PerkTreeLoader.INSTANCE);
    }

    private void onServerStarted(ServerStartedEvent event) {
        this.serverLifecycleListeners.forEach(ServerLifecycleListener::onServerStart);
    }

    private void onServerStarting(ServerStartingEvent event) {

    }

    private void onServerStopping(ServerStoppingEvent event) {
        this.serverLifecycleListeners.forEach(ServerLifecycleListener::onServerStop);
    }

    private void onServerStop(ServerStoppedEvent event) {
    }
}
