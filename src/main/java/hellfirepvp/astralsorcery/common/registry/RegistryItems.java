/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.registry;

import com.google.common.collect.Lists;
import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.CommonProxy;
import hellfirepvp.astralsorcery.common.block.base.CustomItemBlock;
import hellfirepvp.astralsorcery.common.block.base.CustomItemBlockProperties;
import hellfirepvp.astralsorcery.common.block.tile.BlockCelestialCrystalCluster;
import hellfirepvp.astralsorcery.common.block.tile.BlockGemCrystalCluster;
import hellfirepvp.astralsorcery.common.item.*;
import hellfirepvp.astralsorcery.common.item.armor.ItemMantle;
import hellfirepvp.astralsorcery.common.item.base.client.ItemDynamicColor;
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
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.lib.ItemsAS;
import hellfirepvp.astralsorcery.common.util.NameUtil;
import hellfirepvp.astralsorcery.common.util.dispenser.FluidContainerDispenseBehavior;
import net.minecraft.client.renderer.item.ItemProperties; // ItemModelsProperties -> ItemProperties
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.IEventBus;

import java.util.List;
import java.util.Locale;

import static hellfirepvp.astralsorcery.common.lib.ItemsAS.*;
import static hellfirepvp.astralsorcery.common.registry.RegistryFluids.ITEMS;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryItems
 * Created by HellFirePvP
 * Date: 01.06.2019 / 13:57
 */
public class RegistryItems {

    private static boolean registeredToBus = false;

    private RegistryItems() {}

    /**
     * Inicializa el registro central de ítems y gatilla la creación de los BlockItems.
     */
    public static void init(IEventBus bus) {
        if (!registeredToBus) {
            // Llamamos al método que acabamos de poner en ItemsAS
            ItemsAS.register(bus);
            registeredToBus = true;
        }
        // Registramos de forma diferida segura los ítems de los bloques
        registerItemBlocks();
    }

    /**
     * Recorre la lista de bloques e inyecta dinámicamente sus BlockItems en el registro de ItemsAS.
     */
    private static void registerItemBlocks() {
        RegistryBlocks.ITEM_BLOCKS.forEach(blockObj -> {
            String name = blockObj.getId().getPath();

            ItemsAS.ITEMS.register(name, () -> {
                Block block = blockObj.get();
                if (block instanceof CustomItemBlock customBlock) {
                    return customBlock.createItemBlock(buildItemBlockProperties(block));
                }
                return new BlockItem(block, new Item.Properties());
            });
        });
    }

    private static Item.Properties buildItemBlockProperties(Block block) {
        Item.Properties props = new Item.Properties();

        if (block instanceof CustomItemBlockProperties custom) {
            if (!custom.canItemBeRepaired()) {
                props = props.stacksTo(1);
            }
            props = props.rarity(custom.getItemRarity());
            props = props.stacksTo(custom.getItemMaxStackSize());
            if (custom.getItemMaxDamage() > 0) {
                props = props.durability(custom.getItemMaxDamage());
            }
            if (custom.getContainerItem() != null) {
                props = props.craftRemainder(custom.getContainerItem());
            }
        }
        return props;
    }

    @OnlyIn(Dist.CLIENT)
    public static void registerColors(RegisterColorHandlersEvent.Item event) {
        // Lee directamente los ítems registrados en busca de colores dinámicos
        ItemsAS.ITEMS.getEntries().forEach(regObj -> {
            if (regObj.isPresent() && regObj.get() instanceof ItemDynamicColor dynamic) {
                event.register((stack, tintIndex) -> dynamic.getColor(stack, tintIndex), regObj.get());
            }
        });
    }

    @OnlyIn(Dist.CLIENT)
    public static void registerItemProperties() {
        ItemProperties.register(INFUSED_GLASS.get(), new ResourceLocation(AstralSorcery.MODID, "engraved"),
                (stack, level, entity, seed) -> ItemInfusedGlass.getEngraving(stack) != null ? 1F : 0F
        );

        ItemProperties.register(KNOWLEDGE_SHARE.get(), new ResourceLocation(AstralSorcery.MODID, "written"),
                (stack, level, entity, seed) -> ItemKnowledgeShare.isCreative(stack) || ItemKnowledgeShare.getKnowledge(stack) != null ? 1F : 0F
        );

        ItemProperties.register(RESONATOR.get(), new ResourceLocation(AstralSorcery.MODID, "upgrade"),
                (stack, level, entity, seed) -> {
                    if (!(entity instanceof Player player)) {
                        return ItemResonator.ResonatorUpgrade.STARLIGHT.ordinal() / (float) ItemResonator.ResonatorUpgrade.values().length;
                    }
                    return ItemResonator.getCurrentUpgrade(player, stack).ordinal() / (float) ItemResonator.ResonatorUpgrade.values().length;
                }
        );

        ItemProperties.register(BlocksAS.CELESTIAL_CRYSTAL_CLUSTER.get().asItem(),
                new ResourceLocation(AstralSorcery.MODID, "stage"),
                (stack, level, entity, seed) -> (float) stack.getDamageValue() / 4.0F
        );

        ItemProperties.register(BlocksAS.GEM_CRYSTAL_CLUSTER.get().asItem(),
                new ResourceLocation(AstralSorcery.MODID, "stage"),
                (stack, level, entity, seed) -> (float) stack.getDamageValue() / 2.0F
        );
    }
}
