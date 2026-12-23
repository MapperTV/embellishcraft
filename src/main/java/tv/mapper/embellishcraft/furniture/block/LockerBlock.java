package tv.mapper.embellishcraft.furniture.block;

import java.util.Map;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.WorldlyContainerHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import tv.mapper.embellishcraft.furniture.blockentity.LockerBlockEntity;
import tv.mapper.embellishcraft.furniture.blockentity.LockerStorage;
import tv.mapper.embellishcraft.furniture.blockentity.TallLocker;

/** A chest standing upright, two of them make a tall one. Whoever placed it can lock it by sneaking. */
public class LockerBlock extends BaseEntityBlock implements SimpleWaterloggedBlock, WorldlyContainerHolder
{
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    public static final EnumProperty<LockerPart> TYPE = EnumProperty.create("type", LockerPart.class);
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    private static final Map<Direction, VoxelShape> SHAPES = Shapes.rotateHorizontal(Block.box(0.0D, 0.0D, 1.0D, 16.0D, 16.0D, 16.0D));

    public LockerBlock(Properties properties)
    {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(TYPE, LockerPart.SINGLE).setValue(WATERLOGGED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        builder.add(FACING, TYPE, WATERLOGGED);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state)
    {
        return new LockerBlockEntity(pos, state);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return SHAPES.get(state.getValue(FACING));
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context)
    {
        FluidState fluid = context.getLevel().getFluidState(context.getClickedPos());
        BlockState state = this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite()).setValue(WATERLOGGED, fluid.is(Fluids.WATER));
        return state.setValue(TYPE, this.partFor(context, state));
    }

    /** Sneaking, it joins the locker it is placed against; otherwise the one above, or else the one below. */
    private LockerPart partFor(BlockPlaceContext context, BlockState state)
    {
        Player player = context.getPlayer();
        if(player != null && player.isShiftKeyDown())
        {
            Direction face = context.getClickedFace();
            if(face.getAxis().isHorizontal() || !this.canJoin(context, state, face.getOpposite()))
                return LockerPart.SINGLE;
            return face == Direction.UP ? LockerPart.TOP : LockerPart.BOTTOM;
        }
        if(this.canJoin(context, state, Direction.UP))
            return LockerPart.BOTTOM;
        return this.canJoin(context, state, Direction.DOWN) ? LockerPart.TOP : LockerPart.SINGLE;
    }

    private boolean canJoin(BlockPlaceContext context, BlockState state, Direction side)
    {
        BlockPos pos = context.getClickedPos().relative(side);
        BlockState other = context.getLevel().getBlockState(pos);
        return other.is(this) && other.getValue(FACING) == state.getValue(FACING) && other.getValue(TYPE) == LockerPart.SINGLE && context.getPlayer() != null
            && context.getLevel().getBlockEntity(pos) instanceof LockerBlockEntity locker && locker.belongsTo(context.getPlayer());
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction side, BlockPos otherPos, BlockState other, RandomSource random)
    {
        if(state.getValue(WATERLOGGED))
            ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));

        LockerPart part = state.getValue(TYPE);
        if(part == LockerPart.SINGLE && side.getAxis().isVertical() && other.is(this) && other.getValue(FACING) == state.getValue(FACING) && other.getValue(TYPE).isJoined(side.getOpposite()))
        {
            if(!level.isClientSide() && level.getBlockEntity(pos) instanceof LockerBlockEntity here && here.isLocked() && level.getBlockEntity(otherPos) instanceof LockerBlockEntity there)
                there.setLocked(true);
            return state.setValue(TYPE, other.getValue(TYPE).opposite());
        }
        if(part.isJoined(side) && !other.is(this))
            return state.setValue(TYPE, LockerPart.SINGLE);
        return super.updateShape(state, level, ticks, pos, side, otherPos, other, random);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack)
    {
        super.setPlacedBy(level, pos, state, placer, stack);
        if(placer instanceof Player player && level.getBlockEntity(pos) instanceof LockerBlockEntity locker)
            locker.setOwner(player.getUUID());
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit)
    {
        if(level.isClientSide() || !(level.getBlockEntity(pos) instanceof LockerBlockEntity locker))
            return InteractionResult.SUCCESS;

        LockerBlockEntity other = otherHalf(state, level, pos);
        if(player.isShiftKeyDown())
        {
            if(locker.belongsTo(player))
            {
                boolean locked = !locker.isLocked();
                locker.setLocked(locked);
                if(other != null && other.belongsTo(player))
                    other.setLocked(locked);
                tell(player, locked ? "lock" : "unlock");
            }
            else
                tell(player, "wrong");
        }
        else if(locker.isLocked() && !locker.belongsTo(player))
            tell(player, "locked");
        else
            player.openMenu(getMenuProvider(state, level, pos));
        return InteractionResult.SUCCESS;
    }

    private static void tell(Player player, String message)
    {
        player.sendOverlayMessage(Component.translatable("embellishcraft.message.locker." + message));
    }

    @Nullable
    private static LockerBlockEntity otherHalf(BlockState state, LevelAccessor level, BlockPos pos)
    {
        LockerPart part = state.getValue(TYPE);
        if(part == LockerPart.SINGLE)
            return null;

        BlockPos otherPos = part == LockerPart.TOP ? pos.below() : pos.above();
        BlockState other = level.getBlockState(otherPos);
        boolean joined = other.is(state.getBlock()) && other.getValue(TYPE) == part.opposite() && other.getValue(FACING) == state.getValue(FACING);
        return joined && level.getBlockEntity(otherPos) instanceof LockerBlockEntity locker ? locker : null;
    }

    /** Both halves of a tall locker as one, top first. */
    @Nullable
    private static LockerStorage storage(BlockState state, LevelAccessor level, BlockPos pos)
    {
        if(!(level.getBlockEntity(pos) instanceof LockerBlockEntity locker))
            return null;

        LockerBlockEntity other = otherHalf(state, level, pos);
        if(other == null)
            return locker;
        return state.getValue(TYPE) == LockerPart.TOP ? new TallLocker(locker, other) : new TallLocker(other, locker);
    }

    @Override
    @Nullable
    protected MenuProvider getMenuProvider(BlockState state, Level level, BlockPos pos)
    {
        return storage(state, level, pos);
    }

    @Override
    @Nullable
    public WorldlyContainer getContainer(BlockState state, LevelAccessor level, BlockPos pos)
    {
        return storage(state, level, pos);
    }

    @Override
    protected void affectNeighborsAfterRemoval(BlockState state, ServerLevel level, BlockPos pos, boolean movedByPiston)
    {
        Containers.updateNeighboursAfterDestroy(state, level, pos);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random)
    {
        if(level.getBlockEntity(pos) instanceof LockerBlockEntity locker)
            locker.recheckOpen();
    }

    @Override
    protected boolean hasAnalogOutputSignal(BlockState state)
    {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction)
    {
        return AbstractContainerMenu.getRedstoneSignalFromContainer(storage(state, level, pos));
    }

    @Override
    protected FluidState getFluidState(BlockState state)
    {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation)
    {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror)
    {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }
}
