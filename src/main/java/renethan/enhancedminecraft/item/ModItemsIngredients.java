package renethan.enhancedminecraft.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

/**
 * Classe regroupant les objets de type Ingrédient (générique entre autre)
 */
public class ModItemsIngredients {

    public static void initialize() {
        // Ajoute à l'onglet Ingrédient du mode créatif l'objet Suspicious_substance
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register(creativeTab -> creativeTab.accept(SUSPICIOUS_SUBSTANCE));
    }


    public static final Item SUSPICIOUS_SUBSTANCE = ModItems.register(
            ModItemIds.SUSPICIOUS_SUBSTANCE,
            Item::new,
            new Item.Properties().stacksTo(4)
    );
}