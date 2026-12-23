package tv.mapper.embellishcraft.furniture.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/** What crates and lockers share: a number of slots that are saved. */
public abstract class StorageBlockEntity extends RandomizableContainerBlockEntity
{
    private final int size;
    private NonNullList<ItemStack> items;

    protected StorageBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, int size)
    {
        super(type, pos, state);
        this.size = size;
        this.items = NonNullList.withSize(size, ItemStack.EMPTY);
    }

    @Override
    protected void saveAdditional(ValueOutput output)
    {
        super.saveAdditional(output);
        if(!this.trySaveLootTable(output))
            ContainerHelper.saveAllItems(output, this.items);
    }

    @Override
    protected void loadAdditional(ValueInput input)
    {
        super.loadAdditional(input);
        this.items = NonNullList.withSize(this.size, ItemStack.EMPTY);
        if(!this.tryLoadLootTable(input))
            ContainerHelper.loadAllItems(input, this.items);
    }

    @Override
    public int getContainerSize()
    {
        return this.size;
    }

    @Override
    protected NonNullList<ItemStack> getItems()
    {
        return this.items;
    }

    @Override
    protected void setItems(NonNullList<ItemStack> items)
    {
        this.items = items;
    }
}
