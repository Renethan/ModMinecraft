package renethan.enhancedminecraft.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import renethan.enhancedminecraft.RenethanEnhancedMinecraft;

public class ModItemIds {

    public static ResourceKey<Item> create(String name) {
        return ResourceKey.create(
                Registries.ITEM,
                RenethanEnhancedMinecraft.id(name)
        );
    }

    public static final ResourceKey<Item> SUSPICIOUS_SUBSTANCE = create("suspicious_substance");
    public static final ResourceKey<Item> COOKED_ROTTEN_FLESH = create("cooked_rotten_flesh");
    public static final ResourceKey<Item> PINE_CONE = create("pine_cone");
}