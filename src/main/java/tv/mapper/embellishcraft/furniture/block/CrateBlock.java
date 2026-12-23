package tv.mapper.embellishcraft.furniture.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import tv.mapper.embellishcraft.furniture.blockentity.CrateBlockEntity;

/** Holds 16 stacks and keeps them when it is broken. */
public class CrateBlock extends BaseEntityBlock
{
    public CrateBlock(Properties properties)
    {
        super(properties);
    }

    /** Crates and shulker boxes stay out of crates. */
    public static boolean accepts(ItemStack stack)
    {
        return stack.getItem().canFitInsideContainerItems();
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state)
    {
        return new CrateBlockEntity(pos, state);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit)
    {
        if(!level.isClientSide() && level.getBlockEntity(pos) instanceof CrateBlockEntity crate)
        {
            player.openMenu(crate);
            level.playSound(null, pos, SoundEvents.WOODEN_DOOR_OPEN, SoundSource.BLOCKS, 1.0F, 0.75F + level.getRandom().nextFloat() * 0.5F);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player)
    {
        if(level.getBlockEntity(pos) instanceof CrateBlockEntity crate)
        {
            if(!level.isClientSide() && player.preventsBlockDrops() && !crate.isEmpty())
            {
                ItemStack stack = new ItemStack(this);
                stack.applyComponents(crate.collectComponents());
                Block.popResource(level, pos, stack);
            }
            else
                crate.unpackLootTable(player);
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    protected void affectNeighborsAfterRemoval(BlockState state, ServerLevel level, BlockPos pos, boolean movedByPiston)
    {
        Containers.updateNeighboursAfterDestroy(state, level, pos);
    }

    @Override
    protected boolean hasAnalogOutputSignal(BlockState state)
    {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction)
    {
        return AbstractContainerMenu.getRedstoneSignalFromBlockEntity(level.getBlockEntity(pos));
    }

    public static class CrateItem extends BlockItem
    {
        public CrateItem(Block block, Properties properties)
        {
            super(block, properties);
        }

        @Override
        public boolean canFitInsideContainerItems()
        {
            return false;
        }
    }
}
