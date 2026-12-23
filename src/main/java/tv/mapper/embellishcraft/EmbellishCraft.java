package tv.mapper.embellishcraft;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import tv.mapper.embellishcraft.building.block.InitBuildingBlocks;
import tv.mapper.embellishcraft.building.item.InitBuildingItems;
import tv.mapper.embellishcraft.core.ECConstants;
import tv.mapper.embellishcraft.core.item.ModItemGroups;
import tv.mapper.embellishcraft.furniture.block.InitFurnitureBlocks;
import tv.mapper.embellishcraft.furniture.blockentity.InitFurnitureBlockEntities;
import tv.mapper.embellishcraft.furniture.entity.InitFurnitureEntities;
import tv.mapper.embellishcraft.furniture.item.InitFurnitureItems;
import tv.mapper.embellishcraft.furniture.menu.CrateMenu;
import tv.mapper.embellishcraft.industrial.block.InitIndustrialBlocks;
import tv.mapper.embellishcraft.industrial.event.RivetEventHandler;
import tv.mapper.embellishcraft.industrial.item.InitIndustrialItems;
import tv.mapper.embellishcraft.lights.block.InitLightBlocks;
import tv.mapper.embellishcraft.lights.item.InitLightItems;
import tv.mapper.embellishcraft.rocks.block.InitRockBlocks;
import tv.mapper.embellishcraft.rocks.item.InitRockItems;

public class EmbellishCraft implements ModInitializer
{
    @Override
    public void onInitialize()
    {
        InitBuildingBlocks.init();
        InitBuildingItems.init();
        InitFurnitureBlocks.init();
        InitFurnitureItems.init();
        InitFurnitureBlockEntities.init();
        InitFurnitureEntities.init();
        CrateMenu.init();
        InitIndustrialBlocks.init();
        InitIndustrialItems.init();
        InitLightBlocks.init();
        InitLightItems.init();
        InitRockBlocks.init();
        InitRockItems.init();
        ModItemGroups.init();
        RivetEventHandler.init();

        addOre("ore_basalt", BiomeTags.IS_OVERWORLD);
        addOre("ore_gneiss", BiomeTags.IS_OVERWORLD);
        addOre("ore_jade", BiomeTags.IS_OVERWORLD);
        addOre("ore_larvikite", ConventionalBiomeTags.IS_COLD_OVERWORLD);
        addOre("ore_marble", ConventionalBiomeTags.IS_OVERWORLD);
        addOre("ore_slate", BiomeTags.IS_OVERWORLD);
    }

    private static void addOre(String name, TagKey<Biome> biomes)
    {
        BiomeModifications.addFeature(BiomeSelectors.tag(biomes), GenerationStep.Decoration.UNDERGROUND_ORES, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(ECConstants.MODID, name)));
    }
}
