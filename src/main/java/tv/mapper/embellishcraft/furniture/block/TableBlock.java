package tv.mapper.embellishcraft.furniture.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import tv.mapper.mapperbase.api.block.CustomBlock;
import tv.mapper.mapperbase.api.block.tools.ToolTiers;
import tv.mapper.mapperbase.api.block.tools.ToolTypes;

public class TableBlock extends CustomBlock implements SimpleWaterloggedBlock
{
    public static final BooleanProperty TABLE_NORTH = BooleanProperty.create("table_north");
    public static final BooleanProperty TABLE_SOUTH = BooleanProperty.create("table_south");
    public static final BooleanProperty TABLE_EAST = BooleanProperty.create("table_east");
    public static final BooleanProperty TABLE_WEST = BooleanProperty.create("table_west");
    public static final BooleanProperty HAS_FOOT = BooleanProperty.create("has_foot");

    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    protected static final VoxelShape plate = Block.box(0.0D, 14.0D, 0.0D, 16.0D, 16.0D, 16.0D);

    protected static final VoxelShape leg_north = Block.box(1.0D, 0.0D, 1.0D, 3.0D, 14.0D, 3.0D);
    protected static final VoxelShape leg_east = Block.box(13.0D, 0.0D, 1.0D, 15.0D, 14.0D, 3.0D);
    protected static final VoxelShape leg_west = Block.box(1.0D, 0.0D, 13.0D, 3.0D, 14.0D, 15.0D);
    protected static final VoxelShape leg_south = Block.box(13.0D, 0.0D, 13.0D, 15.0D, 14.0D, 15.0D);

    public TableBlock(Properties properties, ToolTypes tool)
    {
        super(properties, tool);
        this.registerDefaultState(this.stateDefinition.any().setValue(TABLE_NORTH, true).setValue(TABLE_SOUTH, true).setValue(TABLE_EAST, true).setValue(TABLE_WEST, true).setValue(HAS_FOOT, true).setValue(WATERLOGGED, Boolean.valueOf(false)));
    }

    public TableBlock(Properties properties, ToolTypes tool, ToolTiers tier)
    {
        super(properties, tool, tier);
        this.registerDefaultState(this.stateDefinition.any().setValue(TABLE_NORTH, true).setValue(TABLE_SOUTH, true).setValue(TABLE_EAST, true).setValue(TABLE_WEST, true).setValue(HAS_FOOT, true).setValue(WATERLOGGED, Boolean.valueOf(false)));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        builder.add(TABLE_NORTH, TABLE_SOUTH, TABLE_EAST, TABLE_WEST, HAS_FOOT, WATERLOGGED);
    }

    protected VoxelShape getShape(BlockState state, BlockGetter worldIn, BlockPos pos, CollisionContext context)
    {
        VoxelShape shape = plate;

        if(state.getValue(TABLE_NORTH))
            shape = Shapes.or(shape, leg_north);

        if(state.getValue(TABLE_SOUTH))
            shape = Shapes.or(shape, leg_south);

        if(state.getValue(TABLE_EAST))
            shape = Shapes.or(shape, leg_east);

        if(state.getValue(TABLE_WEST))
            shape = Shapes.or(shape, leg_west);

        return shape;
    }

    public BlockState getStateForPlacement(BlockPlaceContext context)
    {
        BlockGetter iblockreader = context.getLevel();
        BlockPos blockpos = context.getClickedPos();
        FluidState ifluidstate = context.getLevel().getFluidState(context.getClickedPos());
        BlockPos blockpos1 = blockpos.north();
        BlockPos blockpos2 = blockpos.east();
        BlockPos blockpos3 = blockpos.south();
        BlockPos blockpos4 = blockpos.west();
        BlockState state_north = iblockreader.getBlockState(blockpos1);
        BlockState state_east = iblockreader.getBlockState(blockpos2);
        BlockState state_south = iblockreader.getBlockState(blockpos3);
        BlockState state_west = iblockreader.getBlockState(blockpos4);

        boolean north = false;
        boolean south = false;
        boolean east = false;
        boolean west = false;
        boolean has_foot = false;

        if(isFaceFull(iblockreader.getBlockState(blockpos.below()).getShape(iblockreader, blockpos.below()), Direction.UP))
        {
            if(state_west.getBlock() != this)
            {
                west = true;
                north = true;
            }
            if(state_north.getBlock() != this)
            {
                north = true;
                east = true;
            }
            if(state_east.getBlock() != this)
            {
                east = true;
                south = true;
            }
            if(state_south.getBlock() != this)
            {
                south = true;
                west = true;
            }

            if(north || south || east || west)
                has_foot = true;

        }

        return super.getStateForPlacement(context).setValue(TABLE_NORTH, north).setValue(TABLE_SOUTH, south).setValue(TABLE_EAST, east).setValue(TABLE_WEST, west).setValue(HAS_FOOT, has_foot).setValue(WATERLOGGED, Boolean.valueOf(ifluidstate.getType() == Fluids.WATER));
    }

    protected BlockState updateShape(BlockState stateIn, LevelReader worldIn, ScheduledTickAccess ticks, BlockPos currentPos, Direction facing, BlockPos facingPos, BlockState facingState, RandomSource random)
    {
        if(facing == Direction.DOWN && !this.canSurvive(stateIn, worldIn, currentPos))
            return Blocks.AIR.defaultBlockState();

        BlockGetter iblockreader = worldIn;

        BlockPos blockpos1 = currentPos.north();
        BlockPos blockpos2 = currentPos.east();
        BlockPos blockpos3 = currentPos.south();
        BlockPos blockpos4 = currentPos.west();

        BlockState state_north = iblockreader.getBlockState(blockpos1);
        BlockState state_east = iblockreader.getBlockState(blockpos2);
        BlockState state_south = iblockreader.getBlockState(blockpos3);
        BlockState state_west = iblockreader.getBlockState(blockpos4);
        boolean north = true;
        boolean south = true;
        boolean east = true;
        boolean west = true;
        boolean has_foot = false;

        if(state_west.getBlock() == this)
        {
            west = false;
            north = false;
        }
        if(state_north.getBlock() == this)
        {
            north = false;
            east = false;
        }
        if(state_east.getBlock() == this)
        {
            east = false;
            south = false;
        }
        if(state_south.getBlock() == this)
        {
            south = false;
            west = false;
        }

        if(north || south || east || west)
            has_foot = true;

        if(!isFaceFull(iblockreader.getBlockState(currentPos.below()).getShape(iblockreader, currentPos.below()), Direction.UP))
        {
            north = false;
            south = false;
            east = false;
            west = false;
            has_foot = false;
        }

        if(stateIn.getValue(WATERLOGGED))
        {
            ticks.scheduleTick(currentPos, Fluids.WATER, Fluids.WATER.getTickDelay(worldIn));
        }

        return this.defaultBlockState().setValue(TABLE_NORTH, north).setValue(TABLE_SOUTH, south).setValue(TABLE_EAST, east).setValue(TABLE_WEST, west).setValue(HAS_FOOT, has_foot).setValue(WATERLOGGED, stateIn.getValue(WATERLOGGED));
    }

    public FluidState getFluidState(BlockState state)
    {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    public boolean isPathfindable(BlockState state, PathComputationType pathComputationType)
    {
        return false;
    }
}
