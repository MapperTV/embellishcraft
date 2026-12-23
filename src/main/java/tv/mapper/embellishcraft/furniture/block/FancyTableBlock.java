package tv.mapper.embellishcraft.furniture.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import tv.mapper.mapperbase.api.block.tools.ToolTypes;

public class FancyTableBlock extends TableBlock
{
    private static final VoxelShape PLATE = Block.box(0.0D, 12.0D, 0.0D, 16.0D, 16.0D, 16.0D);
    private static final VoxelShape LEG_NORTH = Block.box(1.0D, 0.0D, 1.0D, 4.0D, 14.0D, 4.0D);
    private static final VoxelShape LEG_EAST = Block.box(12.0D, 0.0D, 1.0D, 15.0D, 14.0D, 4.0D);
    private static final VoxelShape LEG_WEST = Block.box(1.0D, 0.0D, 12.0D, 4.0D, 14.0D, 15.0D);
    private static final VoxelShape LEG_SOUTH = Block.box(12.0D, 0.0D, 12.0D, 15.0D, 14.0D, 15.0D);

    public FancyTableBlock(Properties properties, ToolTypes tool)
    {
        super(properties, tool);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        VoxelShape shape = PLATE;

        if(state.getValue(TABLE_NORTH))
            shape = Shapes.or(shape, LEG_NORTH);
        if(state.getValue(TABLE_SOUTH))
            shape = Shapes.or(shape, LEG_SOUTH);
        if(state.getValue(TABLE_EAST))
            shape = Shapes.or(shape, LEG_EAST);
        if(state.getValue(TABLE_WEST))
            shape = Shapes.or(shape, LEG_WEST);

        return shape;
    }
}
