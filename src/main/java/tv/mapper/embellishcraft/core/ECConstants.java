package tv.mapper.embellishcraft.core;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;

public class ECConstants
{
    public static final String MODID = "embellishcraft";

    public static final int CHAIR_BURN_TIME = 600;
    public static final int COUCH_BURN_TIME = 800;
    public static final int SUSPENDED_STAIR_BURN_TIME = 150;
    public static final int LARGE_SUSPENDED_STAIR_BURN_TIME = 250;
    public static final int DOOR_BURN_TIME = 200;
    public static final int CHEST_BURN_TIME = 300;
    public static final int BED_BURN_TIME = 800;

    /** Items that burn this many ticks in a furnace. */
    public static Item.Properties burnsFor(int ticks)
    {
        return new Item.Properties().component(DataComponents.COOKING_FUEL, new CookingFuel(new ResolvableInt.Constant(ticks), ResolvableFloat.fromKey(ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
    }
}
