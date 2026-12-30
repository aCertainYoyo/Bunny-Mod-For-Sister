package com.acertainyoyo.bunnymod.mixin;

import com.acertainyoyo.bunnymod.entity.TameableBunny;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.minecraft.world.entity.animal.rabbit.Rabbit$RabbitAvoidEntityGoal")
public abstract class RabbitAvoidEntityGoalMixin<T extends LivingEntity> extends AvoidEntityGoal<T> {
	@Shadow
	@Final
	private Rabbit rabbit;

	private RabbitAvoidEntityGoalMixin(Rabbit mob, Class<T> avoidClass, float maxDist, double walkSpeedModifier, double sprintSpeedModifier) {
		super(mob, avoidClass, maxDist, walkSpeedModifier, sprintSpeedModifier);
	}

	@Inject(method = "canUse", at = @At("HEAD"), cancellable = true)
	private void bunnymod$skipFleeWhenTamed(CallbackInfoReturnable<Boolean> cir) {
		TameableBunny bunny = (TameableBunny) this.rabbit;
		if (bunny.bunnymod$isTamed()) {
			if (this.avoidClass == Player.class || bunny.bunnymod$isSitting()) {
				cir.setReturnValue(false);
			}
		}
	}
}
