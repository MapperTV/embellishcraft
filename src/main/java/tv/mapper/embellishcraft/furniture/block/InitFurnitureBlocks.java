package tv.mapper.embellishcraft.furniture.block;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Function;
import net.minecraft.world.level.material.PushReaction;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import org.apache.commons.lang3.tuple.Pair;
import tv.mapper.embellishcraft.core.ECConstants;
import tv.mapper.embellishcraft.core.util.McWoods;
import tv.mapper.mapperbase.api.block.tools.ToolTypes;
import tv.mapper.mapperbase.api.registry.Registrar;



public class InitFurnitureBlocks
{
    public static final Registrar REGISTRAR = new Registrar(ECConstants.MODID);


    public static final Map<McWoods, ChairBlock> CHAIR_BLOCKS = Arrays.stream(McWoods.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getSerializedName() + "_chair", Block.Properties.of().sound(SoundType.WOOD).mapColor(MapColor.WOOD).strength(0.75F, 0.5F).sound(SoundType.WOOD), properties -> new ChairBlock(properties, ToolTypes.AXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    public static final Map<McWoods, TerraceChairBlock> TERRACE_CHAIR_BLOCKS = Arrays.stream(McWoods.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getSerializedName() + "_terrace_chair", Block.Properties.of().sound(SoundType.WOOD).mapColor(MapColor.WOOD).strength(0.75F, 0.5F).sound(SoundType.WOOD), properties -> new TerraceChairBlock(properties, ToolTypes.AXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    public static final Map<McWoods, TableBlock> TABLE_BLOCKS = Arrays.stream(McWoods.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getSerializedName() + "_table", Block.Properties.of().sound(SoundType.WOOD).mapColor(MapColor.WOOD).strength(0.75F, 0.5F).sound(SoundType.WOOD), properties -> new TableBlock(properties, ToolTypes.AXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    public static final Map<McWoods, SturdyTableBlock> STURDY_TABLE_BLOCKS = Arrays.stream(McWoods.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getSerializedName() + "_sturdy_table", Block.Properties.of().sound(SoundType.WOOD).mapColor(MapColor.WOOD).strength(0.75F, 0.5F).sound(SoundType.WOOD), properties -> new SturdyTableBlock(properties, ToolTypes.AXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    public static final Map<McWoods, TerraceTableBlock> TERRACE_TABLE_BLOCKS = Arrays.stream(McWoods.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getSerializedName() + "_terrace_table", Block.Properties.of().sound(SoundType.WOOD).mapColor(MapColor.WOOD).strength(0.75F, 0.5F).sound(SoundType.WOOD), properties -> new TerraceTableBlock(properties, ToolTypes.AXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    public static final TerraceTableBlock STEEL_TERRACE_TABLE = REGISTRAR.block("steel_terrace_table", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(0.75F, 0.5F).sound(SoundType.LANTERN), properties -> new TerraceTableBlock(properties, ToolTypes.PICKAXE));

    public static final TerraceChairBlock STEEL_TERRACE_CHAIR = REGISTRAR.block("steel_terrace_chair", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(0.75F, 0.5F).sound(SoundType.LANTERN), properties -> new TerraceChairBlock(properties, ToolTypes.PICKAXE));

    public static final Map<DyeColor, CouchBlock> COUCH_BLOCKS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getSerializedName() + "_couch", Block.Properties.of().sound(SoundType.WOOL).mapColor(type.getMapColor()).strength(1.5F, 6.0F).sound(SoundType.WOOL), properties -> new CouchBlock(properties, ToolTypes.AXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    public static final PlateBlock PLATE = REGISTRAR.block("plate", Block.Properties.of().sound(SoundType.GLASS).mapColor(MapColor.QUARTZ).strength(0.25F).sound(SoundType.GLASS), properties -> new PlateBlock(properties, ToolTypes.NONE));

    // Pillows
    public static final Map<DyeColor, PillowBlock> PILLOW_BLOCKS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getSerializedName() + "_pillow", Block.Properties.of().sound(SoundType.WOOL).mapColor(type.getMapColor()).strength(0.25F).sound(SoundType.WOOL), properties -> new PillowBlock(type, properties)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    // Crates
    public static final Map<McWoods, CrateBlock> WOODEN_CRATE_BLOCKS = Arrays.stream(McWoods.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getSerializedName() + "_wooden_crate", Block.Properties.of().sound(SoundType.WOOD).mapColor(MapColor.WOOD).strength(0.5F).sound(SoundType.WOOD), CrateBlock::new))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    // Beds

    public static void postInit()
    {
        // {
        // }


        // {
        // }
    }

    /** The woods whose fancy furniture has textures. */
    public static final List<McWoods> FANCY_WOODS = Arrays.stream(McWoods.values()).filter(wood -> wood != McWoods.CHERRY && wood != McWoods.MANGROVE).toList();

    public static final Map<McWoods, Map<DyeColor, FancyBedBlock>> FANCY_BED_BLOCKS = fancy(wood -> Arrays.stream(DyeColor.values()).collect(Collectors.toMap(color -> color, color -> REGISTRAR.block(color.getSerializedName() + "_" + wood.getSerializedName() + "_fancy_bed", Block.Properties.of().mapColor(color.getMapColor()).sound(SoundType.WOOD).strength(0.2F).noOcclusion().ignitedByLava().pushReaction(PushReaction.POPPED), properties -> new FancyBedBlock(color, properties)))));

    public static final Map<McWoods, FancyChestBlock> FANCY_CHEST_BLOCKS = fancy(wood -> REGISTRAR.block(wood.getSerializedName() + "_fancy_chest", Block.Properties.of().mapColor(MapColor.WOOD).sound(SoundType.WOOD).strength(2.5F).ignitedByLava(), FancyChestBlock::new));

    public static final Map<McWoods, FancyTableBlock> FANCY_TABLE_BLOCKS = fancy(wood -> REGISTRAR.block(wood.getSerializedName() + "_fancy_table", Block.Properties.of().mapColor(MapColor.WOOD).sound(SoundType.WOOD).strength(0.75F, 0.5F), properties -> new FancyTableBlock(properties, ToolTypes.AXE)));

    public static final LockerBlock LOCKER = REGISTRAR.block("locker", Block.Properties.of().mapColor(MapColor.METAL).sound(SoundType.METAL).strength(5.0F, 1200.0F), LockerBlock::new);

    private static <T> Map<McWoods, T> fancy(Function<McWoods, T> maker)
    {
        Map<McWoods, T> made = new EnumMap<>(McWoods.class);
        FANCY_WOODS.forEach(wood -> made.put(wood, maker.apply(wood)));
        return made;
    }

    /** Loads this class, and so registers everything in it. */
    public static void init()
    {}
}
