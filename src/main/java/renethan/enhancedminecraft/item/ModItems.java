package renethan.enhancedminecraft.item;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import renethan.enhancedminecraft.RenethanEnhancedMinecraft;

import java.util.function.Function;

/**
 * Classe permettant avec son unique méthode register() d'enregistrer dans le jeu les items personnalisés du mod.
 */
public class ModItems {
    public static Item register(
            ResourceKey<Item> itemKey,
            Function<Item.Properties, Item> itemFactory,
            Item.Properties settings
    ) {

        Item item = itemFactory.apply(
                settings.setId(itemKey)
        );

        Registry.register(
                BuiltInRegistries.ITEM,
                itemKey,
                item
        );

        return item;
    }

    public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), RenethanEnhancedMinecraft.id("creative_tab")
    );

    public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItemsIngredients.PINE_CONE))
            .title(Component.translatable("creativeTab.renethan-enhanced-minecraft"))
            .displayItems((params, output) -> {
                output.accept(ModItemsIngredients.SUSPICIOUS_SUBSTANCE);
                output.accept(ModItemsIngredients.PINE_CONE);
                output.accept(ModItemsFood.COOKED_ROTTEN_FLESH);
            })
            .build();
}