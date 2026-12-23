package tv.mapper.embellishcraft.furniture.entity;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import tv.mapper.embellishcraft.core.ECConstants;

public class InitFurnitureEntities
{
    private static final ResourceKey<EntityType<?>> SIT_KEY = ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(ECConstants.MODID, "sit_entity"));

    public static final EntityType<SitEntity> SIT_ENTITY = Registry.register(BuiltInRegistries.ENTITY_TYPE, SIT_KEY, EntityType.Builder.<SitEntity>of(SitEntity::new, MobCategory.MISC).sized(.5f, .5f).build(SIT_KEY));

    /** Loads this class, and so registers everything in it. */
    public static void init()
    {}
}
