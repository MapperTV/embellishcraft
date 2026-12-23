package tv.mapper.embellishcraft.furniture.blockentity;

import java.util.stream.IntStream;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.CompoundContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;

/** Two lockers on top of each other, opened as one. */
public class TallLocker extends CompoundContainer implements LockerStorage
{
    private final LockerBlockEntity top;
    private final LockerBlockEntity bottom;

    public TallLocker(LockerBlockEntity top, LockerBlockEntity bottom)
    {
        super(top, bottom);
        this.top = top;
        this.bottom = bottom;
    }

    @Override
    @Nullable
    public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player)
    {
        if(!this.top.canOpen(player) || !this.bottom.canOpen(player))
            return null;

        this.top.unpackLootTable(player);
        this.bottom.unpackLootTable(player);
        return ChestMenu.sixRows(id, inventory, this);
    }

    @Override
    public Component getDisplayName()
    {
        if(this.top.hasCustomName())
            return this.top.getDisplayName();
        return this.bottom.hasCustomName() ? this.bottom.getDisplayName() : Component.translatable("embellishcraft.container.locker_tall");
    }

    @Override
    public int[] getSlotsForFace(Direction side)
    {
        return IntStream.range(0, this.getContainerSize()).toArray();
    }

    private LockerBlockEntity half(int slot)
    {
        return slot < this.top.getContainerSize() ? this.top : this.bottom;
    }

    @Override
    public boolean canPlaceItemThroughFace(int slot, ItemStack stack, @Nullable Direction side)
    {
        return !this.half(slot).isLocked();
    }

    @Override
    public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction side)
    {
        return !this.half(slot).isLocked();
    }
}
