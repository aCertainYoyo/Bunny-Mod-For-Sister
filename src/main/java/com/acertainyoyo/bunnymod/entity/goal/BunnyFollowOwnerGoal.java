package com.acertainyoyo.bunnymod.entity.goal;

import com.acertainyoyo.bunnymod.entity.TameableBunny;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class BunnyFollowOwnerGoal extends Goal {
	private final Rabbit rabbit;
	private final TameableBunny bunny;
	private final PathNavigation navigation;
	private final double speedModifier;
	private final float startDistance;
	private final float stopDistance;
	@Nullable
	private LivingEntity owner;
	private int timeToRecalcPath;
	private float oldWaterCost;

	public BunnyFollowOwnerGoal(Rabbit rabbit, double speedModifier, float startDistance, float stopDistance) {
		this.rabbit = rabbit;
		this.bunny = (TameableBunny) rabbit;
		this.navigation = rabbit.getNavigation();
		this.speedModifier = speedModifier;
		this.startDistance = startDistance;
		this.stopDistance = stopDistance;
		this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
	}

	@Override
	public boolean canUse() {
		if (!this.bunny.bunnymod$isTamed() || this.bunny.bunnymod$isSitting()) {
			return false;
		}
		if (this.rabbit.isLeashed() || this.rabbit.isPassenger()) {
			return false;
		}
		LivingEntity candidate = this.bunny.bunnymod$getOwner();
		if (candidate == null || candidate.isSpectator() || candidate.level() != this.rabbit.level()) {
			return false;
		}
		if (this.rabbit.distanceToSqr(candidate) < (double) (this.startDistance * this.startDistance)) {
			return false;
		}
		this.owner = candidate;
		return true;
	}

	@Override
	public boolean canContinueToUse() {
		if (this.navigation.isDone() || this.bunny.bunnymod$isSitting() || this.rabbit.isLeashed() || this.rabbit.isPassenger()) {
			return false;
		}
		return this.owner != null
			&& !this.owner.isSpectator()
			&& this.owner.level() == this.rabbit.level()
			&& this.rabbit.distanceToSqr(this.owner) > (double) (this.stopDistance * this.stopDistance);
	}

	@Override
	public void start() {
		this.timeToRecalcPath = 0;
		this.oldWaterCost = this.rabbit.getPathfindingMalus(PathType.WATER);
		this.rabbit.setPathfindingMalus(PathType.WATER, 0.0F);
	}

	@Override
	public void stop() {
		this.owner = null;
		this.navigation.stop();
		this.rabbit.setPathfindingMalus(PathType.WATER, this.oldWaterCost);
	}

	@Override
	public void tick() {
		if (this.owner == null) {
			return;
		}
		this.rabbit.getLookControl().setLookAt(this.owner, 10.0F, (float) this.rabbit.getMaxHeadXRot());
		if (--this.timeToRecalcPath <= 0) {
			this.timeToRecalcPath = this.adjustedTickDelay(10);
			if (this.rabbit.distanceToSqr(this.owner) >= 196.0D) {
				this.teleportToOwner();
			} else {
				this.navigation.moveTo(this.owner, this.speedModifier);
				this.rabbit.setSpeedModifier(this.speedModifier);
			}
		}
	}

	private void teleportToOwner() {
		if (this.owner == null) {
			return;
		}
		BlockPos ownerPos = this.owner.blockPosition();
		for (int attempt = 0; attempt < 10; attempt++) {
			int dx = this.rabbit.getRandom().nextIntBetweenInclusive(-3, 3);
			int dy = this.rabbit.getRandom().nextIntBetweenInclusive(-1, 1);
			int dz = this.rabbit.getRandom().nextIntBetweenInclusive(-3, 3);
			if (Math.abs(dx) < 2 && Math.abs(dz) < 2) {
				continue;
			}
			BlockPos target = ownerPos.offset(dx, dy, dz);
			if (this.canTeleportTo(target)) {
				this.rabbit.snapTo(target.getX() + 0.5D, target.getY(), target.getZ() + 0.5D, this.rabbit.getYRot(), this.rabbit.getXRot());
				this.navigation.stop();
				return;
			}
		}
	}

	private boolean canTeleportTo(BlockPos pos) {
		PathType pathType = WalkNodeEvaluator.getPathTypeStatic(this.rabbit, pos);
		if (pathType != PathType.WALKABLE) {
			return false;
		}
		BlockState below = this.rabbit.level().getBlockState(pos.below());
		if (below.getBlock() instanceof LeavesBlock) {
			return false;
		}
		BlockPos delta = pos.subtract(this.rabbit.blockPosition());
		return this.rabbit.level().noCollision(this.rabbit, this.rabbit.getBoundingBox().move(delta));
	}
}
