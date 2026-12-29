package renethan.enhancedminecraft.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import renethan.enhancedminecraft.RenethanEnhancedMinecraft;

public class ModEntityTypeIds {
    private static ResourceKey<EntityType<?>> create(String name) {
        return ResourceKey.create(Registries.ENTITY_TYPE, RenethanEnhancedMinecraft.id(name));
    }

    public static ResourceKey<EntityType<?>> PINE_CONE = create("pine_cone");
}