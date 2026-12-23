package tv.mapper.embellishcraft.industrial.block;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import org.apache.commons.lang3.tuple.Pair;
import tv.mapper.embellishcraft.building.block.SuspendedStairBlock;
import tv.mapper.embellishcraft.core.ECConstants;
import tv.mapper.mapperbase.api.block.AllRotationBlock;
import tv.mapper.mapperbase.api.block.CustomBlock;
import tv.mapper.mapperbase.api.block.CustomDoorBlock;
import tv.mapper.mapperbase.api.block.CustomFenceBlock;
import tv.mapper.mapperbase.api.block.CustomFenceGateBlock;
import tv.mapper.mapperbase.api.block.CustomLadderBlock;
import tv.mapper.mapperbase.api.block.CustomPressurePlateBlock;
import tv.mapper.mapperbase.api.block.CustomRotatedPillarBlock;
import tv.mapper.mapperbase.api.block.CustomSlabBlock;
import tv.mapper.mapperbase.api.block.CustomStairBlock;
import tv.mapper.mapperbase.api.block.CustomWallBlock;
import tv.mapper.mapperbase.api.block.tools.ToolTypes;
import tv.mapper.mapperbase.api.registry.Registrar;



public class InitIndustrialBlocks
{
    public static final Registrar REGISTRAR = new Registrar(ECConstants.MODID);

    public static final Map<DyeColor, CustomBlock> CORRUGATED_METAL_PLATE_BLOCKS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getName() + "_corrugated_metal_plate", Block.Properties.of().sound(SoundType.METAL).mapColor(type.getMapColor()).strength(1.5F, 6.0F).sound(SoundType.METAL).requiresCorrectToolForDrops(), properties -> new CustomBlock(properties, ToolTypes.PICKAXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, CustomStairBlock> CORRUGATED_METAL_PLATE_STAIRS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getName() + "_corrugated_metal_plate_stairs", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.COLOR_BLACK).strength(1.5F, 6.0F).sound(SoundType.METAL).requiresCorrectToolForDrops(), properties -> new CustomStairBlock(CORRUGATED_METAL_PLATE_BLOCKS.get(type).defaultBlockState(), properties, ToolTypes.PICKAXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, CustomSlabBlock> CORRUGATED_METAL_PLATE_SLABS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getName() + "_corrugated_metal_plate_slab", Block.Properties.of().sound(SoundType.METAL).mapColor(type.getMapColor()).strength(1.5F, 6.0F).sound(SoundType.METAL).requiresCorrectToolForDrops(), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, CustomWallBlock> CORRUGATED_METAL_PLATE_WALLS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getName() + "_corrugated_metal_plate_wall", Block.Properties.of().sound(SoundType.METAL).mapColor(type.getMapColor()).strength(1.5F, 6.0F).sound(SoundType.METAL).requiresCorrectToolForDrops(), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, CustomPressurePlateBlock> CORRUGATED_METAL_PLATE_PRESSURE_PLATES = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getName() + "_corrugated_metal_plate_pressure_plate", Block.Properties.of().sound(SoundType.METAL).mapColor(type.getMapColor()).strength(1.5F, 6.0F).sound(SoundType.METAL).requiresCorrectToolForDrops(), properties -> new CustomPressurePlateBlock(BlockSetType.IRON, properties, ToolTypes.PICKAXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, CustomFenceBlock> CORRUGATED_METAL_PLATE_FENCES = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getName() + "_corrugated_metal_plate_fence", Block.Properties.of().sound(SoundType.METAL).mapColor(type.getMapColor()).strength(1.5F, 6.0F).sound(SoundType.METAL).requiresCorrectToolForDrops(), properties -> new CustomFenceBlock(properties, ToolTypes.PICKAXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, CustomFenceGateBlock> CORRUGATED_METAL_PLATE_FENCE_GATES = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getName() + "_corrugated_metal_plate_fence_gate", Block.Properties.of().sound(SoundType.METAL).mapColor(type.getMapColor()).strength(1.5F, 6.0F).sound(SoundType.METAL).requiresCorrectToolForDrops(), properties -> new CustomFenceGateBlock(properties, SoundType.METAL, SoundEvents.IRON_TRAPDOOR_OPEN, SoundEvents.IRON_TRAPDOOR_CLOSE, ToolTypes.PICKAXE)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    public static final CustomBlock DARK_METAL_FLOOR = REGISTRAR.block("dark_metal_floor", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.PODZOL).strength(1.5F, 6.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock DARK_METAL_FLOOR_STAIRS = REGISTRAR.block("dark_metal_floor_stairs", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.PODZOL).strength(1.5F, 6.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomStairBlock(DARK_METAL_FLOOR.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock DARK_METAL_FLOOR_SLAB = REGISTRAR.block("dark_metal_floor_slab", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.PODZOL).strength(1.5F, 6.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock DARK_METAL_FLOOR_WALL = REGISTRAR.block("dark_metal_floor_wall", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.PODZOL).strength(1.5F, 6.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock DARK_METAL_FLOOR_PRESSURE_PLATE = REGISTRAR.block("dark_metal_floor_pressure_plate", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.PODZOL).noCollision().strength(1.5F, 6.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomPressurePlateBlock(BlockSetType.IRON, properties, ToolTypes.PICKAXE));

    public static final CustomBlock LIGHT_METAL_FLOOR = REGISTRAR.block("light_metal_floor", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.CLAY).strength(1.5F, 6.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock LIGHT_METAL_FLOOR_STAIRS = REGISTRAR.block("light_metal_floor_stairs", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.CLAY).strength(1.5F, 6.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomStairBlock(LIGHT_METAL_FLOOR.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock LIGHT_METAL_FLOOR_SLAB = REGISTRAR.block("light_metal_floor_slab", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.CLAY).strength(1.5F, 6.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock LIGHT_METAL_FLOOR_WALL = REGISTRAR.block("light_metal_floor_wall", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.CLAY).strength(1.5F, 6.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock LIGHT_METAL_FLOOR_PRESSURE_PLATE = REGISTRAR.block("light_metal_floor_pressure_plate", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.CLAY).noCollision().strength(1.5F, 6.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomPressurePlateBlock(BlockSetType.IRON, properties, ToolTypes.PICKAXE));

    public static final CustomBlock RUSTY_PLATE = REGISTRAR.block("rusty_plate", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.TERRACOTTA_ORANGE).strength(1.5F, 6.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomStairBlock RUSTY_PLATE_STAIRS = REGISTRAR.block("rusty_plate_stairs", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.TERRACOTTA_ORANGE).strength(1.5F, 6.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomStairBlock(RUSTY_PLATE.defaultBlockState(), properties, ToolTypes.PICKAXE));
    public static final CustomSlabBlock RUSTY_PLATE_SLAB = REGISTRAR.block("rusty_plate_slab", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.TERRACOTTA_ORANGE).strength(1.5F, 6.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE));
    public static final CustomWallBlock RUSTY_PLATE_WALL = REGISTRAR.block("rusty_plate_wall", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.TERRACOTTA_ORANGE).strength(1.5F, 6.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE));
    public static final CustomPressurePlateBlock RUSTY_PLATE_PRESSURE_PLATE = REGISTRAR.block("rusty_plate_pressure_plate", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.TERRACOTTA_ORANGE).noCollision().strength(1.5F, 6.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomPressurePlateBlock(BlockSetType.IRON, properties, ToolTypes.PICKAXE));

    public static final CustomRotatedPillarBlock IRON_BEAM = REGISTRAR.block("iron_beam", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(0.8F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomRotatedPillarBlock(properties, ToolTypes.PICKAXE));
    public static final CustomRotatedPillarBlock BOLTED_IRON_BEAM = REGISTRAR.block("bolted_iron_beam", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(0.8F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomRotatedPillarBlock(properties, ToolTypes.PICKAXE));
    public static final CustomBlock IRON_BEAM_JUNCTION = REGISTRAR.block("iron_beam_junction", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(0.8F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));

    public static final CustomRotatedPillarBlock STEEL_BEAM = REGISTRAR.block("steel_beam", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(0.8F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomRotatedPillarBlock(properties, ToolTypes.PICKAXE));
    public static final CustomRotatedPillarBlock BOLTED_STEEL_BEAM = REGISTRAR.block("bolted_steel_beam", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(0.8F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomRotatedPillarBlock(properties, ToolTypes.PICKAXE));
    public static final CustomBlock STEEL_BEAM_JUNCTION = REGISTRAR.block("steel_beam_junction", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(0.8F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));

    public static final CustomBlock AIR_DUCT = REGISTRAR.block("air_duct", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(0.8F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final AllRotationBlock VENT_AIR_DUCT = REGISTRAR.block("vent_air_duct", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(0.8F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new AllRotationBlock(properties, ToolTypes.PICKAXE));
    public static final AllRotationBlock GRID_AIR_DUCT = REGISTRAR.block("grid_air_duct", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(0.8F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new AllRotationBlock(properties, ToolTypes.PICKAXE));

    public static final CustomBlock BULKHEAD = REGISTRAR.block("bulkhead", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.STONE).strength(0.8F).sound(SoundType.METAL).requiresCorrectToolForDrops(), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));
    public static final CustomBlock BULKHEAD_TOP = REGISTRAR.block("bulkhead_top", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.STONE).strength(0.8F).sound(SoundType.METAL).requiresCorrectToolForDrops(), properties -> new CustomBlock(properties, ToolTypes.PICKAXE));

    public static final CustomLadderBlock STEEL_WALL_LADDER = REGISTRAR.block("steel_wall_ladder", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(0.8F).sound(SoundType.LANTERN).noOcclusion(), properties -> new CustomLadderBlock(properties, ToolTypes.PICKAXE));
    public static final CustomLadderBlock RUSTY_WALL_LADDER = REGISTRAR.block("rusty_wall_ladder", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(0.8F).sound(SoundType.LANTERN).noOcclusion(), properties -> new CustomLadderBlock(properties, ToolTypes.PICKAXE));
    public static final CustomLadderBlock STEEL_RUNGS = REGISTRAR.block("steel_rungs", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(0.8F).sound(SoundType.LANTERN).noOcclusion(), properties -> new CustomLadderBlock(properties, ToolTypes.PICKAXE));
    public static final CustomLadderBlock RUSTY_RUNGS = REGISTRAR.block("rusty_rungs", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(0.8F).sound(SoundType.LANTERN).noOcclusion(), properties -> new CustomLadderBlock(properties, ToolTypes.PICKAXE));

    public static final SuspendedStairBlock STEEL_SUSPENDED_STAIRS = REGISTRAR.block("steel_suspended_stairs", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(3.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new SuspendedStairBlock(properties, ToolTypes.PICKAXE, false));
    public static final SuspendedStairBlock RUSTY_SUSPENDED_STAIRS = REGISTRAR.block("rusty_suspended_stairs", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(3.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new SuspendedStairBlock(properties, ToolTypes.PICKAXE, false));
    public static final SuspendedStairBlock STEEL_LARGE_SUSPENDED_STAIRS = REGISTRAR.block("steel_large_suspended_stairs", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(3.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new SuspendedStairBlock(properties, ToolTypes.PICKAXE, true));
    public static final SuspendedStairBlock RUSTY_LARGE_SUSPENDED_STAIRS = REGISTRAR.block("rusty_large_suspended_stairs", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(3.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new SuspendedStairBlock(properties, ToolTypes.PICKAXE, true));

    public static final CustomDoorBlock STEEL_DOOR = REGISTRAR.block("steel_door", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(3.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomDoorBlock(BlockSetType.IRON, properties, ToolTypes.PICKAXE));
    public static final CustomDoorBlock STURDY_STEEL_DOOR = REGISTRAR.block("sturdy_steel_door", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(5.0F, 1200.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomDoorBlock(BlockSetType.IRON, properties, ToolTypes.PICKAXE));
    public static final CustomDoorBlock WARNING_STEEL_DOOR = REGISTRAR.block("warning_steel_door", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(3.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomDoorBlock(BlockSetType.IRON, properties, ToolTypes.PICKAXE));
    public static final CustomDoorBlock WHITE_STEEL_DOOR = REGISTRAR.block("white_steel_door", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(3.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomDoorBlock(BlockSetType.IRON, properties, ToolTypes.PICKAXE));
    public static final CustomDoorBlock STURDY_WHITE_STEEL_DOOR = REGISTRAR.block("sturdy_white_steel_door", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(5.0F, 1200.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomDoorBlock(BlockSetType.IRON, properties, ToolTypes.PICKAXE));
    public static final CustomDoorBlock WARNING_WHITE_STEEL_DOOR = REGISTRAR.block("warning_white_steel_door", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(3.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomDoorBlock(BlockSetType.IRON, properties, ToolTypes.PICKAXE));
    public static final CustomDoorBlock RUSTY_DOOR = REGISTRAR.block("rusty_door", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(3.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomDoorBlock(BlockSetType.IRON, properties, ToolTypes.PICKAXE));
    public static final CustomDoorBlock STURDY_RUSTY_DOOR = REGISTRAR.block("sturdy_rusty_door", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(5.0F, 1200.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomDoorBlock(BlockSetType.IRON, properties, ToolTypes.PICKAXE));
    public static final CustomDoorBlock WARNING_RUSTY_DOOR = REGISTRAR.block("warning_rusty_door", Block.Properties.of().sound(SoundType.METAL).mapColor(MapColor.METAL).strength(3.0F).sound(SoundType.LANTERN).requiresCorrectToolForDrops(), properties -> new CustomDoorBlock(BlockSetType.IRON, properties, ToolTypes.PICKAXE));

    /** Loads this class, and so registers everything in it. */
    public static void init()
    {}
}
