package tv.mapper.embellishcraft.core.item;

import java.util.Random;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.ItemLike;
import tv.mapper.embellishcraft.building.block.InitBuildingBlocks;
import tv.mapper.embellishcraft.core.util.McWoods;
import tv.mapper.embellishcraft.core.util.RockType;
import tv.mapper.embellishcraft.furniture.block.InitFurnitureBlocks;
import tv.mapper.embellishcraft.industrial.block.InitIndustrialBlocks;
import tv.mapper.embellishcraft.lights.block.InitLightBlocks;
import tv.mapper.embellishcraft.rocks.block.InitRockBlocks;
import tv.mapper.mapperbase.api.registry.Registrar;

public class ModItemGroups
{
    private static final Random RAND = new Random();

    public static void init()
    {
        tab("building", InitBuildingBlocks.REGISTRAR, InitBuildingBlocks.DARK_BRICKS);
        tab("furniture", InitFurnitureBlocks.REGISTRAR, InitFurnitureBlocks.CHAIR_BLOCKS.get(McWoods.byId(RAND.nextInt(5))));
        tab("industrial", InitIndustrialBlocks.REGISTRAR, InitIndustrialBlocks.WARNING_STEEL_DOOR);
        tab("light", InitLightBlocks.REGISTRAR, InitLightBlocks.TABLE_LAMP_BLOCKS.get(DyeColor.byId(RAND.nextInt(15))));
        tab("rocks", InitRockBlocks.REGISTRAR, InitRockBlocks.POLISHED_ROCK_BLOCKS.get(RockType.byId(RAND.nextInt(5))));
    }

    private static void tab(String part, Registrar registrar, ItemLike icon)
    {
        String name = "embellishcraft_" + part + "_group";
        registrar.tab(name, icon, "itemGroup." + name, registrar.items());
    }
}
