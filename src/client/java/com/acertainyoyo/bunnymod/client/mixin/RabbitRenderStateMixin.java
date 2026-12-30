package com.acertainyoyo.bunnymod.client.mixin;

import com.acertainyoyo.bunnymod.client.BunnyRenderStateExt;
import net.minecraft.client.renderer.entity.state.RabbitRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(RabbitRenderState.class)
public class RabbitRenderStateMixin implements BunnyRenderStateExt {
	@Unique
	private int bunnymod$breedId;
	@Unique
	private boolean bunnymod$isOlive;
	@Unique
	private boolean bunnymod$isTamed;
	@Unique
	private boolean bunnymod$isSitting;

	@Override
	public int bunnymod$getBreedId() {
		return this.bunnymod$breedId;
	}

	@Override
	public void bunnymod$setBreedId(int breedId) {
		this.bunnymod$breedId = breedId;
	}

	@Override
	public boolean bunnymod$isOlive() {
		return this.bunnymod$isOlive;
	}

	@Override
	public void bunnymod$setOlive(boolean olive) {
		this.bunnymod$isOlive = olive;
	}

	@Override
	public boolean bunnymod$isTamed() {
		return this.bunnymod$isTamed;
	}

	@Override
	public void bunnymod$setTamed(boolean tamed) {
		this.bunnymod$isTamed = tamed;
	}

	@Override
	public boolean bunnymod$isSitting() {
		return this.bunnymod$isSitting;
	}

	@Override
	public void bunnymod$setSitting(boolean sitting) {
		this.bunnymod$isSitting = sitting;
	}
}
