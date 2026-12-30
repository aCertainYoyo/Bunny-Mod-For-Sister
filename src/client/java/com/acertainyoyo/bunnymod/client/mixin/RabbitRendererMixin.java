package com.acertainyoyo.bunnymod.client.mixin;

import com.acertainyoyo.bunnymod.breed.RabbitBreed;
import com.acertainyoyo.bunnymod.client.BunnyRenderStateExt;
import com.acertainyoyo.bunnymod.client.model.BreedAdultRabbitModel;
import com.acertainyoyo.bunnymod.client.model.BreedBabyRabbitModel;
import com.acertainyoyo.bunnymod.entity.TameableBunny;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.animal.rabbit.RabbitModel;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RabbitRenderer;
import net.minecraft.client.renderer.entity.state.RabbitRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RabbitRenderer.class)
public abstract class RabbitRendererMixin extends AgeableMobRenderer<Rabbit, RabbitRenderState, RabbitModel> {
	private RabbitRendererMixin(EntityRendererProvider.Context context, RabbitModel adultModel, RabbitModel babyModel, float shadowRadius) {
		super(context, adultModel, babyModel, shadowRadius);
	}

	@SuppressWarnings("unchecked")
	@Inject(method = "<init>", at = @At("TAIL"))
	private void bunnymod$installBreedModels(EntityRendererProvider.Context context, CallbackInfo ci) {
		RabbitModel breedAdult = new BreedAdultRabbitModel(BreedAdultRabbitModel.createBreedBodyLayer().bakeRoot());
		RabbitModel breedBaby = new BreedBabyRabbitModel(BreedBabyRabbitModel.createBreedBodyLayer().bakeRoot());
		this.model = breedAdult;
		AgeableMobRendererAccessor<RabbitModel> accessor = (AgeableMobRendererAccessor<RabbitModel>) this;
		accessor.bunnymod$setAdultModel(breedAdult);
		accessor.bunnymod$setBabyModel(breedBaby);
	}

	@Inject(
		method = "extractRenderState(Lnet/minecraft/world/entity/animal/rabbit/Rabbit;Lnet/minecraft/client/renderer/entity/state/RabbitRenderState;F)V",
		at = @At("TAIL")
	)
	private void bunnymod$extractBreedState(Rabbit rabbit, RabbitRenderState state, float partialTick, CallbackInfo ci) {
		TameableBunny bunny = (TameableBunny) rabbit;
		BunnyRenderStateExt ext = (BunnyRenderStateExt) state;
		boolean isOlive = RabbitBreed.isOliveName(rabbit.getCustomName());
		ext.bunnymod$setOlive(isOlive);
		ext.bunnymod$setBreedId(isOlive ? RabbitBreed.HOLLAND_LOP.getId() : bunny.bunnymod$getBreedId());
		ext.bunnymod$setTamed(bunny.bunnymod$isTamed());
		ext.bunnymod$setSitting(bunny.bunnymod$isSitting());
		if (bunny.bunnymod$isTamed() && bunny.bunnymod$isSitting()) {
			state.jumpCompletion = 0.0F;
			state.hopAnimationState.stop();
		}
	}

	@Inject(
		method = "getTextureLocation(Lnet/minecraft/client/renderer/entity/state/RabbitRenderState;)Lnet/minecraft/resources/Identifier;",
		at = @At("HEAD"),
		cancellable = true
	)
	private void bunnymod$getBreedTextureLocation(RabbitRenderState state, CallbackInfoReturnable<Identifier> cir) {
		BunnyRenderStateExt ext = (BunnyRenderStateExt) state;
		if (ext.bunnymod$isOlive()) {
			cir.setReturnValue(state.isBaby ? RabbitBreed.HOLLAND_LOP.getBabyTexture() : RabbitBreed.HOLLAND_LOP.getAdultTexture());
			return;
		}
		if (state.isToast) {
			return;
		}
		RabbitBreed breed = ext.bunnymod$getEffectiveBreed();
		if (breed != null) {
			cir.setReturnValue(state.isBaby ? breed.getBabyTexture() : breed.getAdultTexture());
		}
	}

	@Override
	protected void scale(RabbitRenderState state, PoseStack poseStack) {
		super.scale(state, poseStack);
		BunnyRenderStateExt ext = (BunnyRenderStateExt) state;
		RabbitBreed breed = ext.bunnymod$getEffectiveBreed();
		if (breed != null && !state.isToast) {
			float s = breed.getScale();
			poseStack.scale(s, s, s);
		}
	}
}
