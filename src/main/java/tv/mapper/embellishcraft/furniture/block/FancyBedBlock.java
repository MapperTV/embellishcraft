package tv.mapper.embellishcraft.furniture.block;

import java.util.Map;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A bed with a high head end and a lower foot end. */
public class FancyBedBlock extends BedBlock
{
    private static final Map<Direction, VoxelShape> HEAD_ENDS = Shapes.rotateHorizontal(Block.box(0.0D, 9.0D, 0.0D, 16.0D, 16.0D, 2.0D));
    private static final Map<Direction, VoxelShape> FOOT_ENDS = Shapes.rotateHorizontal(Block.box(0.0D, 9.0D, 0.0D, 16.0D, 13.0D, 2.0D));

    public FancyBedBlock(DyeColor color, Properties properties)
    {
        super(color, properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        Direction end = getConnectedDirection(state).getOpposite();
        return Shapes.or((state.getValue(PART) == BedPart.HEAD ? HEAD_ENDS : FOOT_ENDS).get(end), super.getShape(state, level, pos, context));
    }
}
