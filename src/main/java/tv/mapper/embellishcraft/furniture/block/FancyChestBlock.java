package tv.mapper.embellishcraft.furniture.block;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import tv.mapper.embellishcraft.furniture.blockentity.FancyChestBlockEntity;
import tv.mapper.embellishcraft.furniture.blockentity.InitFurnitureBlockEntities;

public class FancyChestBlock extends ChestBlock
{
    public FancyChestBlock(Properties properties)
    {
        super(() -> InitFurnitureBlockEntities.FANCY_CHEST, SoundEvents.CHEST_OPEN, SoundEvents.CHEST_CLOSE, properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state)
    {
        return new FancyChestBlockEntity(pos, state);
    }
}
