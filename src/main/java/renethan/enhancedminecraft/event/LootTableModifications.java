package renethan.enhancedminecraft.event;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.predicates.entity.EntityEquipmentPredicate;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import renethan.enhancedminecraft.item.ModItemsIngredients;

public class LootTableModifications {
    public static void initialize(){
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) ->{
            // Change la loot pool des feuilles de sapin
            if (source.isBuiltin() && Blocks.SPRUCE_LEAVES.getLootTable().orElseThrow().equals(key)) {
                // Crée une loot pool contenant la pomme de pin
                LootPool.Builder pool = LootPool.lootPool()
                        // Ajout des pommes de pin
                        .add(LootItem.lootTableItem(ModItemsIngredients.PINE_CONE))
                        // 1/10 chances de drop
                        .when(LootItemRandomChanceCondition.randomChance(0.1F));

                // Add the loot pool to the loot table
                tableBuilder.withPool(pool);
            }
        });
    }
}
