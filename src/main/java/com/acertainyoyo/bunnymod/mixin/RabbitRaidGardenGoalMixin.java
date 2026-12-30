package com.acertainyoyo.bunnymod.mixin;

import com.acertainyoyo.bunnymod.entity.TameableBunny;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.minecraft.world.entity.animal.rabbit.Rabbit$RaidGardenGoal")
public abstract class RabbitRaidGardenGoalMixin {
	@Shadow
	@Final
	private Rabbit rabbit;

	@Inject(method = "canUse", at = @At("HEAD"), cancellable = true)
	private void bunnymod$skipRaidWhenTamed(CallbackInfoReturnable<Boolean> cir) {
		if (((TameableBunny) this.rabbit).bunnymod$isTamed()) {
			cir.setReturnValue(false);
		}
	}
}
