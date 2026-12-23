package tv.mapper.embellishcraft.furniture.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.ItemContainerContents;
import tv.mapper.embellishcraft.furniture.block.CrateBlock;
import tv.mapper.embellishcraft.core.ECConstants;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import org.apache.commons.lang3.tuple.Pair;
import tv.mapper.embellishcraft.core.util.McWoods;
import tv.mapper.embellishcraft.furniture.block.InitFurnitureBlocks;



public class InitFurnitureItems
{

    public static final Map<McWoods, BlockItem> CHAIRS_ITEMS = Arrays.stream(McWoods.values()).map(type -> Pair.of(type, InitFurnitureBlocks.REGISTRAR.blockItem(type.getSerializedName() + "_chair", InitFurnitureBlocks.CHAIR_BLOCKS.get(type), ECConstants.burnsFor(ECConstants.CHAIR_BURN_TIME)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    public static final Map<McWoods, BlockItem> TERRACE_CHAIRS_ITEMS = Arrays.stream(McWoods.values()).map(type -> Pair.of(type, InitFurnitureBlocks.REGISTRAR.blockItem(type.getSerializedName() + "_terrace_chair", InitFurnitureBlocks.TERRACE_CHAIR_BLOCKS.get(type), ECConstants.burnsFor(ECConstants.CHAIR_BURN_TIME)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    public static final Map<McWoods, BlockItem> TABLE_ITEMS = Arrays.stream(McWoods.values()).map(type -> Pair.of(type, InitFurnitureBlocks.REGISTRAR.blockItem(type.getSerializedName() + "_table", InitFurnitureBlocks.TABLE_BLOCKS.get(type), ECConstants.burnsFor(ECConstants.CHAIR_BURN_TIME)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    public static final Map<McWoods, BlockItem> STURDY_TABLE_ITEMS = Arrays.stream(McWoods.values()).map(type -> Pair.of(type, InitFurnitureBlocks.REGISTRAR.blockItem(type.getSerializedName() + "_sturdy_table", InitFurnitureBlocks.STURDY_TABLE_BLOCKS.get(type), ECConstants.burnsFor(ECConstants.COUCH_BURN_TIME)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    public static final Map<McWoods, BlockItem> TERRACE_TABLE_ITEMS = Arrays.stream(McWoods.values()).map(type -> Pair.of(type, InitFurnitureBlocks.REGISTRAR.blockItem(type.getSerializedName() + "_terrace_table", InitFurnitureBlocks.TERRACE_TABLE_BLOCKS.get(type), ECConstants.burnsFor(ECConstants.CHAIR_BURN_TIME)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    public static final Item STEEL_TERRACE_TABLE_ITEM = InitFurnitureBlocks.REGISTRAR.blockItem("steel_terrace_table", InitFurnitureBlocks.STEEL_TERRACE_TABLE);

    public static final Item STEEL_TERRACE_CHAIR_ITEM = InitFurnitureBlocks.REGISTRAR.blockItem("steel_terrace_chair", InitFurnitureBlocks.STEEL_TERRACE_CHAIR);

    public static final Map<DyeColor, BlockItem> COUCH_ITEMS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, InitFurnitureBlocks.REGISTRAR.blockItem(type.getSerializedName() + "_couch", InitFurnitureBlocks.COUCH_BLOCKS.get(type), ECConstants.burnsFor(ECConstants.COUCH_BURN_TIME)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    public static final Item PLATE_ITEM = InitFurnitureBlocks.REGISTRAR.blockItem("plate", InitFurnitureBlocks.PLATE);

    // Pillows
    public static final Map<DyeColor, BlockItem> PILLOW_ITEMS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, InitFurnitureBlocks.REGISTRAR.blockItem(type.getSerializedName() + "_pillow", InitFurnitureBlocks.PILLOW_BLOCKS.get(type), ECConstants.burnsFor(ECConstants.DOOR_BURN_TIME)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    // Crates
    public static final Map<McWoods, BlockItem> WOODEN_CRATE_ITEMS = Arrays.stream(McWoods.values()).map(type -> Pair.of(type, InitFurnitureBlocks.REGISTRAR.item(type.getSerializedName() + "_wooden_crate", new Item.Properties().stacksTo(1).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY).useBlockDescriptionPrefix(), properties -> new CrateBlock.CrateItem(InitFurnitureBlocks.WOODEN_CRATE_BLOCKS.get(type), properties)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    // Chests


    // Beds

    public static final BlockItem LOCKER_ITEM = InitFurnitureBlocks.REGISTRAR.blockItem("locker", InitFurnitureBlocks.LOCKER);

    static
    {
        for(McWoods wood : InitFurnitureBlocks.FANCY_WOODS)
        {
            String name = wood.getSerializedName();
            for(DyeColor color : DyeColor.values())
                InitFurnitureBlocks.REGISTRAR.blockItem(color.getSerializedName() + "_" + name + "_fancy_bed", InitFurnitureBlocks.FANCY_BED_BLOCKS.get(wood).get(color), ECConstants.burnsFor(ECConstants.BED_BURN_TIME).stacksTo(1));
            InitFurnitureBlocks.REGISTRAR.blockItem(name + "_fancy_chest", InitFurnitureBlocks.FANCY_CHEST_BLOCKS.get(wood), ECConstants.burnsFor(ECConstants.CHEST_BURN_TIME));
            InitFurnitureBlocks.REGISTRAR.blockItem(name + "_fancy_table", InitFurnitureBlocks.FANCY_TABLE_BLOCKS.get(wood), ECConstants.burnsFor(ECConstants.COUCH_BURN_TIME));
        }
    }

    /** Loads this class, and so registers everything in it. */
    public static void init()
    {}
}
