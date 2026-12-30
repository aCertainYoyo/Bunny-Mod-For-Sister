package com.acertainyoyo.bunnymod.client.model;

import com.acertainyoyo.bunnymod.breed.RabbitBreed;
import com.acertainyoyo.bunnymod.client.BunnyRenderStateExt;
import net.minecraft.client.model.animal.rabbit.BabyRabbitModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.RabbitRenderState;
import net.minecraft.util.Mth;

public class BreedBabyRabbitModel extends BabyRabbitModel {
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart leftEar;
	private final ModelPart rightEar;
	private final ModelPart leftLopEar;
	private final ModelPart rightLopEar;
	private final ModelPart mane;
	private final ModelPart collar;
	private final ModelPart frontLegs;

	public BreedBabyRabbitModel(ModelPart root) {
		super(root);
		this.body = root.getChild("body");
		this.head = this.body.getChild("head");
		this.leftEar = this.head.getChild("left_ear");
		this.rightEar = this.head.getChild("right_ear");
		this.leftLopEar = this.head.getChild("left_lop_ear");
		this.rightLopEar = this.head.getChild("right_lop_ear");
		this.mane = this.head.getChild("mane");
		this.collar = this.body.getChild("collar");
		this.frontLegs = this.body.getChild("frontlegs");
	}

	public static LayerDefinition createBreedBodyLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();

		PartDefinition body = root.addOrReplaceChild(
			"body",
			CubeListBuilder.create(),
			PartPose.offset(0.0F, 23.0F, 1.6F)
		);

		body.addOrReplaceChild(
			"body_r1",
			CubeListBuilder.create().texOffs(0, 8).addBox(-2.0F, -2.0F, -3.0F, 4.0F, 3.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -2.0F, -1.6F, -0.5236F, 0.0F, 0.0F)
		);

		PartDefinition tail = body.addOrReplaceChild(
			"tail",
			CubeListBuilder.create(),
			PartPose.offset(0.0F, -2.2F, 2.0F)
		);

		tail.addOrReplaceChild(
			"tail_r1",
			CubeListBuilder.create().texOffs(0, 21).addBox(-1.4F, -2.0268F, -1.0177F, 3.0F, 3.0F, 3.0F),
			PartPose.offsetAndRotation(-0.1F, 0.0F, 0.0F, -0.5236F, 0.0F, 0.0F)
		);

		PartDefinition head = body.addOrReplaceChild(
			"head",
			CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -3.0F, -3.0F, 5.0F, 4.0F, 4.0F),
			PartPose.offset(0.0F, -5.0F, -2.6F)
		);

		head.addOrReplaceChild(
			"right_ear",
			CubeListBuilder.create().texOffs(18, 0).addBox(-1.0F, -3.5F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offset(-1.5F, -3.5F, -0.5F)
		);

		head.addOrReplaceChild(
			"left_ear",
			CubeListBuilder.create().texOffs(24, 0).addBox(-1.0F, -3.5F, -0.5F, 2.0F, 4.0F, 1.0F),
			PartPose.offset(1.5F, -3.5F, -0.5F)
		);

		// Cute baby floppy lop ears!
		head.addOrReplaceChild(
			"right_lop_ear",
			CubeListBuilder.create().texOffs(24, 8).addBox(-1.1F, -0.4F, -1.0F, 1.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(-2.3F, -2.1F, -1.0F, 0.06F, 0.0F, 0.18F)
		);
		head.addOrReplaceChild(
			"left_lop_ear",
			CubeListBuilder.create().texOffs(24, 15).addBox(0.1F, -0.4F, -1.0F, 1.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(2.3F, -2.1F, -1.0F, 0.06F, 0.0F, -0.18F)
		);

		// Cute baby Lionhead / Angora fluff ruff
		head.addOrReplaceChild(
			"mane",
			CubeListBuilder.create().texOffs(14, 22).addBox(-3.0F, -3.3F, -1.5F, 6.0F, 5.0F, 3.0F, new CubeDeformation(0.15F)),
			PartPose.offset(0.0F, 0.2F, -0.2F)
		);

		// Cute baby tamed lettuce-green collar with tiny golden bell!
		body.addOrReplaceChild(
			"collar",
			CubeListBuilder.create().texOffs(0, 27).addBox(-2.5F, -0.5F, -1.5F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.12F)),
			PartPose.offset(0.0F, -3.8F, -2.6F)
		);

		PartDefinition frontLegs = body.addOrReplaceChild(
			"frontlegs",
			CubeListBuilder.create(),
			PartPose.offset(0.0F, -2.5F, -2.6F)
		);

		PartDefinition leftFrontLeg = frontLegs.addOrReplaceChild(
			"left_front_leg",
			CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.0F, 1.0F, -0.5F, 0.3927F, 0.0F, 0.0F)
		);
		leftFrontLeg.addOrReplaceChild(
			"left_front_leg_r1",
			CubeListBuilder.create().texOffs(18, 8).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, -0.3927F, 0.0F, 0.0F)
		);

		PartDefinition rightFrontLeg = frontLegs.addOrReplaceChild(
			"right_front_leg",
			CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.0F, 1.0F, -0.5F, 0.3927F, 0.0F, 0.0F)
		);
		rightFrontLeg.addOrReplaceChild(
			"right_front_leg_r1",
			CubeListBuilder.create().texOffs(14, 8).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F),
			PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, -0.3927F, 0.0F, 0.0F)
		);

		PartDefinition backLegs = root.addOrReplaceChild(
			"backlegs",
			CubeListBuilder.create(),
			PartPose.offset(0.0F, 23.0F, 2.0F)
		);

		PartDefinition leftHindLeg = backLegs.addOrReplaceChild(
			"left_hind_leg",
			CubeListBuilder.create(),
			PartPose.offsetAndRotation(1.5F, 0.5F, 0.5F, 0.0F, 3.1416F, 0.0F)
		);
		leftHindLeg.addOrReplaceChild(
			"left_haunch",
			CubeListBuilder.create().texOffs(10, 17).addBox(-2.0F, -0.5F, 0.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(1.0F, 0.0F, 0.5F, 0.0F, -0.7854F, 0.0F)
		);

		PartDefinition rightHindLeg = backLegs.addOrReplaceChild(
			"right_hind_leg",
			CubeListBuilder.create(),
			PartPose.offsetAndRotation(-1.5F, 0.5F, 0.5F, 0.0F, 3.1416F, 0.0F)
		);
		rightHindLeg.addOrReplaceChild(
			"right_haunch",
			CubeListBuilder.create().texOffs(0, 17).addBox(-2.0F, -0.5F, 0.0F, 2.0F, 1.0F, 3.0F),
			PartPose.offsetAndRotation(0.5F, 0.0F, -0.9F, 0.0F, 0.7854F, 0.0F)
		);

		return LayerDefinition.create(mesh, 32, 32);
	}

	@Override
	public void setupAnim(RabbitRenderState state) {
		super.setupAnim(state);

		BunnyRenderStateExt ext = (BunnyRenderStateExt) state;
		RabbitBreed breed = ext.bunnymod$getEffectiveBreed();
		RabbitBreed.EarType earType = (breed != null && !state.isToast) ? breed.getEarType() : RabbitBreed.EarType.STANDARD;
		if (ext.bunnymod$isOlive()) {
			earType = RabbitBreed.EarType.LOP;
		}

		boolean isLop = earType == RabbitBreed.EarType.LOP || earType == RabbitBreed.EarType.LONG_LOP;
		this.leftEar.visible = !isLop;
		this.rightEar.visible = !isLop;
		this.leftLopEar.visible = isLop;
		this.rightLopEar.visible = isLop;

		if (earType == RabbitBreed.EarType.DWARF) {
			this.leftEar.yScale = 0.65F;
			this.rightEar.yScale = 0.65F;
		} else if (earType == RabbitBreed.EarType.TALL) {
			this.leftEar.yScale = 1.25F;
			this.rightEar.yScale = 1.25F;
		} else {
			this.leftEar.yScale = 1.0F;
			this.rightEar.yScale = 1.0F;
		}

		if (isLop) {
			float flap = Mth.sin(state.jumpCompletion * (float) Math.PI) * 0.20F;
			float longScale = (earType == RabbitBreed.EarType.LONG_LOP) ? 1.32F : 1.0F;
			this.rightLopEar.yScale = longScale;
			this.leftLopEar.yScale = longScale;
			this.rightLopEar.zRot = 0.18F + flap;
			this.leftLopEar.zRot = -0.18F - flap;
		}

		this.mane.visible = breed != null && !state.isToast && (breed.hasMane() || breed.hasWool());
		this.collar.visible = ext.bunnymod$isTamed();

		if (ext.bunnymod$isTamed() && ext.bunnymod$isSitting()) {
			this.body.y = 23.6F;
			this.frontLegs.xRot = -0.75F;
		}
	}
}
