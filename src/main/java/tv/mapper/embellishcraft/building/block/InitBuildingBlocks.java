package tv.mapper.embellishcraft.building.block;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import org.apache.commons.lang3.tuple.Pair;
import tv.mapper.embellishcraft.core.ECConstants;
import tv.mapper.embellishcraft.core.util.McWoods;
import tv.mapper.mapperbase.api.block.CustomBlock;
import tv.mapper.mapperbase.api.block.CustomDoorBlock;
import tv.mapper.mapperbase.api.block.CustomPressurePlateBlock;
import tv.mapper.mapperbase.api.block.CustomSlabBlock;
import tv.mapper.mapperbase.api.block.CustomStairBlock;
import tv.mapper.mapperbase.api.block.CustomWallBlock;
import tv.mapper.mapperbase.api.block.UpDownBlock;
import tv.mapper.mapperbase.api.block.tools.ToolTypes;
import tv.mapper.mapperbase.api.registry.Registrar;



public class InitBuildingBlocks
{
    public static final Registrar REGISTRAR = new Registrar(ECConstants.MODID);

    // Other bricks
    public static final CustomBlock DARK_BRICKS = REGISTRAR.block("dark_bricks", Block.Properties.of().mapColor(MapColor.NETHER).sound(SoundType.STONE).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock DARK_BRICKS_STAIRS = REGISTRAR.block("dark_bricks_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomStairBlock(DARK_BRICKS.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock DARK_BRICKS_SLAB = REGISTRAR.block("dark_bricks_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock DARK_BRICKS_WALL = REGISTRAR.block("dark_bricks_wall", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock DARK_BRICKS_PRESSURE_PLATE = REGISTRAR.block("dark_bricks_pressure_plate", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).noCollision().strength(1.5F, 6.0F), properties -> new CustomPressurePlateBlock(BlockSetType.STONE, properties, ToolTypes.PICKAXE));

    public static final CustomBlock DARK_LARGE_BRICKS = REGISTRAR.block("dark_large_bricks", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock DARK_LARGE_BRICKS_STAIRS = REGISTRAR.block("dark_large_bricks_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomStairBlock(DARK_LARGE_BRICKS.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock DARK_LARGE_BRICKS_SLAB = REGISTRAR.block("dark_large_bricks_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock DARK_LARGE_BRICKS_WALL = REGISTRAR.block("dark_large_bricks_wall", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock DARK_LARGE_BRICKS_PRESSURE_PLATE = REGISTRAR.block("dark_large_bricks_pressure_plate", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).noCollision().strength(1.5F, 6.0F), properties -> new CustomPressurePlateBlock(BlockSetType.STONE, properties, ToolTypes.PICKAXE));

    public static final CustomBlock OLD_BRICKS = REGISTRAR.block("old_bricks", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock OLD_BRICKS_STAIRS = REGISTRAR.block("old_bricks_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomStairBlock(OLD_BRICKS.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock OLD_BRICKS_SLAB = REGISTRAR.block("old_bricks_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock OLD_BRICKS_WALL = REGISTRAR.block("old_bricks_wall", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock OLD_BRICKS_PRESSURE_PLATE = REGISTRAR.block("old_bricks_pressure_plate", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).noCollision().strength(1.5F, 6.0F), properties -> new CustomPressurePlateBlock(BlockSetType.STONE, properties, ToolTypes.PICKAXE));

    public static final CustomBlock OLD_LARGE_BRICKS = REGISTRAR.block("old_large_bricks", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock OLD_LARGE_BRICKS_STAIRS = REGISTRAR.block("old_large_bricks_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomStairBlock(OLD_LARGE_BRICKS.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock OLD_LARGE_BRICKS_SLAB = REGISTRAR.block("old_large_bricks_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock OLD_LARGE_BRICKS_WALL = REGISTRAR.block("old_large_bricks_wall", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock OLD_LARGE_BRICKS_PRESSURE_PLATE = REGISTRAR.block("old_large_bricks_pressure_plate", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).noCollision().strength(1.5F, 6.0F), properties -> new CustomPressurePlateBlock(BlockSetType.STONE, properties, ToolTypes.PICKAXE));

    public static final CustomBlock WEARED_BRICKS = REGISTRAR.block("weared_bricks", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock WEARED_BRICKS_STAIRS = REGISTRAR.block("weared_bricks_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomStairBlock(WEARED_BRICKS.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock WEARED_BRICKS_SLAB = REGISTRAR.block("weared_bricks_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock WEARED_BRICKS_WALL = REGISTRAR.block("weared_bricks_wall", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock WEARED_BRICKS_PRESSURE_PLATE = REGISTRAR.block("weared_bricks_pressure_plate", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).noCollision().strength(1.5F, 6.0F), properties -> new CustomPressurePlateBlock(BlockSetType.STONE, properties, ToolTypes.PICKAXE));

    public static final CustomBlock WEARED_LARGE_BRICKS = REGISTRAR.block("weared_large_bricks", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock WEARED_LARGE_BRICKS_STAIRS = REGISTRAR.block("weared_large_bricks_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomStairBlock(WEARED_LARGE_BRICKS.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock WEARED_LARGE_BRICKS_SLAB = REGISTRAR.block("weared_large_bricks_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock WEARED_LARGE_BRICKS_WALL = REGISTRAR.block("weared_large_bricks_wall", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).strength(1.5F, 6.0F), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock WEARED_LARGE_BRICKS_PRESSURE_PLATE = REGISTRAR.block("weared_large_bricks_pressure_plate", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.NETHER).noCollision().strength(1.5F, 6.0F), properties -> new CustomPressurePlateBlock(BlockSetType.STONE, properties, ToolTypes.PICKAXE));

    // Pavings
    public static final CustomBlock CONCRETE_PAVING = REGISTRAR.block("concrete_paving", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock CONCRETE_PAVING_STAIRS = REGISTRAR.block("concrete_paving_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomStairBlock(CONCRETE_PAVING.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock CONCRETE_PAVING_SLAB = REGISTRAR.block("concrete_paving_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock CONCRETE_PAVING_WALL = REGISTRAR.block("concrete_paving_wall", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock CONCRETE_PAVING_PRESSURE_PLATE = REGISTRAR.block("concrete_paving_pressure_plate", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).noCollision().strength(1.5F, 6.0F), properties -> new CustomPressurePlateBlock(BlockSetType.STONE, properties, ToolTypes.PICKAXE));

    public static final CustomBlock DAMAGED_PAVING = REGISTRAR.block("damaged_paving", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock DAMAGED_PAVING_STAIRS = REGISTRAR.block("damaged_paving_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomStairBlock(DAMAGED_PAVING.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock DAMAGED_PAVING_SLAB = REGISTRAR.block("damaged_paving_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock DAMAGED_PAVING_WALL = REGISTRAR.block("damaged_paving_wall", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock DAMAGED_PAVING_PRESSURE_PLATE = REGISTRAR.block("damaged_paving_pressure_plate", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).noCollision().strength(1.5F, 6.0F), properties -> new CustomPressurePlateBlock(BlockSetType.STONE, properties, ToolTypes.PICKAXE));

    public static final CustomBlock DARK_CONCRETE_PAVING = REGISTRAR.block("dark_concrete_paving", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.TERRACOTTA_BLACK).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock DARK_CONCRETE_PAVING_STAIRS = REGISTRAR.block("dark_concrete_paving_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.TERRACOTTA_BLACK).strength(1.5F, 6.0F), properties -> new CustomStairBlock(DARK_CONCRETE_PAVING.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock DARK_CONCRETE_PAVING_SLAB = REGISTRAR.block("dark_concrete_paving_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.TERRACOTTA_BLACK).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock DARK_CONCRETE_PAVING_WALL = REGISTRAR.block("dark_concrete_paving_wall", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.TERRACOTTA_BLACK).strength(1.5F, 6.0F), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock DARK_CONCRETE_PAVING_PRESSURE_PLATE = REGISTRAR.block("dark_concrete_paving_pressure_plate", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.TERRACOTTA_BLACK).noCollision().strength(1.5F, 6.0F), properties -> new CustomPressurePlateBlock(BlockSetType.STONE, properties, ToolTypes.PICKAXE));

    public static final CustomBlock MOIST_PAVING = REGISTRAR.block("moist_paving", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock MOIST_PAVING_STAIRS = REGISTRAR.block("moist_paving_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomStairBlock(MOIST_PAVING.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock MOIST_PAVING_SLAB = REGISTRAR.block("moist_paving_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock MOIST_PAVING_WALL = REGISTRAR.block("moist_paving_wall", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock MOIST_PAVING_PRESSURE_PLATE = REGISTRAR.block("moist_paving_pressure_plate", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).noCollision().strength(1.5F, 6.0F), properties -> new CustomPressurePlateBlock(BlockSetType.STONE, properties, ToolTypes.PICKAXE));

    public static final CustomBlock POLISHED_PAVING = REGISTRAR.block("polished_paving", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock POLISHED_PAVING_STAIRS = REGISTRAR.block("polished_paving_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomStairBlock(POLISHED_PAVING.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock POLISHED_PAVING_SLAB = REGISTRAR.block("polished_paving_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock POLISHED_PAVING_WALL = REGISTRAR.block("polished_paving_wall", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock POLISHED_PAVING_PRESSURE_PLATE = REGISTRAR.block("polished_paving_pressure_plate", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).noCollision().strength(1.5F, 6.0F), properties -> new CustomPressurePlateBlock(BlockSetType.STONE, properties, ToolTypes.PICKAXE));

    public static final CustomBlock WHITE_CONCRETE_PAVING = REGISTRAR.block("white_concrete_paving", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.TERRACOTTA_WHITE).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock WHITE_CONCRETE_PAVING_STAIRS = REGISTRAR.block("white_concrete_paving_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.TERRACOTTA_WHITE).strength(1.5F, 6.0F), properties -> new CustomStairBlock(WHITE_CONCRETE_PAVING.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock WHITE_CONCRETE_PAVING_SLAB = REGISTRAR.block("white_concrete_paving_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.TERRACOTTA_WHITE).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock WHITE_CONCRETE_PAVING_WALL = REGISTRAR.block("white_concrete_paving_wall", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.TERRACOTTA_WHITE).strength(1.5F, 6.0F), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock WHITE_CONCRETE_PAVING_PRESSURE_PLATE = REGISTRAR.block("white_concrete_paving_pressure_plate", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.TERRACOTTA_WHITE).noCollision().strength(1.5F, 6.0F), properties -> new CustomPressurePlateBlock(BlockSetType.STONE, properties, ToolTypes.PICKAXE));

    // Tiles
    public static final Map<DyeColor, CustomBlock> TILES_BLOCKS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getName() + "_tiles", Block.Properties.of().sound(SoundType.STONE).mapColor(type.getMapColor()).strength(1.5F, 6.0F).sound(SoundType.STONE).requiresCorrectToolForDrops(), properties -> new CustomBlock(properties, ToolTypes.PICKAXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, CustomStairBlock> TILES_STAIRS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getName() + "_tiles_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.COLOR_BLACK).strength(1.5F, 6.0F).sound(SoundType.STONE).requiresCorrectToolForDrops(), properties -> new CustomStairBlock(TILES_BLOCKS.get(type).defaultBlockState(), properties, ToolTypes.PICKAXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, CustomSlabBlock> TILES_SLABS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getName() + "_tiles_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(type.getMapColor()).strength(1.5F, 6.0F).sound(SoundType.STONE).requiresCorrectToolForDrops(), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, CustomWallBlock> TILES_WALLS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getName() + "_tiles_wall", Block.Properties.of().sound(SoundType.STONE).mapColor(type.getMapColor()).strength(1.5F, 6.0F).sound(SoundType.STONE).requiresCorrectToolForDrops(), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, CustomPressurePlateBlock> TILES_PRESSURE_PLATES = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getName() + "_tiles_pressure_plate", Block.Properties.of().sound(SoundType.STONE).mapColor(type.getMapColor()).strength(1.5F, 6.0F).sound(SoundType.STONE).requiresCorrectToolForDrops(), properties -> new CustomPressurePlateBlock(BlockSetType.STONE, properties, ToolTypes.PICKAXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    public static final CustomBlock CONCRETE_TILES = REGISTRAR.block("concrete_tiles", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock CONCRETE_TILES_STAIRS = REGISTRAR.block("concrete_tiles_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomStairBlock(CONCRETE_TILES.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock CONCRETE_TILES_SLAB = REGISTRAR.block("concrete_tiles_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock CONCRETE_TILES_WALL = REGISTRAR.block("concrete_tiles_wall", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock CONCRETE_TILES_PRESSURE_PLATE = REGISTRAR.block("concrete_tiles_pressure_plate", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).noCollision().strength(1.5F, 6.0F), properties -> new CustomPressurePlateBlock(BlockSetType.STONE, properties, ToolTypes.PICKAXE));

    public static final CustomBlock SKYBLUE_TILES = REGISTRAR.block("skyblue_tiles", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock SKYBLUE_TILES_STAIRS = REGISTRAR.block("skyblue_tiles_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1.5F, 6.0F), properties -> new CustomStairBlock(SKYBLUE_TILES.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock SKYBLUE_TILES_SLAB = REGISTRAR.block("skyblue_tiles_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock SKYBLUE_TILES_WALL = REGISTRAR.block("skyblue_tiles_wall", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1.5F, 6.0F), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock SKYBLUE_TILES_PRESSURE_PLATE = REGISTRAR.block("skyblue_tiles_pressure_plate", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.COLOR_LIGHT_BLUE).noCollision().strength(1.5F, 6.0F), properties -> new CustomPressurePlateBlock(BlockSetType.STONE, properties, ToolTypes.PICKAXE));

    public static final CustomBlock YELLOW_GREY_TILES = REGISTRAR.block("yellow_grey_tiles", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.COLOR_YELLOW).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock YELLOW_GREY_TILES_STAIRS = REGISTRAR.block("yellow_grey_tiles_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.COLOR_YELLOW).strength(1.5F, 6.0F), properties -> new CustomStairBlock(YELLOW_GREY_TILES.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock YELLOW_GREY_TILES_SLAB = REGISTRAR.block("yellow_grey_tiles_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.COLOR_YELLOW).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock YELLOW_GREY_TILES_WALL = REGISTRAR.block("yellow_grey_tiles_wall", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.COLOR_YELLOW).strength(1.5F, 6.0F), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock YELLOW_GREY_TILES_PRESSURE_PLATE = REGISTRAR.block("yellow_grey_tiles_pressure_plate", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.COLOR_YELLOW).noCollision().strength(1.5F, 6.0F), properties -> new CustomPressurePlateBlock(BlockSetType.STONE, properties, ToolTypes.PICKAXE));

    // Wallpapers
    public static final CustomBlock WHITE_BLUE_WALLPAPER = REGISTRAR.block("white_blue_wallpaper", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock WHITE_BLUE_WALLPAPER_STAIRS = REGISTRAR.block("white_blue_wallpaper_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomStairBlock(WHITE_BLUE_WALLPAPER.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock WHITE_BLUE_WALLPAPER_SLAB = REGISTRAR.block("white_blue_wallpaper_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final UpDownBlock WHITE_BLUE_WALLPAPER_PLINTH = REGISTRAR.block("white_blue_wallpaper_plinth", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new UpDownBlock(properties, ToolTypes.PICKAXE));

    public static final CustomBlock BEIGE_FLOWER_WALLPAPER = REGISTRAR.block("beige_flower_wallpaper", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock BEIGE_FLOWER_WALLPAPER_STAIRS = REGISTRAR.block("beige_flower_wallpaper_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomStairBlock(BEIGE_FLOWER_WALLPAPER.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock BEIGE_FLOWER_WALLPAPER_SLAB = REGISTRAR.block("beige_flower_wallpaper_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final UpDownBlock BEIGE_FLOWER_WALLPAPER_PLINTH = REGISTRAR.block("beige_flower_wallpaper_plinth", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new UpDownBlock(properties, ToolTypes.PICKAXE));

    public static final CustomBlock BEIGE_WALLPAPER = REGISTRAR.block("beige_wallpaper", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock BEIGE_WALLPAPER_STAIRS = REGISTRAR.block("beige_wallpaper_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomStairBlock(BEIGE_WALLPAPER.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock BEIGE_WALLPAPER_SLAB = REGISTRAR.block("beige_wallpaper_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final UpDownBlock BEIGE_WALLPAPER_PLINTH = REGISTRAR.block("beige_wallpaper_plinth", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new UpDownBlock(properties, ToolTypes.PICKAXE));

    public static final CustomBlock PINK_WALLPAPER = REGISTRAR.block("pink_wallpaper", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock PINK_WALLPAPER_STAIRS = REGISTRAR.block("pink_wallpaper_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomStairBlock(PINK_WALLPAPER.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock PINK_WALLPAPER_SLAB = REGISTRAR.block("pink_wallpaper_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final UpDownBlock PINK_WALLPAPER_PLINTH = REGISTRAR.block("pink_wallpaper_plinth", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new UpDownBlock(properties, ToolTypes.PICKAXE));

    public static final CustomBlock WHITE_GREEN_WALLPAPER = REGISTRAR.block("white_green_wallpaper", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock WHITE_GREEN_WALLPAPER_STAIRS = REGISTRAR.block("white_green_wallpaper_stairs", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomStairBlock(WHITE_GREEN_WALLPAPER.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock WHITE_GREEN_WALLPAPER_SLAB = REGISTRAR.block("white_green_wallpaper_slab", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final UpDownBlock WHITE_GREEN_WALLPAPER_PLINTH = REGISTRAR.block("white_green_wallpaper_plinth", Block.Properties.of().sound(SoundType.STONE).mapColor(MapColor.STONE).strength(1.5F, 6.0F), properties -> new UpDownBlock(properties, ToolTypes.PICKAXE));

    // Stairs
    public static final Map<McWoods, SuspendedStairBlock> SUSPENDED_STAIRS_BLOCKS = Arrays.stream(McWoods.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getSerializedName() + "_suspended_stairs", Block.Properties.of().sound(SoundType.WOOD).mapColor(MapColor.WOOD).strength(3.0F).noOcclusion(), properties -> new SuspendedStairBlock(properties, ToolTypes.AXE, false)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<McWoods, SuspendedStairBlock> LARGE_SUSPENDED_STAIRS_BLOCKS = Arrays.stream(McWoods.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getSerializedName() + "_large_suspended_stairs", Block.Properties.of().sound(SoundType.WOOD).mapColor(MapColor.WOOD).strength(3.0F).noOcclusion(), properties -> new SuspendedStairBlock(properties, ToolTypes.AXE, true)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    // Doors
    public static final Map<McWoods, CustomDoorBlock> FANCY_DOOR_BLOCKS = Arrays.stream(McWoods.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getSerializedName() + "_fancy_door", Block.Properties.of().sound(SoundType.WOOD).mapColor(MapColor.WOOD).strength(3.0F).noOcclusion(), properties -> new CustomDoorBlock(type.getType(), properties, ToolTypes.AXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<McWoods, CustomDoorBlock> PLAIN_DOOR_BLOCKS = Arrays.stream(McWoods.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getSerializedName() + "_plain_door", Block.Properties.of().sound(SoundType.WOOD).mapColor(MapColor.WOOD).strength(3.0F).noOcclusion(), properties -> new CustomDoorBlock(type.getType(), properties, ToolTypes.AXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    /** Loads this class, and so registers everything in it. */
    public static void init()
    {}
}
