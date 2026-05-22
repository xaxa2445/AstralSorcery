/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.mixin;

import hellfirepvp.astralsorcery.common.data.research.PlayerProgress;
import hellfirepvp.astralsorcery.common.data.research.ResearchHelper;
import hellfirepvp.astralsorcery.common.perk.node.key.KeyMagnetDrops;
import hellfirepvp.astralsorcery.common.util.item.ItemUtils;
import hellfirepvp.astralsorcery.common.util.loot.LootUtil;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext; // net.minecraft.loot -> world.level.storage.loot
import net.minecraft.world.level.storage.loot.LootParams; // LootParameters -> LootParams (en algunas versiones)
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets; // LootParameterSets -> LootContextParamSets
import net.minecraft.world.level.storage.loot.parameters.LootContextParams; // LootParameters -> LootContextParams
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.fml.LogicalSide;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.type.capability.ICuriosItemHandler;

import java.util.List;
import java.util.function.Consumer;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: MixinForgeHooks
 * Created by HellFirePvP
 * Date: 01.01.2022 / 10:06
 */
@Mixin(LootTable.class)
public class MixinForgeHooks {

    @Inject(
            method = "getRandomItems(Lnet/minecraft/world/level/storage/loot/LootContext;Ljava/util/function/Consumer;)V",
            at = @At("HEAD"), // Interceptamos al inicio para alterar el comportamiento del Consumer
            cancellable = true
    )
    private void runLootTeleportation(LootContext context, Consumer<ItemStack> outputConsumer, CallbackInfo ci) {

        // 1. Verificación del set (LootContextParamSets.BLOCK)
        if (!LootUtil.doesContextFulfillSet(context, LootContextParamSets.BLOCK)) {
            return;
        }

        // 2. Verificación de la entidad que rompe (Player)
        Entity e = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        if (!(e instanceof Player player)) {
            return;
        }

        // 3. Verificación del progreso/perk de Astral Sorcery
        PlayerProgress prog = ResearchHelper.getProgress(player, LogicalSide.SERVER);
        if (!prog.isValid() || !prog.getPerkData().hasPerkEffect(perk -> perk instanceof KeyMagnetDrops)) {
            return;
        }

        // 4. Compatibilidad con Curios (Evitar duplicación)
        ItemStack tool = context.getParamOrNull(LootContextParams.TOOL);
        if (tool != null && tool.hasTag() && tool.getOrCreateTag().contains("HasCuriosFortuneBonus")) {
            // Envolvemos el outputConsumer original para atrapar los ítems que saldrían al suelo
            // y desviarlos directo al inventario del jugador
            redirectLootToPlayer(context, outputConsumer, player);
            ci.cancel(); // Cancelamos la ejecución vanilla para usar nuestra redirección
            return;
        }

        // 5. Acceso a la API de Curios en 1.20.1
        int curiosFortuneBonus = CuriosApi.getCuriosInventory(player)
                .map(handler -> handler.getFortuneLevel(context))
                .orElse(0);

        if (curiosFortuneBonus > 0) {
            return; // Curios re-procesará el loot después, salimos
        }

        // 6. Flujo normal de teletransportación de ítems
        redirectLootToPlayer(context, outputConsumer, player);
        ci.cancel(); // Evitamos que Minecraft intente dropear los ítems en el suelo
    }

    /**
     * Método auxiliar que procesa los ítems que generaría la tabla original
     * e intenta meterlos al inventario del jugador.
     */
    private void redirectLootToPlayer(LootContext context, Consumer<ItemStack> originalConsumer, Player player) {
        // Ejecutamos la lógica interna de la LootTable pasándole un consumidor personalizado
        // Cast obligatorio a LootTable (puesto que estamos dentro del Mixin de dicha clase)
        ((LootTable) (Object) this).getRandomItemsRaw(context, stack -> {
            // Intentamos darle el ítem al jugador
            ItemStack remaining = ItemUtils.dropItemToPlayer(player, stack);

            // Si el inventario estaba lleno o algo falló, enviamos lo que sobró al consumidor original
            // para que caiga al suelo normalmente y no se pierda el botín
            if (!remaining.isEmpty()) {
                originalConsumer.accept(remaining);
            }
        });
    }
}
