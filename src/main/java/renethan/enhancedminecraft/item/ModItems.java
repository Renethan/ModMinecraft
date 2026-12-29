package renethan.enhancedminecraft.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {

    public static void initialize() {
        // Ajoute à l'onglet Ingrédient du mode créatif l'objet Suspicious_substance
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register(creativeTab -> creativeTab.accept(SUSPICIOUS_SUBSTANCE));

        // Ajoute à l'onglet Nourriture du mode créatif l'objet Cooked_rotten_flesh
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register(creativeTab -> creativeTab.accept(COOKED_ROTTEN_FLESH));
    }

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

    public static final Item SUSPICIOUS_SUBSTANCE = register(
            ModItemIds.SUSPICIOUS_SUBSTANCE,
            Item::new,
            new Item.Properties().stacksTo(4)
    );

    public static final Item COOKED_ROTTEN_FLESH = register(
            ModItemIds.COOKED_ROTTEN_FLESH,
            Item::new,
            new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationModifier(4).build())
    );
}