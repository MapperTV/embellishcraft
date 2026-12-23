package tv.mapper.embellishcraft.furniture.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import tv.mapper.embellishcraft.furniture.block.CrateBlock;
import tv.mapper.embellishcraft.furniture.menu.CrateMenu;

public class CrateBlockEntity extends StorageBlockEntity
{
    public CrateBlockEntity(BlockPos pos, BlockState state)
    {
        super(InitFurnitureBlockEntities.CRATE, pos, state, CrateMenu.SIZE);
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack)
    {
        return CrateBlock.accepts(stack);
    }

    /** A broken crate takes its content along instead of spilling it. */
    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state)
    {}

    @Override
    protected Component getDefaultName()
    {
        return Component.translatable("embellishcraft.container.wooden_crate");
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory inventory)
    {
        return new CrateMenu(id, inventory, this);
    }
}
