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
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import renethan.enhancedminecraft.item.ModItemsIngredients;

public class LootTableModifications {
    public static void initialize(){
        pineConeDropsDromLeaves();
        //strippedLogDropsSticks();
    }

    private static void pineConeDropsDromLeaves(){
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

//    private static void strippedLogDropsSticks(){
//        LootTableEvents.REPLACE.register((key, tableBuilder, source, registries) ->{
//            // Change la loot pool des troncs
//            if (source.isBuiltin() && Blocks.OAK_LOG.getLootTable().orElseThrow().equals(key)) {
//                // Crée une loot pool contenant les sticks
//                LootPool.Builder pool = LootPool.lootPool()
//                    // Ajout des Sticks
//                    .add(LootItem.lootTableItem(Items.STICK))
//                    // Si click droit avec hache
//                    .when(LootItemEntityPropertyCondition.hasProperties(
//                        LootContext.EntityTarget.INTERACTING_ENTITY,
//                        EntityPredicate.Builder.entity().equipment(
//                            EntityEquipmentPredicate.Builder.equipment().mainhand(
//                                ItemPredicate.Builder.item().of(
//                                    registries.lookupOrThrow(Registries.ITEM),
//                                    Items.IRON_AXE
//                                )
//                            )
//                        )
//                    ));
//
//                // Add the loot pool to the loot table
//                return LootTable.lootTable().withPool(pool).build();
//            }
//            return null;
//        });
//    }
}
