/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.datagen.data.tags;

import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.lib.ItemsAS;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

import static hellfirepvp.astralsorcery.common.lib.TagsAS.Items.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: AstralItemTagsProvider
 * Created by HellFirePvP
 * Date: 06.03.2020 / 21:15
 */
public class AstralItemTagsProvider extends ItemTagsProvider {

    public AstralItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                                  CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper fileHelper) {
        // 1.20.1: Requiere la referencia a los tags de bloques para la herencia de etiquetas
        super(output, lookupProvider, blockTags, AstralSorcery.MODID, fileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(ItemTags.LECTERN_BOOKS)
                .add(ItemsAS.TOME.get());

        this.tag(CURIOS_NECKLACE)
                .add(ItemsAS.ENCHANTMENT_AMULET.get());

        this.tag(FORGE_GEM_AQUAMARINE)
                .add(ItemsAS.AQUAMARINE.get());

        this.tag(COLORED_LENS)
                .add(ItemsAS.COLORED_LENS_BREAK.get())
                .add(ItemsAS.COLORED_LENS_DAMAGE.get())
                .add(ItemsAS.COLORED_LENS_FIRE.get())
                .add(ItemsAS.COLORED_LENS_GROWTH.get())
                .add(ItemsAS.COLORED_LENS_PUSH.get())
                .add(ItemsAS.COLORED_LENS_REGENERATION.get())
                .add(ItemsAS.COLORED_LENS_SPECTRAL.get());
        this.tag(DUSTS_STARDUST)
                .add(ItemsAS.STARDUST.get());
        this.tag(INGOTS_STARMETAL)
                .add(ItemsAS.STARMETAL_INGOT.get());

        this.tag(Tags.Items.ORES)
                .add(BlocksAS.STARMETAL_ORE.get().asItem())
                .add(BlocksAS.AQUAMARINE_SAND_ORE.get().asItem())
                .add(BlocksAS.ROCK_CRYSTAL_ORE.get().asItem());
    }
}
