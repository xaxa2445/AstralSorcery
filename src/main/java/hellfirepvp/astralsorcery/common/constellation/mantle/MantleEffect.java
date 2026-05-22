/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.constellation.mantle;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.client.effect.function.VFXAlphaFunction;
import hellfirepvp.astralsorcery.client.effect.function.VFXColorFunction;
import hellfirepvp.astralsorcery.client.effect.handler.EffectHelper;
import hellfirepvp.astralsorcery.client.effect.vfx.FXFacingParticle;
import hellfirepvp.astralsorcery.client.lib.EffectTemplatesAS;
import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import hellfirepvp.astralsorcery.common.constellation.IWeakConstellation;
import hellfirepvp.astralsorcery.common.data.config.base.ConfigEntry;
import hellfirepvp.astralsorcery.common.event.PlayerAffectionFlags;
import hellfirepvp.astralsorcery.common.item.armor.ItemMantle;
import hellfirepvp.astralsorcery.common.util.MiscUtils;
import hellfirepvp.astralsorcery.common.util.data.Vector3;
import hellfirepvp.astralsorcery.common.util.nbt.NBTHelper;
import hellfirepvp.observerlib.common.util.tick.ITickHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.LogicalSide;

import javax.annotation.Nonnull;
import java.awt.*;
import java.util.EnumSet;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: MantleEffect
 * Created by HellFirePvP
 * Date: 17.02.2020 / 20:13
 */
public abstract class MantleEffect implements ITickHandler {

    protected static final Random rand = new Random();

    // 1. Cambiamos el campo a un Supplier diferido
    private final Supplier<? extends IConstellation> constellationSupplier;

    // Estos campos ya no pueden ser finales estáticos porque se resuelven dinámicamente
    private PlayerAffectionFlags.AffectionFlag playerAffectionFlag;
    private ResourceLocation registryName;
    private boolean initialized = false;

    // 2. El constructor ahora recibe el Supplier de forma segura sin evaluar
    public MantleEffect(Supplier<? extends IConstellation> constellationSupplier) {
        this.constellationSupplier = constellationSupplier;

        // Adjuntar escuchas es seguro en el constructor ya que no requiere el objeto de la constelación
        this.attachEventListeners(MinecraftForge.EVENT_BUS);
        this.attachTickHandlers(AstralSorcery.getProxy().getTickManager()::register);
    }

    /**
     * Inicializa las variables internas la primera vez que se requiere la constelación en runtime.
     */
    private void ensureInitialized() {
        if (this.initialized) return;

        IConstellation constellation = this.constellationSupplier.get();
        if (constellation != null) {
            this.registryName = constellation.getRegistryName();
            this.playerAffectionFlag = new PlayerAffectionFlags.NoOpAffectionFlag(
                    AstralSorcery.key("mantle_effect_" + constellation.getSimpleName())
            );
        } else {
            this.registryName = AstralSorcery.key("none");
            this.playerAffectionFlag = null;
        }
        this.initialized = true;
    }

    public ResourceLocation getID() {
        ensureInitialized();
        return this.registryName;
    }

    public final IConstellation getAssociatedConstellation() {
        return this.constellationSupplier.get();
    }

    public abstract Config getConfig();

    public final PlayerAffectionFlags.AffectionFlag getPlayerAffectionFlag() {
        ensureInitialized();
        return playerAffectionFlag;
    }

    protected void attachEventListeners(IEventBus bus) {}

    protected void attachTickHandlers(Consumer<ITickHandler> registrar) {
        if (this.usesTickMethods()) {
            registrar.accept(this);
        }
    }

    protected void tickServer(Player player) {}

    @OnlyIn(Dist.CLIENT)
    protected void tickClient(Player player) {}

    protected boolean usesTickMethods() {
        return false;
    }

    @OnlyIn(Dist.CLIENT)
    protected void playCapeSparkles(Player player, float chance) {
        if (player == Minecraft.getInstance().player && Minecraft.getInstance().options.getCameraType().isFirstPerson()) {
            chance *= 0.1F;
        }
        if (rand.nextFloat() < chance && this.getAssociatedConstellation() != null) {
            Color c = this.getAssociatedConstellation().getConstellationColor();
            if (c != null) {
                float width = player.getBbWidth() * 0.8F;
                double x = player.getX() + rand.nextFloat() * width * (rand.nextBoolean() ? 1 : -1);
                double y = player.getY() + rand.nextFloat() * (player.getBbHeight() / 3);
                double z = player.getZ() + rand.nextFloat() * width * (rand.nextBoolean() ? 1 : -1);
                Vector3 pos = new Vector3(x, y, z);

                FXFacingParticle fx = this.spawnFacingParticle(player, pos)
                        .color(VFXColorFunction.constant(c))
                        .alpha(VFXAlphaFunction.FADE_OUT)
                        .setScaleMultiplier(0.4F + rand.nextFloat() * 0.4F)
                        .setMaxAge(20 + rand.nextInt(10));
                if (rand.nextInt(3) == 0) {
                    fx.color(VFXColorFunction.constant(this.getAssociatedConstellation().getTierRenderColor()));
                }

                if (rand.nextFloat() > 0.35F) {
                    this.spawnFacingParticle(player, pos)
                            .color(VFXColorFunction.WHITE)
                            .alpha(VFXAlphaFunction.FADE_OUT)
                            .setScaleMultiplier(0.2F + rand.nextFloat() * 0.2F)
                            .setMaxAge(10 + rand.nextInt(10));
                }
            }
        }
    }

    @Nonnull
    @OnlyIn(Dist.CLIENT)
    protected FXFacingParticle spawnFacingParticle(Player player, Vector3 at) {
        return EffectHelper.of(EffectTemplatesAS.GENERIC_PARTICLE)
                .setOwner(player.getUUID())
                .spawn(at);
    }

    @Override
    public final void tick(TickEvent.Type type, Object... context) {
        if (!this.getConfig().enabled.get() || this.getAssociatedConstellation() == null) {
            return;
        }

        Player pl = (Player) context[0];
        LogicalSide side = (LogicalSide) context[1];
        boolean hasMantle = ItemMantle.getEffect(pl, this.getAssociatedConstellation()) != null;
        if (!hasMantle) {
            return;
        }

        if (side.isServer()) {
            if (!(pl instanceof ServerPlayer) || MiscUtils.isPlayerFakeMP((ServerPlayer) pl)) {
                return;
            }
            if (this.getPlayerAffectionFlag() != null) {
                PlayerAffectionFlags.markPlayerAffected(pl, this.getPlayerAffectionFlag());
            }
            this.tickServer(pl);
        } else {
            this.tickClient(pl);
        }
    }

    @Nonnull
    protected CompoundTag getData(LivingEntity entity) {
        if (entity == null) {
            return new CompoundTag();
        }
        ItemStack stack = entity.getItemBySlot(EquipmentSlot.CHEST);
        if (stack.isEmpty() || !(stack.getItem() instanceof ItemMantle)) {
            return new CompoundTag();
        }
        return NBTHelper.getPersistentData(stack);
    }

    @Override
    public EnumSet<TickEvent.Type> getHandledTypes() {
        return EnumSet.of(TickEvent.Type.PLAYER);
    }

    @Override
    public boolean canFire(TickEvent.Phase phase) {
        return phase == TickEvent.Phase.END;
    }

    @Override
    public String getName() {
        return this.getClass().getName();
    }

    public static class Config extends ConfigEntry {
        private final boolean defaultEnabled = true;
        public ForgeConfigSpec.BooleanValue enabled;

        public Config(String constellationName) {
            super(String.format("constellation.mantle.%s", constellationName));
        }

        @Override
        public void createEntries(ForgeConfigSpec.Builder cfgBuilder) {
            this.enabled = cfgBuilder
                    .comment("Set this to false to disable this mantle effect")
                    .translation(translationKey("enabled"))
                    .define("enabled", this.defaultEnabled);
        }
    }

    public static final class Empty extends MantleEffect {
        // Para la instancia vacía pasamos una lambda que devuelva null siempre de forma segura
        public Empty() {
            super(() -> null);
        }

        @Override
        public Config getConfig() {
            return new Config("none") {
                @Override
                public void createEntries(ForgeConfigSpec.Builder cfgBuilder) {
                    this.enabled = cfgBuilder.define("enabled", false);
                }
            };
        }

        @Override
        protected boolean usesTickMethods() {
            return false;
        }
    }
}
