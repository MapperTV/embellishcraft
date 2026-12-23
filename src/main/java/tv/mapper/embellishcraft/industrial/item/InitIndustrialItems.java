package tv.mapper.embellishcraft.industrial.item;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import org.apache.commons.lang3.tuple.Pair;
import tv.mapper.embellishcraft.industrial.block.InitIndustrialBlocks;



public class InitIndustrialItems
{

    public static final Map<DyeColor, BlockItem> CORRUGATED_METAL_PLATE_ITEMS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, InitIndustrialBlocks.REGISTRAR.blockItem(type.getName() + "_corrugated_metal_plate", InitIndustrialBlocks.CORRUGATED_METAL_PLATE_BLOCKS.get(type)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, BlockItem> CORRUGATED_METAL_PLATE_STAIRS_ITEMS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, InitIndustrialBlocks.REGISTRAR.blockItem(type.getName() + "_corrugated_metal_plate_stairs", InitIndustrialBlocks.CORRUGATED_METAL_PLATE_STAIRS.get(type)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, BlockItem> CORRUGATED_METAL_PLATE_SLABS_ITEMS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, InitIndustrialBlocks.REGISTRAR.blockItem(type.getName() + "_corrugated_metal_plate_slab", InitIndustrialBlocks.CORRUGATED_METAL_PLATE_SLABS.get(type)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, BlockItem> CORRUGATED_METAL_PLATE_WALLS_ITEMS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, InitIndustrialBlocks.REGISTRAR.blockItem(type.getName() + "_corrugated_metal_plate_wall", InitIndustrialBlocks.CORRUGATED_METAL_PLATE_WALLS.get(type)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, BlockItem> CORRUGATED_METAL_PLATE_PRESSURE_PLATES_ITEMS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, InitIndustrialBlocks.REGISTRAR.blockItem(type.getName() + "_corrugated_metal_plate_pressure_plate", InitIndustrialBlocks.CORRUGATED_METAL_PLATE_PRESSURE_PLATES.get(type)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, BlockItem> CORRUGATED_METAL_PLATE_FENCE_ITEMS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, InitIndustrialBlocks.REGISTRAR.blockItem(type.getName() + "_corrugated_metal_plate_fence", InitIndustrialBlocks.CORRUGATED_METAL_PLATE_FENCES.get(type)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, BlockItem> CORRUGATED_METAL_PLATE_FENCE_GATE_ITEMS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, InitIndustrialBlocks.REGISTRAR.blockItem(type.getName() + "_corrugated_metal_plate_fence_gate", InitIndustrialBlocks.CORRUGATED_METAL_PLATE_FENCE_GATES.get(type)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    public static final BlockItem DARK_METAL_FLOOR_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("dark_metal_floor", InitIndustrialBlocks.DARK_METAL_FLOOR);
    public static final BlockItem DARK_METAL_FLOOR_STAIRS_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("dark_metal_floor_stairs", InitIndustrialBlocks.DARK_METAL_FLOOR_STAIRS);
    public static final BlockItem DARK_METAL_FLOOR_SLAB_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("dark_metal_floor_slab", InitIndustrialBlocks.DARK_METAL_FLOOR_SLAB);
    public static final BlockItem DARK_METAL_FLOOR_WALL_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("dark_metal_floor_wall", InitIndustrialBlocks.DARK_METAL_FLOOR_WALL);
    public static final BlockItem DARK_METAL_FLOOR_PRESSURE_PLATE_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("dark_metal_floor_pressure_plate", InitIndustrialBlocks.DARK_METAL_FLOOR_PRESSURE_PLATE);

    public static final BlockItem LIGHT_METAL_FLOOR_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("light_metal_floor", InitIndustrialBlocks.LIGHT_METAL_FLOOR);
    public static final BlockItem LIGHT_METAL_FLOOR_STAIRS_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("light_metal_floor_stairs", InitIndustrialBlocks.LIGHT_METAL_FLOOR_STAIRS);
    public static final BlockItem LIGHT_METAL_FLOOR_SLAB_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("light_metal_floor_slab", InitIndustrialBlocks.LIGHT_METAL_FLOOR_SLAB);
    public static final BlockItem LIGHT_METAL_FLOOR_WALL_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("light_metal_floor_wall", InitIndustrialBlocks.LIGHT_METAL_FLOOR_WALL);
    public static final BlockItem LIGHT_METAL_FLOOR_PRESSURE_PLATE_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("light_metal_floor_pressure_plate", InitIndustrialBlocks.LIGHT_METAL_FLOOR_PRESSURE_PLATE);

    public static final BlockItem RUSTY_PLATE_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("rusty_plate", InitIndustrialBlocks.RUSTY_PLATE);
    public static final BlockItem RUSTY_PLATE_STAIRS_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("rusty_plate_stairs", InitIndustrialBlocks.RUSTY_PLATE_STAIRS);
    public static final BlockItem RUSTY_PLATE_SLAB_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("rusty_plate_slab", InitIndustrialBlocks.RUSTY_PLATE_SLAB);
    public static final BlockItem RUSTY_PLATE_WALL_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("rusty_plate_wall", InitIndustrialBlocks.RUSTY_PLATE_WALL);
    public static final BlockItem RUSTY_PLATE_PRESSURE_PLATE_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("rusty_plate_pressure_plate", InitIndustrialBlocks.RUSTY_PLATE_PRESSURE_PLATE);

    public static final BlockItem IRON_BEAM_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("iron_beam", InitIndustrialBlocks.IRON_BEAM);
    public static final BlockItem BOLTED_IRON_BEAM_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("bolted_iron_beam", InitIndustrialBlocks.BOLTED_IRON_BEAM);
    public static final BlockItem IRON_BEAM_JUNCTION_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("iron_beam_junction", InitIndustrialBlocks.IRON_BEAM_JUNCTION);
    public static final BlockItem STEEL_BEAM_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("steel_beam", InitIndustrialBlocks.STEEL_BEAM);
    public static final BlockItem BOLTED_STEEL_BEAM_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("bolted_steel_beam", InitIndustrialBlocks.BOLTED_STEEL_BEAM);
    public static final BlockItem STEEL_BEAM_JUNCTION_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("steel_beam_junction", InitIndustrialBlocks.STEEL_BEAM_JUNCTION);

    public static final BlockItem AIR_DUCT_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("air_duct", InitIndustrialBlocks.AIR_DUCT);
    public static final BlockItem VENT_AIR_DUCT_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("vent_air_duct", InitIndustrialBlocks.VENT_AIR_DUCT);
    public static final BlockItem GRID_AIR_DUCT_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("grid_air_duct", InitIndustrialBlocks.GRID_AIR_DUCT);

    public static final BlockItem BULKHEAD_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("bulkhead", InitIndustrialBlocks.BULKHEAD);
    public static final BlockItem BULKHEAD_TOP_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("bulkhead_top", InitIndustrialBlocks.BULKHEAD_TOP);

    public static final BlockItem STEEL_WALL_LADDER_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("steel_wall_ladder", InitIndustrialBlocks.STEEL_WALL_LADDER);
    public static final BlockItem RUSTY_WALL_LADDER_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("rusty_wall_ladder", InitIndustrialBlocks.RUSTY_WALL_LADDER);
    public static final BlockItem STEEL_RUNGS_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("steel_rungs", InitIndustrialBlocks.STEEL_RUNGS);
    public static final BlockItem RUSTY_RUNGS_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("rusty_rungs", InitIndustrialBlocks.RUSTY_RUNGS);

    public static final BlockItem STEEL_SUSPENDED_STAIRS_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("steel_suspended_stairs", InitIndustrialBlocks.STEEL_SUSPENDED_STAIRS);
    public static final BlockItem RUSTY_SUSPENDED_STAIRS_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("rusty_suspended_stairs", InitIndustrialBlocks.RUSTY_SUSPENDED_STAIRS);
    public static final BlockItem STEEL_LARGE_SUSPENDED_STAIRS_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("steel_large_suspended_stairs", InitIndustrialBlocks.STEEL_LARGE_SUSPENDED_STAIRS);
    public static final BlockItem RUSTY_LARGE_SUSPENDED_STAIRS_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("rusty_large_suspended_stairs", InitIndustrialBlocks.RUSTY_LARGE_SUSPENDED_STAIRS);

    public static final BlockItem STEEL_DOOR_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("steel_door", InitIndustrialBlocks.STEEL_DOOR);
    public static final BlockItem STURDY_STEEL_DOOR_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("sturdy_steel_door", InitIndustrialBlocks.STURDY_STEEL_DOOR);
    public static final BlockItem WARNING_STEEL_DOOR_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("warning_steel_door", InitIndustrialBlocks.WARNING_STEEL_DOOR);
    public static final BlockItem WHITE_STEEL_DOOR_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("white_steel_door", InitIndustrialBlocks.WHITE_STEEL_DOOR);
    public static final BlockItem STURDY_WHITE_STEEL_DOOR_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("sturdy_white_steel_door", InitIndustrialBlocks.STURDY_WHITE_STEEL_DOOR);
    public static final BlockItem WARNING_WHITE_STEEL_DOOR_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("warning_white_steel_door", InitIndustrialBlocks.WARNING_WHITE_STEEL_DOOR);
    public static final BlockItem RUSTY_DOOR_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("rusty_door", InitIndustrialBlocks.RUSTY_DOOR);
    public static final BlockItem STURDY_RUSTY_DOOR_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("sturdy_rusty_door", InitIndustrialBlocks.STURDY_RUSTY_DOOR);
    public static final BlockItem WARNING_RUSTY_DOOR_ITEM = InitIndustrialBlocks.REGISTRAR.blockItem("warning_rusty_door", InitIndustrialBlocks.WARNING_RUSTY_DOOR);

    /** Loads this class, and so registers everything in it. */
    public static void init()
    {}
}
