/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.item.lens;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.CommonProxy;
import hellfirepvp.astralsorcery.common.data.config.entry.GeneralConfig;
import hellfirepvp.astralsorcery.common.lib.ColorsAS;
import hellfirepvp.astralsorcery.common.lib.ItemsAS;
import hellfirepvp.astralsorcery.common.util.ASDamageTypes;
import hellfirepvp.astralsorcery.common.util.DamageUtil;
import hellfirepvp.astralsorcery.common.util.PartialEffectExecutor;
import hellfirepvp.astralsorcery.common.util.data.Vector3;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: ItemColoredLensDamage
 * Created by HellFirePvP
 * Date: 21.09.2019 / 19:31
 */
public class ItemColoredLensDamage extends ItemColoredLens {

    private static final ColorTypeDamage COLOR_TYPE_DAMAGE = new ColorTypeDamage();

    public ItemColoredLensDamage(Item.Properties properties) {
        super(COLOR_TYPE_DAMAGE, properties);
    }

    private static class ColorTypeDamage extends LensColorType {

        public ColorTypeDamage() {
            super(AstralSorcery.key("damage"),
                    TargetType.ENTITY,
                    () -> new ItemStack(ItemsAS.COLORED_LENS_DAMAGE.get()),
                    ColorsAS.COLORED_LENS_DAMAGE,
                    0.2F,
                    false);
        }

        @Override
        public void entityInBeam(Level world, Vector3 origin, Vector3 target, Entity entity, PartialEffectExecutor executor) {
            if (world.isClientSide() || !(entity instanceof LivingEntity)) {
                return;
            }
            executor.executeAll(() -> {
                if (entity instanceof Player) {
                    if (!GeneralConfig.CONFIG.doColoredLensesAffectPlayers.get() ||
                            entity.getServer() == null ||
                            !entity.getServer().isPvpAllowed()) {
                        return;
                    }
                }
                DamageSource astralDamage = new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE)
                        .getHolderOrThrow(ASDamageTypes.STELLAR));
                DamageUtil.attackEntityFrom(entity, astralDamage, 1.5F);
            });
        }

        @Override
        public void blockInBeam(Level world, BlockPos pos, BlockState state, PartialEffectExecutor executor) {}
    }
}
