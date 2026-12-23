package tv.mapper.embellishcraft.lights.block;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import org.apache.commons.lang3.tuple.Pair;
import tv.mapper.embellishcraft.core.ECConstants;
import tv.mapper.mapperbase.api.block.tools.ToolTypes;
import tv.mapper.mapperbase.api.registry.Registrar;



public class InitLightBlocks
{
    public static final Registrar REGISTRAR = new Registrar(ECConstants.MODID);

    public static final Map<DyeColor, LampBlock> TABLE_LAMP_BLOCKS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getSerializedName() + "_table_lamp", Block.Properties.of().sound(SoundType.WOOL).mapColor(type.getMapColor()).strength(.5F).sound(SoundType.WOOL).lightLevel(state -> state.getValue(LampBlock.LIT) ? 10 : 0), properties -> new LampBlock(properties, ToolTypes.NONE, false)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));
    public static final Map<DyeColor, LampBlock> MANUAL_TABLE_LAMP_BLOCKS = Arrays.stream(DyeColor.values()).map(type -> Pair.of(type, REGISTRAR.block(type.getSerializedName() + "_manual_table_lamp", Block.Properties.of().sound(SoundType.WOOL).mapColor(type.getMapColor()).strength(.5F).sound(SoundType.WOOL).lightLevel(state -> state.getValue(LampBlock.LIT) ? 10 : 0), properties -> new LampBlock(properties, ToolTypes.NONE, true)))).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

    /** Loads this class, and so registers everything in it. */
    public static void init()
    {}
}
