package renethan.enhancedminecraft.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import renethan.enhancedminecraft.item.projectile.PineCone;

/**
 * Classe regroupant les objets de type Ingrédient (générique entre autre)
 */
public class ModItemsIngredients {

    public static void initialize() {
        //Ingrédient -> Suspicious_substance
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register(creativeTab -> creativeTab.accept(SUSPICIOUS_SUBSTANCE));

        //Ingrédient -> Pine_cone
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register(creativeTab -> creativeTab.accept(PINE_CONE));
    }


    public static final Item SUSPICIOUS_SUBSTANCE = ModItems.register(
            ModItemIds.SUSPICIOUS_SUBSTANCE,
            Item::new,
            new Item.Properties().stacksTo(4)
    );

    public static final Item PINE_CONE = ModItems.register(
            ModItemIds.PINE_CONE,
            PineCone::new,
            new Item.Properties().stacksTo(16).cookingFuel(ContextIntProviders.COOKING_TIME_WOOL)
    );
}