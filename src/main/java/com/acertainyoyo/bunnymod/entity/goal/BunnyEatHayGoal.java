package com.acertainyoyo.bunnymod.entity.goal;

import com.acertainyoyo.bunnymod.entity.TameableBunny;
import com.acertainyoyo.bunnymod.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.level.LevelReader;

public class BunnyEatHayGoal extends MoveToBlockGoal {
	private final Rabbit rabbit;
	private final TameableBunny bunny;
	private int nibbleCooldown;

	public BunnyEatHayGoal(Rabbit rabbit) {
		super(rabbit, 0.9D, 8);
		this.rabbit = rabbit;
		this.bunny = (TameableBunny) rabbit;
	}

	@Override
	public boolean canUse() {
		if (this.bunny.bunnymod$isTamed() && this.bunny.bunnymod$isSitting()) {
			return false;
		}
		if (this.nibbleCooldown > 0) {
			this.nibbleCooldown--;
			return false;
		}
		boolean hurt = this.rabbit.getHealth() < this.rabbit.getMaxHealth();
		if (!hurt && this.rabbit.getRandom().nextInt(80) != 0) {
			return false;
		}
		return super.canUse();
	}

	@Override
	public boolean canContinueToUse() {
		if (this.bunny.bunnymod$isTamed() && this.bunny.bunnymod$isSitting()) {
			return false;
		}
		return super.canContinueToUse();
	}

	@Override
	public void tick() {
		super.tick();
		this.rabbit.getLookControl().setLookAt(
			this.blockPos.getX() + 0.5D,
			this.blockPos.getY() + 0.25D,
			this.blockPos.getZ() + 0.5D,
			10.0F,
			(float) this.rabbit.getMaxHeadXRot()
		);
		if (this.isReachedTarget()) {
			this.rabbit.playSound(SoundEvents.GENERIC_EAT.value(), 0.7F, this.rabbit.isBaby() ? 1.35F : 1.05F);
			if (!this.rabbit.level().isClientSide()) {
				if (this.rabbit.getHealth() < this.rabbit.getMaxHealth()) {
					this.rabbit.heal(2.0F);
				}
				this.rabbit.level().broadcastEntityEvent(this.rabbit, (byte) 7);
			}
			this.nibbleCooldown = 200 + this.rabbit.getRandom().nextInt(200);
			this.nextStartTick = 120;
		}
	}

	@Override
	protected boolean isValidTarget(LevelReader level, BlockPos pos) {
		return level.getBlockState(pos).is(ModBlocks.BUNNY_HAY);
	}
}
