package tv.mapper.embellishcraft.furniture.blockentity;

import java.util.Collection;
import java.util.List;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import tv.mapper.embellishcraft.core.ECConstants;
import tv.mapper.embellishcraft.furniture.block.InitFurnitureBlocks;

public class InitFurnitureBlockEntities
{
    public static final BlockEntityType<FancyChestBlockEntity> FANCY_CHEST = register("custom_chest", FancyChestBlockEntity::new, InitFurnitureBlocks.FANCY_CHEST_BLOCKS.values());
    public static final BlockEntityType<CrateBlockEntity> CRATE = register("crate", CrateBlockEntity::new, InitFurnitureBlocks.WOODEN_CRATE_BLOCKS.values());
    public static final BlockEntityType<LockerBlockEntity> LOCKER = register("vertical_chest", LockerBlockEntity::new, List.of(InitFurnitureBlocks.LOCKER));

    private static <T extends BlockEntity> BlockEntityType<T> register(String name, FabricBlockEntityTypeBuilder.Factory<T> maker, Collection<? extends Block> blocks)
    {
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Identifier.fromNamespaceAndPath(ECConstants.MODID, name), FabricBlockEntityTypeBuilder.<T>create(maker, blocks.toArray(new Block[0])).build());
    }

    /** Loads this class, and so registers everything in it. */
    public static void init()
    {}
}
