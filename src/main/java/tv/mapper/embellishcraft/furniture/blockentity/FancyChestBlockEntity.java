package tv.mapper.embellishcraft.furniture.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class FancyChestBlockEntity extends ChestBlockEntity
{
    public FancyChestBlockEntity(BlockPos pos, BlockState state)
    {
        super(InitFurnitureBlockEntities.FANCY_CHEST, pos, state);
    }
}
