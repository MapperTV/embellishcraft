package tv.mapper.embellishcraft.furniture.blockentity;

import java.util.List;
import java.util.UUID;
import java.util.stream.IntStream;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.ContainerUser;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.ContainerOpenersCounter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import tv.mapper.embellishcraft.furniture.block.LockerBlock;
import tv.mapper.embellishcraft.furniture.block.LockerPart;

public class LockerBlockEntity extends StorageBlockEntity implements LockerStorage
{
    private static final int SIZE = 27;
    private static final int[] SLOTS = IntStream.range(0, SIZE).toArray();

    @Nullable
    private UUID owner;
    private boolean locked;

    private final ContainerOpenersCounter openers = new ContainerOpenersCounter()
    {
        @Override
        protected void onOpen(Level level, BlockPos pos, BlockState state)
        {
            LockerBlockEntity.this.playSound(SoundEvents.IRON_DOOR_OPEN);
        }

        @Override
        protected void onClose(Level level, BlockPos pos, BlockState state)
        {
            LockerBlockEntity.this.playSound(SoundEvents.IRON_DOOR_CLOSE);
        }

        @Override
        protected void openerCountChanged(Level level, BlockPos pos, BlockState state, int before, int after)
        {}

        @Override
        public boolean isOwnContainer(Player player)
        {
            return player.containerMenu instanceof ChestMenu menu && (menu.getContainer() == LockerBlockEntity.this || menu.getContainer() instanceof TallLocker tall && tall.contains(LockerBlockEntity.this));
        }
    };

    public LockerBlockEntity(BlockPos pos, BlockState state)
    {
        super(InitFurnitureBlockEntities.LOCKER, pos, state, SIZE);
    }

    public boolean belongsTo(Player player)
    {
        return player.getUUID().equals(this.owner);
    }

    public void setOwner(UUID owner)
    {
        this.owner = owner;
        this.setChanged();
    }

    public boolean isLocked()
    {
        return this.locked;
    }

    public void setLocked(boolean locked)
    {
        this.locked = locked;
        this.setChanged();
    }

    @Override
    protected void saveAdditional(ValueOutput output)
    {
        super.saveAdditional(output);
        output.storeNullable("user_id", UUIDUtil.CODEC, this.owner);
        output.putBoolean("is_locked", this.locked);
    }

    @Override
    protected void loadAdditional(ValueInput input)
    {
        super.loadAdditional(input);
        this.owner = input.read("user_id", UUIDUtil.CODEC).orElse(null);
        this.locked = input.getBooleanOr("is_locked", false);
    }

    @Override
    protected Component getDefaultName()
    {
        return Component.translatable("embellishcraft.container.locker");
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory inventory)
    {
        return ChestMenu.threeRows(id, inventory, this);
    }

    @Override
    public void startOpen(ContainerUser user)
    {
        if(!this.remove && !user.getLivingEntity().isSpectator())
            this.openers.incrementOpeners(user.getLivingEntity(), this.getLevel(), this.getBlockPos(), this.getBlockState(), user.getContainerInteractionRange());
    }

    @Override
    public void stopOpen(ContainerUser user)
    {
        if(!this.remove && !user.getLivingEntity().isSpectator())
            this.openers.decrementOpeners(user.getLivingEntity(), this.getLevel(), this.getBlockPos(), this.getBlockState());
    }

    @Override
    public List<ContainerUser> getEntitiesWithContainerOpen()
    {
        return this.openers.getEntitiesWithContainerOpen(this.getLevel(), this.getBlockPos());
    }

    public void recheckOpen()
    {
        if(!this.remove)
            this.openers.recheckOpeners(this.getLevel(), this.getBlockPos(), this.getBlockState());
    }

    /** A tall locker sounds once, from its top half. */
    private void playSound(SoundEvent sound)
    {
        if(this.getBlockState().getValue(LockerBlock.TYPE) != LockerPart.BOTTOM)
            this.level.playSound(null, this.worldPosition, sound, SoundSource.BLOCKS, 0.5F, this.level.getRandom().nextFloat() * 0.1F + 0.9F);
    }

    @Override
    public int[] getSlotsForFace(Direction side)
    {
        return SLOTS;
    }

    @Override
    public boolean canPlaceItemThroughFace(int slot, ItemStack stack, @Nullable Direction side)
    {
        return !this.locked;
    }

    @Override
    public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction side)
    {
        return !this.locked;
    }
}
