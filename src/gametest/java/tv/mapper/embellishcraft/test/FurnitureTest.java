package tv.mapper.embellishcraft.test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Stream;

import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.locale.Language;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import tv.mapper.embellishcraft.building.block.InitBuildingBlocks;
import tv.mapper.embellishcraft.client.CrateScreen;
import tv.mapper.embellishcraft.core.util.McWoods;
import tv.mapper.embellishcraft.furniture.block.InitFurnitureBlocks;
import tv.mapper.embellishcraft.furniture.block.LockerBlock;
import tv.mapper.embellishcraft.furniture.block.LockerPart;
import tv.mapper.embellishcraft.furniture.blockentity.CrateBlockEntity;
import tv.mapper.embellishcraft.furniture.blockentity.LockerBlockEntity;
import tv.mapper.embellishcraft.furniture.entity.SitEntity;
import tv.mapper.embellishcraft.industrial.block.InitIndustrialBlocks;
import tv.mapper.embellishcraft.lights.block.InitLightBlocks;
import tv.mapper.embellishcraft.lights.block.LampBlock;
import tv.mapper.embellishcraft.rocks.block.InitRockBlocks;
import tv.mapper.mapperbase.api.registry.Registrar;
import tv.mapper.mapperbase.item.MB_Items;

/** Places everything, then uses what can be used. */
public class FurnitureTest implements FabricClientGameTest
{
    private static final BlockPos SPOT = new BlockPos(0, -60, 0);

    private final List<String> problems = new ArrayList<>();

    @Override
    public void runTest(ClientGameTestContext context)
    {
        try(TestSingleplayerContext world = context.worldBuilder().create())
        {
            TestServerContext server = world.getServer();
            server.runCommand("gamemode creative @a");
            server.runCommand("time set noon");
            server.runCommand("tp @a 3 -60 6 180 30");
            context.waitTicks(5);
            server.runOnServer(this::placeAll);
            server.runOnServer(this::recipes);
            server.runOnServer(this::ores);
            this.models(context);
            server.runOnServer(this::lamps);
            server.runOnServer(this::rivets);
            server.runOnServer(this::lockers);
            server.runOnServer(this::crates);

            server.runOnServer(all -> use(all, SPOT));
            context.waitTicks(5);
            this.check(context.computeOnClient(client -> client.gui.screen() instanceof CrateScreen), "The crate shows no screen");
            context.takeScreenshot("crate");
            server.runOnServer(all -> player(all).closeContainer());

            server.runOnServer(this::sit);
            context.waitTicks(5);
            server.runOnServer(all -> this.check(player(all).getVehicle() instanceof SitEntity, "The chair throws the player off"));
            server.runOnServer(all -> player(all).stopRiding());
            context.waitTicks(5);
            server.runOnServer(all -> this.check(all.overworld().getEntitiesOfClass(SitEntity.class, player(all).getBoundingBox().inflate(8)).isEmpty(), "The seat stays behind"));

            server.runOnServer(this::show);
            context.waitTicks(40);
            context.takeScreenshot("furniture");
        }
        if(!this.problems.isEmpty())
            throw new AssertionError(this.problems.size() + " problems: " + this.problems);
    }

    private static Stream<Block> blocks()
    {
        return Stream.of(InitBuildingBlocks.REGISTRAR, InitFurnitureBlocks.REGISTRAR, InitIndustrialBlocks.REGISTRAR, InitLightBlocks.REGISTRAR, InitRockBlocks.REGISTRAR).map(Registrar::blocks).flatMap(List::stream);
    }

    private static ServerPlayer player(MinecraftServer server)
    {
        return server.getPlayerList().getPlayers().getFirst();
    }

    private static void use(MinecraftServer server, BlockPos pos)
    {
        ServerPlayer player = player(server);
        player.gameMode.useItemOn(player, server.overworld(), player.getMainHandItem(), InteractionHand.MAIN_HAND, new BlockHitResult(Vec3.atCenterOf(pos).add(0, 0.4, 0), Direction.UP, pos, false));
    }

    private static void place(MinecraftServer server, BlockPos pos, Block block)
    {
        player(server).setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(block));
        use(server, pos.below());
        player(server).setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
    }

    private static void clear(MinecraftServer server)
    {
        for(BlockPos pos : BlockPos.betweenClosed(SPOT.offset(-1, 0, -1), SPOT.offset(1, 3, 1)))
            server.overworld().setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
    }

    /** Ladders and rungs hang on something. */
    private void placeOnWall(MinecraftServer server, Block block)
    {
        ServerPlayer player = player(server);
        BlockPos wall = SPOT.north();
        server.overworld().setBlockAndUpdate(wall, Blocks.STONE.defaultBlockState());
        player.gameMode.useItemOn(player, server.overworld(), new ItemStack(block), InteractionHand.MAIN_HAND, new BlockHitResult(Vec3.atCenterOf(wall).add(0, 0, 0.5), Direction.SOUTH, wall, false));
    }

    private void placeAll(MinecraftServer server)
    {
        ServerLevel level = server.overworld();
        ItemStack tool = new ItemStack(Items.NETHERITE_PICKAXE);
        int count = 0;
        for(Block block : blocks().toList())
        {
            clear(server);
            place(server, SPOT, block);
            if(level.isEmptyBlock(SPOT))
                this.placeOnWall(server, block);
            BlockState state = level.getBlockState(SPOT);
            this.check(state.is(block), block + " was not placed");
            count++;
            if(!state.is(block))
                continue;
            List<ItemStack> drops = new ArrayList<>(Block.getDrops(state, level, SPOT, level.getBlockEntity(SPOT), null, tool));
            for(Direction side : List.of(Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST))
                if(level.getBlockState(SPOT.relative(side)).is(block))
                    drops.addAll(Block.getDrops(level.getBlockState(SPOT.relative(side)), level, SPOT, null, null, tool));
            this.check(drops.size() == 1, block + " drops " + drops);
            this.check(!(block instanceof EntityBlock) || level.getBlockEntity(SPOT) != null, block + " holds nothing");
        }
        clear(server);
        System.out.println("PLACED " + count + " blocks");
    }

    private void recipes(MinecraftServer server)
    {
        long recipes = server.getRecipeManager().getRecipes().stream().filter(recipe -> recipe.id().identifier().getNamespace().equals("embellishcraft")).count();
        this.check(recipes > 1300, "Only " + recipes + " recipes");
        System.out.println("LOADED " + recipes + " recipes");
    }

    private void ores(MinecraftServer server)
    {
        var plains = server.registryAccess().lookupOrThrow(Registries.BIOME).getOrThrow(Biomes.PLAINS).value();
        long ores = plains.getGenerationSettings().features().stream().flatMap(step -> step.stream()).filter(feature -> feature.unwrapKey().orElseThrow().identifier().getNamespace().equals("embellishcraft")).count();
        this.check(ores == 5, "Plains hold " + ores + " kinds of stone");
    }

    private void models(ClientGameTestContext context)
    {
        context.runOnClient(client ->
        {
            var models = client.getModelManager().getBlockStateModelSet();
            for(Block block : blocks().toList())
            {
                this.check(Language.getInstance().has(block.getDescriptionId()), block + " has no name");
                for(BlockState state : block.getStateDefinition().getPossibleStates())
                {
                    if(models.get(state) == models.missingModel())
                    {
                        this.check(false, "No model for " + state);
                        break;
                    }
                    List<BlockStateModelPart> parts = new ArrayList<>();
                    models.get(state).collectParts(RandomSource.create(0), parts);
                    boolean untextured = parts.stream().flatMap(part -> Stream.concat(part.getQuads(null).stream(), Stream.of(Direction.values()).flatMap(side -> part.getQuads(side).stream()))).anyMatch(quad -> quad.materialInfo().sprite().contents().name().getPath().equals("missingno"));
                    if(untextured)
                    {
                        this.check(false, "No texture for " + state);
                        break;
                    }
                }
            }
        });
    }

    private void lamps(MinecraftServer server)
    {
        ServerLevel level = server.overworld();
        Block byHand = InitLightBlocks.MANUAL_TABLE_LAMP_BLOCKS.get(DyeColor.RED);
        level.setBlockAndUpdate(SPOT, byHand.defaultBlockState());
        this.check(level.getBlockState(SPOT).getLightEmission() == 0, "The lamp shines when off");
        use(server, SPOT);
        this.check(level.getBlockState(SPOT).getLightEmission() == 10, "The lamp does not switch on by hand");

        level.setBlockAndUpdate(SPOT, InitLightBlocks.TABLE_LAMP_BLOCKS.get(DyeColor.RED).defaultBlockState());
        level.setBlockAndUpdate(SPOT.east(), Blocks.REDSTONE_BLOCK.defaultBlockState());
        this.check(level.getBlockState(SPOT).getValue(LampBlock.LIT), "Redstone does not switch the lamp on");
        clear(server);
    }

    private void rivets(MinecraftServer server)
    {
        ServerLevel level = server.overworld();
        ServerPlayer player = player(server);
        level.setBlockAndUpdate(SPOT, InitIndustrialBlocks.IRON_BEAM.defaultBlockState().setValue(BlockStateProperties.AXIS, Direction.Axis.X));
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(MB_Items.RIVET));
        use(server, SPOT);
        this.check(level.getBlockState(SPOT).is(InitIndustrialBlocks.BOLTED_IRON_BEAM) && level.getBlockState(SPOT).getValue(BlockStateProperties.AXIS) == Direction.Axis.X, "The rivet makes " + level.getBlockState(SPOT));
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(MB_Items.FLATTER_HAMMER));
        use(server, SPOT);
        this.check(level.getBlockState(SPOT).is(InitIndustrialBlocks.IRON_BEAM), "The hammer makes " + level.getBlockState(SPOT));
        player.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
        clear(server);
    }

    private void lockers(MinecraftServer server)
    {
        ServerLevel level = server.overworld();
        ServerPlayer player = player(server);
        place(server, SPOT, InitFurnitureBlocks.LOCKER);
        player.setShiftKeyDown(true);
        place(server, SPOT.above(), InitFurnitureBlocks.LOCKER);
        player.setShiftKeyDown(false);
        this.check(level.getBlockState(SPOT).getValue(LockerBlock.TYPE) == LockerPart.BOTTOM && level.getBlockState(SPOT.above()).getValue(LockerBlock.TYPE) == LockerPart.TOP, "Two lockers do not make a tall one");

        LockerBlockEntity bottom = (LockerBlockEntity)level.getBlockEntity(SPOT);
        LockerBlockEntity top = (LockerBlockEntity)level.getBlockEntity(SPOT.above());
        this.check(HopperBlockEntity.addItem(null, HopperBlockEntity.getContainerAt(level, SPOT), new ItemStack(Items.APPLE), Direction.NORTH).isEmpty() && top.getItem(0).is(Items.APPLE), "A hopper does not fill the tall locker from its top");

        use(server, SPOT);
        this.check(player.containerMenu.slots.size() == 54 + 36, "The tall locker opens " + player.containerMenu.slots.size() + " slots");
        player.closeContainer();

        player.setShiftKeyDown(true);
        use(server, SPOT);
        player.setShiftKeyDown(false);
        this.check(bottom.isLocked() && top.isLocked(), "Sneaking does not lock both halves");
        this.check(!HopperBlockEntity.addItem(null, HopperBlockEntity.getContainerAt(level, SPOT), new ItemStack(Items.APPLE), Direction.NORTH).isEmpty(), "A hopper gets into a locked locker");

        bottom.setOwner(UUID.randomUUID());
        use(server, SPOT);
        this.check(player.containerMenu == player.inventoryMenu, "Anyone opens a locked locker");

        var saved = bottom.saveWithoutMetadata(level.registryAccess());
        this.check(saved.getBooleanOr("is_locked", false) && saved.getIntArray("user_id").isPresent(), "The lock is not saved: " + saved);

        level.destroyBlock(SPOT, false);
        this.check(level.getBlockState(SPOT.above()).getValue(LockerBlock.TYPE) == LockerPart.SINGLE, "The other half stays tall");
        clear(server);
    }

    private void crates(MinecraftServer server)
    {
        ServerLevel level = server.overworld();
        Block oak = InitFurnitureBlocks.WOODEN_CRATE_BLOCKS.get(McWoods.OAK);
        place(server, SPOT, oak);
        CrateBlockEntity crate = (CrateBlockEntity)level.getBlockEntity(SPOT);
        crate.setItem(3, new ItemStack(Items.DIAMOND, 5));
        this.check(!crate.canPlaceItem(0, new ItemStack(oak)) && !crate.canPlaceItem(0, new ItemStack(Items.SHULKER_BOX)) && crate.canPlaceItem(0, new ItemStack(Items.APPLE)), "The crate takes the wrong things");

        List<ItemStack> drops = Block.getDrops(level.getBlockState(SPOT), level, SPOT, crate, null, ItemStack.EMPTY);
        this.check(drops.size() == 1 && drops.getFirst().get(DataComponents.CONTAINER).nonEmptyItemCopyStream().anyMatch(stack -> stack.is(Items.DIAMOND) && stack.getCount() == 5), "The broken crate forgets its content");
        clear(server);

        player(server).setItemInHand(InteractionHand.MAIN_HAND, drops.getFirst());
        use(server, SPOT.below());
        player(server).setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
        this.check(level.getBlockEntity(SPOT) instanceof CrateBlockEntity again && again.getItem(3).getCount() == 5, "The crate placed again is empty");
    }

    private void sit(MinecraftServer server)
    {
        clear(server);
        server.overworld().setBlockAndUpdate(SPOT, InitFurnitureBlocks.CHAIR_BLOCKS.get(McWoods.OAK).defaultBlockState());
        use(server, SPOT);
        this.check(player(server).getVehicle() instanceof SitEntity, "Nobody sits on the chair");
    }

    private void show(MinecraftServer server)
    {
        clear(server);
        ServerLevel level = server.overworld();
        player(server).teleportTo(3, -59, 6);
        int column = 0;
        for(Map.Entry<McWoods, Map<DyeColor, ? extends Block>> beds : Map.<McWoods, Map<DyeColor, ? extends Block>>copyOf(InitFurnitureBlocks.FANCY_BED_BLOCKS).entrySet())
        {
            McWoods wood = beds.getKey();
            BlockPos at = SPOT.offset(column++, 0, 0);
            place(server, at, beds.getValue().get(DyeColor.byId(column)));
            level.setBlockAndUpdate(at.north(3), InitFurnitureBlocks.FANCY_CHEST_BLOCKS.get(wood).defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH));
            level.setBlockAndUpdate(at.north(3).above(), InitFurnitureBlocks.WOODEN_CRATE_BLOCKS.get(wood).defaultBlockState());
            level.setBlockAndUpdate(at.north(3).above(2), InitFurnitureBlocks.FANCY_TABLE_BLOCKS.get(wood).defaultBlockState());
        }
        level.setBlockAndUpdate(SPOT.offset(-2, 0, -2), InitFurnitureBlocks.LOCKER.defaultBlockState().setValue(LockerBlock.FACING, Direction.SOUTH));
    }

    private void check(boolean holds, String otherwise)
    {
        if(!holds)
            this.problems.add(otherwise);
    }
}
