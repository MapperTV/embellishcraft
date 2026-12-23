package tv.mapper.embellishcraft.lights.item;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import org.apache.commons.lang3.tuple.Pair;
import tv.mapper.embellishcraft.lights.block.InitLightBlocks;



public class InitLightItems
{

    public static final Map<DyeColor, BlockItem> TABLE_LAMP_ITEMS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, InitLightBlocks.REGISTRAR.blockItem(type.getSerializedName() + "_table_lamp", InitLightBlocks.TABLE_LAMP_BLOCKS.get(type)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, BlockItem> MANUAL_TABLE_LAMP_ITEMS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, InitLightBlocks.REGISTRAR.blockItem(type.getSerializedName() + "_manual_table_lamp", InitLightBlocks.MANUAL_TABLE_LAMP_BLOCKS.get(type)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    /** Loads this class, and so registers everything in it. */
    public static void init()
    {}
}
