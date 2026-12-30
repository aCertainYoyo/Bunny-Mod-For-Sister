package com.acertainyoyo.bunnymod.entity;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public interface TameableBunny {
	int bunnymod$getBreedId();

	void bunnymod$setBreedId(int breedId);

	boolean bunnymod$isTamed();

	void bunnymod$setTamed(boolean tamed);

	boolean bunnymod$isSitting();

	void bunnymod$setSitting(boolean sitting);

	@Nullable
	UUID bunnymod$getOwnerUUID();

	@Nullable
	LivingEntity bunnymod$getOwner();

	void bunnymod$setOwner(@Nullable LivingEntity owner);

	boolean bunnymod$isOwnedBy(LivingEntity entity);

	void bunnymod$tame(Player player);
}
