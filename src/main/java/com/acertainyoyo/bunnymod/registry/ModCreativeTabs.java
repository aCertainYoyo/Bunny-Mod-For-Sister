package com.acertainyoyo.bunnymod.registry;

import com.acertainyoyo.bunnymod.BunnyMod;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public final class ModCreativeTabs {
	public static final ResourceKey<CreativeModeTab> BUNNY_MOD_TAB_KEY = ResourceKey.create(
		Registries.CREATIVE_MODE_TAB,
		Identifier.fromNamespaceAndPath(BunnyMod.MOD_ID, "bunny_mod")
	);

	public static final CreativeModeTab BUNNY_MOD_TAB = Registry.register(
		BuiltInRegistries.CREATIVE_MODE_TAB,
		BUNNY_MOD_TAB_KEY,
		FabricCreativeModeTab.builder()
			.title(Component.translatable("itemGroup.bunnymod.bunny_mod"))
			.icon(() -> new ItemStack(ModItems.LETTUCE))
			.displayItems((params, output) -> {
				output.accept(ModItems.LETTUCE);
				output.accept(ModItems.CORN);
				output.accept(ModItems.BUNNY_HAY);
				output.accept(ModItems.BUNNY_PELLETS);
			})
			.build()
	);

	private ModCreativeTabs() {
	}

	public static void init() {
	}
}
