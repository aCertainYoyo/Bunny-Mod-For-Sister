package com.acertainyoyo.bunnymod;

import com.acertainyoyo.bunnymod.registry.ModBlocks;
import com.acertainyoyo.bunnymod.registry.ModCreativeTabs;
import com.acertainyoyo.bunnymod.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.registry.VillagerInteractionRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;

public class BunnyMod implements ModInitializer {
	public static final String MOD_ID = "bunnymod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final Set<Identifier> GRASS_LOOT_TABLES = Set.of(
		Blocks.SHORT_GRASS.getLootTable().map(k -> k.identifier()).orElse(Identifier.withDefaultNamespace("blocks/short_grass")),
		Blocks.TALL_GRASS.getLootTable().map(k -> k.identifier()).orElse(Identifier.withDefaultNamespace("blocks/tall_grass")),
		Blocks.FERN.getLootTable().map(k -> k.identifier()).orElse(Identifier.withDefaultNamespace("blocks/fern"))
	);

	private static final Set<Identifier> CHEST_LOOT_TABLES = Set.of(
		BuiltInLootTables.VILLAGE_PLAINS_HOUSE.identifier(),
		BuiltInLootTables.VILLAGE_TAIGA_HOUSE.identifier(),
		BuiltInLootTables.VILLAGE_SNOWY_HOUSE.identifier(),
		BuiltInLootTables.VILLAGE_SAVANNA_HOUSE.identifier(),
		BuiltInLootTables.VILLAGE_DESERT_HOUSE.identifier(),
		BuiltInLootTables.SHIPWRECK_SUPPLY.identifier(),
		BuiltInLootTables.PILLAGER_OUTPOST.identifier()
	);

	@Override
	public void onInitialize() {
		ModBlocks.init();
		ModItems.init();
		ModCreativeTabs.init();

		VillagerInteractionRegistries.registerGatherableItem(ModItems.LETTUCE);
		VillagerInteractionRegistries.registerCompostable(ModItems.LETTUCE);
		VillagerInteractionRegistries.registerGatherableItem(ModItems.CORN);
		VillagerInteractionRegistries.registerCompostable(ModItems.CORN);

		LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
			if (!source.isBuiltin()) {
				return;
			}
			Identifier id = key.identifier();
			if (GRASS_LOOT_TABLES.contains(id)) {
				tableBuilder.withPool(
					LootPool.lootPool()
						.when(LootItemRandomChanceCondition.randomChance(0.10F))
						.add(LootItem.lootTableItem(ModItems.LETTUCE))
				);
				tableBuilder.withPool(
					LootPool.lootPool()
						.when(LootItemRandomChanceCondition.randomChance(0.10F))
						.add(LootItem.lootTableItem(ModItems.CORN))
				);
			} else if (CHEST_LOOT_TABLES.contains(id)) {
				tableBuilder.withPool(
					LootPool.lootPool()
						.when(LootItemRandomChanceCondition.randomChance(0.45F))
						.add(LootItem.lootTableItem(ModItems.LETTUCE))
				);
				tableBuilder.withPool(
					LootPool.lootPool()
						.when(LootItemRandomChanceCondition.randomChance(0.45F))
						.add(LootItem.lootTableItem(ModItems.CORN))
				);
			}
		});

		LOGGER.info("Bunny Mod For Sister initialized with 53 rabbit breeds, lettuce, corn, bunny hay, and bunny pellets!");
	}
}
