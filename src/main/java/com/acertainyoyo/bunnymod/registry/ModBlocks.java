package com.acertainyoyo.bunnymod.registry;

import com.acertainyoyo.bunnymod.BunnyMod;
import com.acertainyoyo.bunnymod.block.BunnyHayBlock;
import com.acertainyoyo.bunnymod.block.CornCropBlock;
import com.acertainyoyo.bunnymod.block.LettuceCropBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Function;

public final class ModBlocks {
	public static final Block LETTUCE_CROP = register(
		"lettuce_crop",
		LettuceCropBlock::new,
		BlockBehaviour.Properties.of()
			.mapColor(MapColor.PLANT)
			.noCollision()
			.randomTicks()
			.instabreak()
			.sound(BlockSoundSets.CROP)
			.pushReaction(PushReaction.POPPED)
	);

	public static final Block CORN_CROP = register(
		"corn_crop",
		CornCropBlock::new,
		BlockBehaviour.Properties.of()
			.mapColor(MapColor.PLANT)
			.noCollision()
			.randomTicks()
			.instabreak()
			.sound(BlockSoundSets.CROP)
			.pushReaction(PushReaction.POPPED)
	);

	public static final Block BUNNY_HAY = register(
		"bunny_hay",
		BunnyHayBlock::new,
		BlockBehaviour.Properties.of()
			.mapColor(MapColor.COLOR_YELLOW)
			.strength(0.3F)
			.noOcclusion()
			.sound(BlockSoundSets.GRASS)
			.pushReaction(PushReaction.POPPED)
	);

	private ModBlocks() {
	}

	private static Block register(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties) {
		ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BunnyMod.MOD_ID, name));
		Block block = factory.apply(properties.setId(key));
		return Registry.register(BuiltInRegistries.BLOCK, key, block);
	}

	public static void init() {
	}
}
