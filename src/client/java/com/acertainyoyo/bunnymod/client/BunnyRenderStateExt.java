package com.acertainyoyo.bunnymod.client;

import com.acertainyoyo.bunnymod.breed.RabbitBreed;
import org.jetbrains.annotations.Nullable;

public interface BunnyRenderStateExt {
	int bunnymod$getBreedId();

	void bunnymod$setBreedId(int breedId);

	boolean bunnymod$isOlive();

	void bunnymod$setOlive(boolean olive);

	boolean bunnymod$isTamed();

	void bunnymod$setTamed(boolean tamed);

	boolean bunnymod$isSitting();

	void bunnymod$setSitting(boolean sitting);

	@Nullable
	default RabbitBreed bunnymod$getEffectiveBreed() {
		if (this.bunnymod$isOlive()) {
			return RabbitBreed.HOLLAND_LOP;
		}
		return RabbitBreed.byId(this.bunnymod$getBreedId());
	}
}
