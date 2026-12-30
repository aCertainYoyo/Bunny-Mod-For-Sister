package com.acertainyoyo.bunnymod.client.mixin;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AgeableMobRenderer.class)
public interface AgeableMobRendererAccessor<M extends EntityModel<?>> {
	@Accessor("adultModel")
	@Mutable
	void bunnymod$setAdultModel(M adultModel);

	@Accessor("babyModel")
	@Mutable
	void bunnymod$setBabyModel(M babyModel);
}
