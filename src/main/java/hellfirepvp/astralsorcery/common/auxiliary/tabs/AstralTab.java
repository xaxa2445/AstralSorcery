package hellfirepvp.astralsorcery.common.auxiliary.tabs;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.lib.ItemsAS;
import hellfirepvp.astralsorcery.common.registry.RegistryBlocks;
import hellfirepvp.astralsorcery.common.registry.RegistryItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;

public class AstralTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AstralSorcery.MODID);

    private static final Set<RegistryObject<?>> HIDDEN_BLOCKS = Set.of(
            BlocksAS.TREE_BEACON_COMPONENT,
            BlocksAS.FLARE_LIGHT,
            BlocksAS.TRANSLUCENT_BLOCK,
            BlocksAS.VANISHING,
            BlocksAS.STRUCTURAL
    );

    public static final RegistryObject<CreativeModeTab> ASTRAL_TAB = CREATIVE_MODE_TABS.register("astral_tab", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.astral_tab"))
                    .icon(() -> new ItemStack(ItemsAS.TOME.get()))
                    .displayItems((parameters, output) -> {

                        // 2. Filtramos los bloques usando el Set de arriba
                        RegistryBlocks.BLOCKS.getEntries().forEach(b -> {
                            if (!HIDDEN_BLOCKS.contains(b)) {
                                output.accept(b.get());
                            }
                        });

                        // 3. Añadimos todos los ítems (si no tienes ninguno que ocultar)
                        ItemsAS.ITEMS.getEntries().forEach(i -> output.accept(i.get()));
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
