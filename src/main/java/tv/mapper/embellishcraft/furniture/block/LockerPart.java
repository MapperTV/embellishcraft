package tv.mapper.embellishcraft.furniture.block;

import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;

public enum LockerPart implements StringRepresentable
{
    SINGLE("single"),
    TOP("top"),
    BOTTOM("bottom");

    private final String name;

    LockerPart(String name)
    {
        this.name = name;
    }

    public LockerPart opposite()
    {
        return switch(this)
        {
            case SINGLE -> SINGLE;
            case TOP -> BOTTOM;
            case BOTTOM -> TOP;
        };
    }

    /** Whether the other half of a tall locker is on that side. */
    public boolean isJoined(Direction side)
    {
        return this == TOP && side == Direction.DOWN || this == BOTTOM && side == Direction.UP;
    }

    @Override
    public String getSerializedName()
    {
        return this.name;
    }
}
