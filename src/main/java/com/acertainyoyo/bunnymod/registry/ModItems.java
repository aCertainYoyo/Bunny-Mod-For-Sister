package com.acertainyoyo.bunnymod.registry;

import com.acertainyoyo.bunnymod.BunnyMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.function.Function;

public final class ModItems {
	public static final FoodProperties LETTUCE_FOOD = new FoodProperties(3, 0.6F, false);
	public static final FoodProperties CORN_FOOD = new FoodProperties(3, 0.6F, false);

	public static final Item LETTUCE = register(
		"lettuce",
		props -> new BlockItem(ModBlocks.LETTUCE_CROP, props),
		new Item.Properties()
			.food(LETTUCE_FOOD)
			.villagerFood(1)
			.compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)
	);

	public static final Item CORN = register(
		"corn",
		props -> new BlockItem(ModBlocks.CORN_CROP, props),
		new Item.Properties()
			.food(CORN_FOOD)
			.villagerFood(1)
			.compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)
	);

	public static final Item BUNNY_HAY = register(
		"bunny_hay",
		props -> new BlockItem(ModBlocks.BUNNY_HAY, props),
		new Item.Properties()
			.compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)
	);

	public static final Item BUNNY_PELLETS = register(
		"bunny_pellets",
		Item::new,
		new Item.Properties()
			.compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)
	);

	private ModItems() {
	}

	private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BunnyMod.MOD_ID, name));
		Item item = factory.apply(properties.setId(key));
		if (item instanceof BlockItem blockItem) {
			blockItem.registerBlocks(Item.BY_BLOCK, item);
		}
		return Registry.register(BuiltInRegistries.ITEM, key, item);
	}

	public static void init() {
	}
}
