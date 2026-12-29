package renethan.enhancedminecraft.item;


import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

/**
 * Classe regroupant les consommables (nourriture et boissons)
 */
public class ModItemsFood {

    public static void initialize() {
        // Ajoute à l'onglet Nourriture du mode créatif l'objet Cooked_rotten_flesh
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register(creativeTab -> creativeTab.accept(COOKED_ROTTEN_FLESH));
    }

    public static final Item COOKED_ROTTEN_FLESH = ModItems.register(
            ModItemIds.COOKED_ROTTEN_FLESH,
            Item::new,
            new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationModifier(4).build())
    );
}