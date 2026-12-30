package com.acertainyoyo.bunnymod.entity.goal;

import com.acertainyoyo.bunnymod.entity.TameableBunny;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.animal.rabbit.Rabbit;

import java.util.EnumSet;

public class BunnySitGoal extends Goal {
	private final Rabbit rabbit;
	private final TameableBunny bunny;

	public BunnySitGoal(Rabbit rabbit) {
		this.rabbit = rabbit;
		this.bunny = (TameableBunny) rabbit;
		this.setFlags(EnumSet.of(Flag.JUMP, Flag.MOVE));
	}

	@Override
	public boolean canContinueToUse() {
		return this.bunny.bunnymod$isTamed()
			&& this.bunny.bunnymod$isSitting()
			&& !this.rabbit.isInWater()
			&& this.rabbit.onGround();
	}

	@Override
	public boolean canUse() {
		if (!this.bunny.bunnymod$isTamed()) {
			return false;
		}
		if (this.rabbit.isInWater()) {
			return false;
		}
		if (!this.rabbit.onGround()) {
			return false;
		}
		LivingEntity owner = this.bunny.bunnymod$getOwner();
		if (owner == null || this.rabbit.level() != owner.level()) {
			return true;
		}
		if (this.rabbit.distanceToSqr(owner) < 144.0D && owner.getLastHurtByMob() != null) {
			return this.bunny.bunnymod$isSitting();
		}
		return this.bunny.bunnymod$isSitting();
	}

	@Override
	public void start() {
		this.rabbit.getNavigation().stop();
		this.rabbit.setJumping(false);
	}

	@Override
	public void tick() {
		this.rabbit.getNavigation().stop();
		this.rabbit.setJumping(false);
	}
}
