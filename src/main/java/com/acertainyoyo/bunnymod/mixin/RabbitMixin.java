package com.acertainyoyo.bunnymod.mixin;

import com.acertainyoyo.bunnymod.breed.RabbitBreed;
import com.acertainyoyo.bunnymod.entity.TameableBunny;
import com.acertainyoyo.bunnymod.entity.goal.BunnyEatHayGoal;
import com.acertainyoyo.bunnymod.entity.goal.BunnyFollowOwnerGoal;
import com.acertainyoyo.bunnymod.entity.goal.BunnySitGoal;
import com.acertainyoyo.bunnymod.registry.ModItems;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;
import java.util.UUID;

@Mixin(Rabbit.class)
public abstract class RabbitMixin extends Animal implements TameableBunny {
	@Unique
	private static final double TAMED_MAX_HEALTH = 14.0D;

	@Unique
	private static final EntityDataAccessor<Integer> DATA_BUNNY_BREED_ID = SynchedEntityData.defineId(Rabbit.class, EntityDataSerializers.INT);
	@Unique
	private static final EntityDataAccessor<Boolean> DATA_BUNNY_TAMED = SynchedEntityData.defineId(Rabbit.class, EntityDataSerializers.BOOLEAN);
	@Unique
	private static final EntityDataAccessor<Boolean> DATA_BUNNY_SITTING = SynchedEntityData.defineId(Rabbit.class, EntityDataSerializers.BOOLEAN);
	@Unique
	private static final EntityDataAccessor<Optional<EntityReference<LivingEntity>>> DATA_BUNNY_OWNER = SynchedEntityData.defineId(
		Rabbit.class,
		EntityDataSerializers.OPTIONAL_LIVING_ENTITY_REFERENCE
	);

	@Shadow
	public abstract Rabbit.Variant getVariant();

	protected RabbitMixin(EntityType<? extends Animal> entityType, Level level) {
		super(entityType, level);
	}

	@Inject(method = "defineSynchedData", at = @At("TAIL"))
	private void bunnymod$defineSynchedData(SynchedEntityData.Builder builder, CallbackInfo ci) {
		builder.define(DATA_BUNNY_BREED_ID, 0);
		builder.define(DATA_BUNNY_TAMED, false);
		builder.define(DATA_BUNNY_SITTING, false);
		builder.define(DATA_BUNNY_OWNER, Optional.empty());
	}

	@Inject(method = "registerGoals", at = @At("TAIL"))
	private void bunnymod$registerTamedGoals(CallbackInfo ci) {
		Rabbit self = (Rabbit) (Object) this;
		this.goalSelector.addGoal(1, new BunnySitGoal(self));
		this.goalSelector.addGoal(3, new BunnyFollowOwnerGoal(self, 1.45D, 4.5F, 2.0F));
		this.goalSelector.addGoal(5, new BunnyEatHayGoal(self));
	}

	@Inject(method = "finalizeSpawn", at = @At("TAIL"))
	private void bunnymod$assignNaturalBreed(
		ServerLevelAccessor level,
		DifficultyInstance difficulty,
		EntitySpawnReason spawnReason,
		@Nullable SpawnGroupData spawnGroupData,
		CallbackInfoReturnable<SpawnGroupData> cir
	) {
		if (RabbitBreed.isOliveName(this.getCustomName())) {
			this.bunnymod$setBreedId(RabbitBreed.HOLLAND_LOP.getId());
			return;
		}
		if (this.getVariant() != Rabbit.Variant.EVIL && this.bunnymod$getBreedId() == 0) {
			RabbitBreed breed = RabbitBreed.pickNaturalBreed(level, this.blockPosition(), this.getRandom());
			this.bunnymod$setBreedId(breed.getId());
		}
	}

	@Inject(method = "getBreedOffspring(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/AgeableMob;)Lnet/minecraft/world/entity/animal/rabbit/Rabbit;", at = @At("RETURN"))
	private void bunnymod$inheritBreedOnOffspring(ServerLevel level, AgeableMob otherParent, CallbackInfoReturnable<Rabbit> cir) {
		Rabbit baby = cir.getReturnValue();
		if (baby != null) {
			int myBreed = this.bunnymod$getBreedId();
			int otherBreed = (otherParent instanceof TameableBunny otherBunny) ? otherBunny.bunnymod$getBreedId() : 0;
			RabbitBreed chosen = RabbitBreed.pickOffspringBreed(myBreed, otherBreed, this.getRandom());
			((TameableBunny) baby).bunnymod$setBreedId(chosen.getId());
		}
	}

	@Inject(method = "customServerAiStep", at = @At("HEAD"))
	private void bunnymod$enforceOliveBreedAndSit(ServerLevel level, CallbackInfo ci) {
		if (RabbitBreed.isOliveName(this.getCustomName()) && this.bunnymod$getBreedId() != RabbitBreed.HOLLAND_LOP.getId()) {
			this.bunnymod$setBreedId(RabbitBreed.HOLLAND_LOP.getId());
		}
		if (this.bunnymod$isTamed() && this.bunnymod$isSitting() && !this.isInWater()) {
			this.getNavigation().stop();
			this.setJumping(false);
		}
	}

	@Override
	public void setCustomName(@Nullable Component name) {
		super.setCustomName(name);
		if (RabbitBreed.isOliveName(name)) {
			this.bunnymod$setBreedId(RabbitBreed.HOLLAND_LOP.getId());
		}
	}

	@Override
	public InteractionResult mobInteract(Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);

		// 1. Taming adult OR baby bunnies with Lettuce (33% chance) or Bunny Pellets (50% chance)!
		boolean isTameFood = stack.is(ModItems.LETTUCE) || stack.is(ModItems.BUNNY_PELLETS);
		if (!this.bunnymod$isTamed() && isTameFood && this.getVariant() != Rabbit.Variant.EVIL) {
			if (!player.getAbilities().instabuild) {
				stack.shrink(1);
			}
			this.playSound(SoundEvents.GENERIC_EAT.value(), 0.9F, this.isBaby() ? 1.35F : 1.05F);
			if (!this.level().isClientSide()) {
				int chance = stack.is(ModItems.BUNNY_PELLETS) ? 2 : 3;
				if (this.random.nextInt(chance) == 0) {
					this.bunnymod$tame(player);
					this.getNavigation().stop();
					this.setTarget(null);
					this.level().broadcastEntityEvent(this, (byte) 7);
					if (player instanceof ServerPlayer serverPlayer) {
						CriteriaTriggers.TAME_ANIMAL.trigger(serverPlayer, this);
					}
					Component breedName = this.bunnymod$getDisplayBreedName();
					String msgKey = this.isBaby() ? "bunnymod.message.tamed_baby" : "bunnymod.message.tamed";
					player.sendOverlayMessage(Component.translatable(msgKey, breedName));
				} else {
					this.level().broadcastEntityEvent(this, (byte) 6);
				}
			}
			return InteractionResult.SUCCESS;
		}

		// 2. Interacting with an already-tamed adult or baby bunny
		if (this.bunnymod$isTamed()) {
			// Feeding Bunny Pellets gives super-healing (+8 HP), happy Regeneration & Speed zoomies, and breeds/grows!
			if (stack.is(ModItems.BUNNY_PELLETS)) {
				boolean hurt = this.getHealth() < this.getMaxHealth();
				boolean canBreed = !this.isBaby() && this.getAge() == 0 && this.canFallInLove();
				if (hurt || this.isBaby() || canBreed || !this.hasEffect(MobEffects.SPEED)) {
					if (!player.getAbilities().instabuild) {
						stack.shrink(1);
					}
					this.playSound(SoundEvents.GENERIC_EAT.value(), 0.9F, this.isBaby() ? 1.35F : 1.05F);
					if (!this.level().isClientSide()) {
						this.heal(8.0F);
						this.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 0));
						this.addEffect(new MobEffectInstance(MobEffects.SPEED, 300, 0));
						if (this.isBaby() && !this.isAgeLocked()) {
							this.ageUp(AgeableMob.getSpeedUpSecondsWhenFeeding(-this.getAge()) * 2, true);
						} else if (canBreed) {
							this.setInLove(player);
						}
						this.level().broadcastEntityEvent(this, (byte) 7);
						Component label = this.hasCustomName() ? this.getDisplayName() : this.bunnymod$getDisplayBreedName();
						player.sendOverlayMessage(Component.translatable("bunnymod.message.pellets_happy", label));
					}
					return InteractionResult.SUCCESS;
				}
			}

			// Feeding Lettuce or Bunny Hay heals damaged tamed bunnies (adults & babies!) first
			if ((stack.is(ModItems.LETTUCE) || stack.is(ModItems.BUNNY_HAY)) && this.getHealth() < this.getMaxHealth()) {
				if (!player.getAbilities().instabuild) {
					stack.shrink(1);
				}
				this.playSound(SoundEvents.GENERIC_EAT.value(), 0.9F, this.isBaby() ? 1.35F : 1.05F);
				if (!this.level().isClientSide()) {
					this.heal(4.0F);
					this.level().broadcastEntityEvent(this, (byte) 7);
				}
				return InteractionResult.SUCCESS;
			}

			// Let vanilla handle breeding / baby growth / name tags / leads / golden dandelions when holding those items
			if (this.isFood(stack) || stack.is(Items.NAME_TAG) || stack.is(Items.LEAD) || AgeableMob.canUseGoldenDandelion(stack, this.isBaby(), this.ageLockParticleTimer, this)) {
				return super.mobInteract(player, hand);
			}

			// Owner right-clicking without food/special tools toggles sit/follow (for both adult and baby tamed bunnies!)
			if (this.bunnymod$isOwnedBy(player)) {
				if (!this.level().isClientSide()) {
					boolean nextSit = !this.bunnymod$isSitting();
					this.bunnymod$setSitting(nextSit);
					this.jumping = false;
					this.getNavigation().stop();
					this.playSound(SoundEvents.RABBIT_AMBIENT, 0.8F, this.isBaby() ? 1.4F : 1.1F);
					Component label = this.hasCustomName() ? this.getDisplayName() : this.bunnymod$getDisplayBreedName();
					player.sendOverlayMessage(
						Component.translatable(nextSit ? "bunnymod.message.sitting" : "bunnymod.message.following", label)
					);
				}
				return InteractionResult.SUCCESS;
			}
		}

		return super.mobInteract(player, hand);
	}

	@Inject(method = "handleEntityEvent", at = @At("HEAD"), cancellable = true)
	private void bunnymod$handleTameParticles(byte id, CallbackInfo ci) {
		if (id == 7 || id == 6) {
			ParticleOptions particle = (id == 7) ? ParticleTypes.HEART : ParticleTypes.SMOKE;
			for (int i = 0; i < 7; i++) {
				double vx = this.random.nextGaussian() * 0.02D;
				double vy = this.random.nextGaussian() * 0.02D;
				double vz = this.random.nextGaussian() * 0.02D;
				this.level().addParticle(particle, this.getRandomX(1.0D), this.getRandomY() + 0.5D, this.getRandomZ(1.0D), vx, vy, vz);
			}
			ci.cancel();
		}
	}

	@Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
	private void bunnymod$saveBunnyData(ValueOutput output, CallbackInfo ci) {
		output.putInt("BunnyBreed", this.bunnymod$getBreedId());
		output.putBoolean("BunnyTamed", this.bunnymod$isTamed());
		output.putBoolean("BunnySitting", this.bunnymod$isSitting());
		EntityReference<LivingEntity> ownerRef = this.entityData.get(DATA_BUNNY_OWNER).orElse(null);
		EntityReference.store(ownerRef, output, "BunnyOwner");
	}

	@Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
	private void bunnymod$loadBunnyData(ValueInput input, CallbackInfo ci) {
		int breedId = input.getIntOr("BunnyBreed", 0);
		if (RabbitBreed.isOliveName(this.getCustomName())) {
			breedId = RabbitBreed.HOLLAND_LOP.getId();
		}
		this.bunnymod$setBreedId(breedId);

		boolean tamed = input.getBooleanOr("BunnyTamed", false);
		EntityReference<LivingEntity> ownerRef = EntityReference.readWithOldOwnerConversion(input, "BunnyOwner", this.level());
		if (ownerRef != null) {
			this.entityData.set(DATA_BUNNY_OWNER, Optional.of(ownerRef));
			tamed = true;
		} else {
			this.entityData.set(DATA_BUNNY_OWNER, Optional.empty());
		}
		this.bunnymod$setTamed(tamed);
		this.bunnymod$setSitting(input.getBooleanOr("BunnySitting", false));
	}

	@Unique
	private Component bunnymod$getDisplayBreedName() {
		if (RabbitBreed.isOliveName(this.getCustomName())) {
			return RabbitBreed.HOLLAND_LOP.getTranslatedName();
		}
		RabbitBreed breed = RabbitBreed.byId(this.bunnymod$getBreedId());
		return breed != null ? breed.getTranslatedName() : Component.translatable("bunnymod.breed.vanilla");
	}

	@Unique
	private void bunnymod$applyTamedHealthBoost(boolean healToFull) {
		AttributeInstance maxHealth = this.getAttribute(Attributes.MAX_HEALTH);
		if (maxHealth != null) {
			if (this.bunnymod$isTamed()) {
				maxHealth.setBaseValue(TAMED_MAX_HEALTH);
				if (healToFull) {
					this.setHealth((float) TAMED_MAX_HEALTH);
				}
			}
		}
	}

	@Override
	public int bunnymod$getBreedId() {
		return this.entityData.get(DATA_BUNNY_BREED_ID);
	}

	@Override
	public void bunnymod$setBreedId(int breedId) {
		this.entityData.set(DATA_BUNNY_BREED_ID, Math.max(0, Math.min(RabbitBreed.totalBreeds(), breedId)));
	}

	@Override
	public boolean bunnymod$isTamed() {
		return this.entityData.get(DATA_BUNNY_TAMED);
	}

	@Override
	public void bunnymod$setTamed(boolean tamed) {
		this.entityData.set(DATA_BUNNY_TAMED, tamed);
		this.bunnymod$applyTamedHealthBoost(false);
	}

	@Override
	public boolean bunnymod$isSitting() {
		return this.entityData.get(DATA_BUNNY_SITTING);
	}

	@Override
	public void bunnymod$setSitting(boolean sitting) {
		this.entityData.set(DATA_BUNNY_SITTING, sitting);
	}

	@Override
	@Nullable
	public UUID bunnymod$getOwnerUUID() {
		return this.entityData.get(DATA_BUNNY_OWNER).map(EntityReference::getUUID).orElse(null);
	}

	@Override
	@Nullable
	public LivingEntity bunnymod$getOwner() {
		EntityReference<LivingEntity> ref = this.entityData.get(DATA_BUNNY_OWNER).orElse(null);
		return EntityReference.getLivingEntity(ref, this.level());
	}

	@Override
	public void bunnymod$setOwner(@Nullable LivingEntity owner) {
		this.entityData.set(DATA_BUNNY_OWNER, Optional.ofNullable(owner).map(EntityReference::of));
	}

	@Override
	public boolean bunnymod$isOwnedBy(LivingEntity entity) {
		UUID ownerUuid = this.bunnymod$getOwnerUUID();
		return ownerUuid != null && ownerUuid.equals(entity.getUUID());
	}

	@Override
	public void bunnymod$tame(Player player) {
		this.bunnymod$setOwner(player);
		this.entityData.set(DATA_BUNNY_TAMED, true);
		this.bunnymod$setSitting(false);
		this.bunnymod$applyTamedHealthBoost(true);
	}
}
