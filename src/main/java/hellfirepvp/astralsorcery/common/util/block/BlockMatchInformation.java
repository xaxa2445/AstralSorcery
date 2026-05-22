/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.util.block;

import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import hellfirepvp.astralsorcery.common.util.data.ByteBufUtils;
import hellfirepvp.astralsorcery.common.util.data.JsonHelper;
import hellfirepvp.astralsorcery.common.util.item.ItemUtils;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nonnull;
import java.util.function.Predicate;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: BlockMatchInformation
 * Created by HellFirePvP
 * Date: 13.10.2019 / 10:07
 */
public class BlockMatchInformation implements Predicate<BlockState> {

    private ItemStack display; // Quitamos el 'final' para permitir asignación tardía si es necesario
    private BlockState matchState;
    private boolean matchExact;
    private TagKey<Block> matchTag;

    public BlockMatchInformation(TagKey<Block> matchTag) {
        this(matchTag, createDisplayStack(matchTag));
    }

    public BlockMatchInformation(TagKey<Block> matchTag, ItemStack display) {
        this.matchTag = matchTag;
        this.display = display;

        // CORRECCIÓN: Si el tag está vacío durante el inicio (Datapack Registry Sync),
        // asignamos una barrera temporal (como piedra o el ítem del tag si existiera) en lugar de lanzar una excepción catastrófica.
        if (this.display.isEmpty()) {
            this.display = new ItemStack(Items.BARRIER);
        }
    }

    public BlockMatchInformation(BlockState matchState, boolean matchExact) {
        this(matchState, ItemUtils.createBlockStack(matchState), matchExact);
    }

    public BlockMatchInformation(BlockState matchState, ItemStack display, boolean matchExact) {
        this.matchState = matchState;
        this.display = display;
        this.matchExact = matchExact;

        if (this.display.isEmpty()) {
            this.display = new ItemStack(Items.BARRIER);
        }
    }

    private static ItemStack createDisplayStack(TagKey<Block> blockTag) {
        var tagContents = BuiltInRegistries.BLOCK.getTag(blockTag);
        if (tagContents.isPresent() && !tagContents.get().stream().toList().isEmpty()) {
            for (var holder : tagContents.get()) {
                ItemStack blockStack = ItemUtils.createBlockStack(holder.value().defaultBlockState());
                if (!blockStack.isEmpty()) {
                    return blockStack;
                }
            }
        }
        return ItemStack.EMPTY;
    }

    public boolean isValid() {
        if (this.matchState != null && this.matchState.getBlock() instanceof AirBlock) {
            return false;
        }
        return true;
    }

    @Nonnull
    public ItemStack getDisplayStack() {
        // CORRECCIÓN DE SEGURIDAD LATE-INIT: Si el display quedó como barrera temporal por culpa de la carga temprana de los Tags,
        // intentamos resolver el bloque real en tiempo de ejecución cuando el JEI o el altar soliciten renderizarlo.
        if (this.display.getItem() == Items.BARRIER && this.matchTag != null) {
            ItemStack realStack = createDisplayStack(this.matchTag);
            if (!realStack.isEmpty()) {
                this.display = realStack;
            }
        }
        return this.display.copy();
    }

    @Override
    public boolean test(BlockState state) {
        if (this.matchState != null) {
            return this.matchExact ?
                    BlockUtils.matchStateExact(state, this.matchState) :
                    state.is(this.matchState.getBlock());
        }
        if (this.matchTag != null) {
            return state.is(this.matchTag);
        }
        return false;
    }

    public static BlockMatchInformation read(JsonObject object) {
        if (object.has("block")) {
            BlockState state = BlockStateHelper.deserializeObject(object);
            boolean fullyDefined = !BlockStateHelper.isMissingStateInformation(object);
            ItemStack display = new ItemStack(state.getBlock());
            if (object.has("display")) {
                display = JsonHelper.getItemStack(object, "display");
            }
            return new BlockMatchInformation(state, display, fullyDefined);
        } else if (object.has("tag")) {
            // Adaptación de lectura de tags para compatibilidad con data-loaders modernos
            String tagString = object.get("tag").getAsString();
            TagKey<Block> blockTag = TagKey.create(Registries.BLOCK, new ResourceLocation(tagString));

            ItemStack display = ItemStack.EMPTY;
            if (object.has("display")) {
                display = JsonHelper.getItemStack(object, "display");
            }

            return new BlockMatchInformation(blockTag, display);
        }
        throw new JsonSyntaxException("Neither block nor tag defined for block transmutation match information!");
    }

    public JsonObject serializeJson() {
        JsonObject out = new JsonObject();
        if (this.matchState != null) {
            BlockStateHelper.serializeObject(out, this.matchState, this.matchExact);
            out.add("display", JsonHelper.serializeItemStack(this.getDisplayStack()));
        } else if (this.matchTag != null) {
            out.add("tag", new JsonPrimitive(this.matchTag.location().toString()));
            // Forzamos la escritura del display stack para que el JSON guarde el fallback de generación
            out.add("display", JsonHelper.serializeItemStack(this.getDisplayStack()));
        }
        return out;
    }

    public static BlockMatchInformation read(FriendlyByteBuf buf) {
        int type = buf.readInt();
        ItemStack display = ByteBufUtils.readItemStack(buf);
        switch (type) {
            case 0:
                BlockState state = ByteBufUtils.readBlockState(buf);
                boolean exactMatch = buf.readBoolean();
                return new BlockMatchInformation(state, display, exactMatch);
            case 1:
                ResourceLocation tagId = buf.readResourceLocation();
                return new BlockMatchInformation(TagKey.create(Registries.BLOCK, tagId), display);
        }
        throw new IllegalArgumentException("Unknown block transmutation match type: " + type);
    }

    public void serialize(FriendlyByteBuf buf) {
        int type = this.matchState != null ? 0 : 1;
        buf.writeInt(type);
        ByteBufUtils.writeItemStack(buf, this.getDisplayStack()); // Usamos el getter corregido

        if (type == 0) {
            ByteBufUtils.writeBlockState(buf, this.matchState);
            buf.writeBoolean(this.matchExact);
        } else {
            buf.writeResourceLocation(this.matchTag.location());
        }
    }
}