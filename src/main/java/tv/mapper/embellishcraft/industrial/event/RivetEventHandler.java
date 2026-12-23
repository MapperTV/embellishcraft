package tv.mapper.embellishcraft.industrial.event;

import java.util.Map;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import tv.mapper.embellishcraft.industrial.block.InitIndustrialBlocks;
import tv.mapper.mapperbase.item.MB_Items;

/** Bolts beams with a rivet, and takes the rivet back with a flatter hammer. */
public class RivetEventHandler
{
    private static final Map<Block, Block> BOLTED = Map.of(InitIndustrialBlocks.IRON_BEAM, InitIndustrialBlocks.BOLTED_IRON_BEAM, InitIndustrialBlocks.STEEL_BEAM, InitIndustrialBlocks.BOLTED_STEEL_BEAM);
    private static final Map<Block, Block> UNBOLTED = Map.of(InitIndustrialBlocks.BOLTED_IRON_BEAM, InitIndustrialBlocks.IRON_BEAM, InitIndustrialBlocks.BOLTED_STEEL_BEAM, InitIndustrialBlocks.STEEL_BEAM);

    public static void init()
    {
        UseBlockCallback.EVENT.register(RivetEventHandler::onRightClickBlock);
    }

    private static InteractionResult onRightClickBlock(Player player, Level world, InteractionHand hand, BlockHitResult hit)
    {
        ItemStack stack = player.getMainHandItem();
        if(hand != InteractionHand.MAIN_HAND || !player.mayBuild())
            return InteractionResult.PASS;

        BlockPos pos = hit.getBlockPos();
        if(stack.is(MB_Items.RIVET) && replace(world, pos, BOLTED, SoundEvents.ZOMBIE_ATTACK_IRON_DOOR, 0.25F, 2.0F))
        {
            stack.consume(1, player);
            return InteractionResult.SUCCESS;
        }

        if((stack.is(MB_Items.FLATTER_HAMMER) || stack.is(MB_Items.REINFORCED_FLATTER_HAMMER)) && replace(world, pos, UNBOLTED, SoundEvents.LANTERN_HIT, 1.0F, 0.25F))
        {
            if(!player.isCreative())
            {
                Containers.dropItemStack(world, pos.getX(), pos.getY(), pos.getZ(), new ItemStack(MB_Items.RIVET));
                stack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
            }
            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }

    private static boolean replace(Level world, BlockPos pos, Map<Block, Block> others, SoundEvent sound, float volume, float pitch)
    {
        BlockState state = world.getBlockState(pos);
        Block other = others.get(state.getBlock());
        if(other == null)
            return false;

        world.setBlockAndUpdate(pos, other.withPropertiesOf(state));
        if(!world.isClientSide())
            world.playSound(null, pos, sound, SoundSource.BLOCKS, volume, pitch);
        return true;
    }
}
