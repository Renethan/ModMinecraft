package renethan.enhancedminecraft;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import renethan.enhancedminecraft.entity.ModEntityTypes;
import renethan.enhancedminecraft.event.LootTableModifications;
import renethan.enhancedminecraft.item.ModItems;
import renethan.enhancedminecraft.item.ModItemsIngredients;
import renethan.enhancedminecraft.item.ModItemsFood;
import renethan.enhancedminecraft.item.ModItemsTools;

public class RenethanEnhancedMinecraft implements ModInitializer {
	public static final String MOD_ID = "renethan-enhanced-minecraft";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		// CREATIVE TAB
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, ModItems.CUSTOM_CREATIVE_TAB_KEY, ModItems.CUSTOM_CREATIVE_TAB);

		// ITEMS
		ModItemsIngredients.initialize();
		ModItemsTools.initialize();
		ModItemsFood.initialize();

		// ENTITIES
		ModEntityTypes.initialize();

		// EVENTS
		LootTableModifications.initialize();

		LOGGER.info("Hello Fabric world!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
