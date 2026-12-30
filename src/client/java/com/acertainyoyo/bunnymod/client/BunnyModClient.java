package com.acertainyoyo.bunnymod.client;

import net.fabricmc.api.ClientModInitializer;

public class BunnyModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// Rabbit models, textures, scale, and render state extensions are wired via RabbitRendererMixin.
		// Cutout chunk rendering for Planted Lettuce is automatically inferred from texture alpha in Minecraft 26.4.1.
	}
}
