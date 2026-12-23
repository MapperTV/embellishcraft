package tv.mapper.embellishcraft.furniture.menu;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import tv.mapper.embellishcraft.core.ECConstants;
import tv.mapper.embellishcraft.furniture.block.CrateBlock;

public class CrateMenu extends AbstractContainerMenu
{
    private static final int ROWS = 4;
    private static final int COLUMNS = 4;
    public static final int SIZE = ROWS * COLUMNS;

    public static final MenuType<CrateMenu> TYPE = Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(ECConstants.MODID, "crate_4x4"), new MenuType<>(CrateMenu::new, FeatureFlags.VANILLA_SET));

    private final Container crate;

    private CrateMenu(int id, Inventory inventory)
    {
        this(id, inventory, new SimpleContainer(SIZE));
    }

    public CrateMenu(int id, Inventory inventory, Container crate)
    {
        super(TYPE, id);
        checkContainerSize(crate, SIZE);
        this.crate = crate;
        crate.startOpen(inventory.player);

        for(int row = 0; row < ROWS; row++)
            for(int column = 0; column < COLUMNS; column++)
                this.addSlot(new Slot(crate, column + row * COLUMNS, 53 + column * 18, 18 + row * 18)
                {
                    @Override
                    public boolean mayPlace(ItemStack stack)
                    {
                        return CrateBlock.accepts(stack);
                    }
                });
        this.addStandardInventorySlots(inventory, 8, 103);
    }

    /** Loads this class, and so registers its type. */
    public static void init()
    {}

    @Override
    public boolean stillValid(Player player)
    {
        return this.crate.stillValid(player);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index)
    {
        Slot slot = this.slots.get(index);
        if(!slot.hasItem())
            return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack before = stack.copy();
        boolean moved = index < SIZE ? this.moveItemStackTo(stack, SIZE, this.slots.size(), true) : this.moveItemStackTo(stack, 0, SIZE, false);
        if(!moved)
            return ItemStack.EMPTY;

        if(stack.isEmpty())
            slot.setByPlayer(ItemStack.EMPTY);
        else
            slot.setChanged();
        return before;
    }

    @Override
    public void removed(Player player)
    {
        super.removed(player);
        this.crate.stopOpen(player);
    }
}
