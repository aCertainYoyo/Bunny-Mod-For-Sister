package com.acertainyoyo.bunnymod.client.model;

import com.acertainyoyo.bunnymod.breed.RabbitBreed;
import com.acertainyoyo.bunnymod.client.BunnyRenderStateExt;
import net.minecraft.client.model.animal.rabbit.AdultRabbitModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.RabbitRenderState;
import net.minecraft.util.Mth;

public class BreedAdultRabbitModel extends AdultRabbitModel {
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart leftEar;
	private final ModelPart rightEar;
	private final ModelPart leftLopEar;
	private final ModelPart rightLopEar;
	private final ModelPart leftLongLopEar;
	private final ModelPart rightLongLopEar;
	private final ModelPart mane;
	private final ModelPart wool;
	private final ModelPart collar;
	private final ModelPart frontLegs;

	public BreedAdultRabbitModel(ModelPart root) {
		super(root);
		this.body = root.getChild("body");
		this.head = this.body.getChild("head");
		this.leftEar = this.head.getChild("left_ear");
		this.rightEar = this.head.getChild("right_ear");
		this.leftLopEar = this.head.getChild("left_lop_ear");
		this.rightLopEar = this.head.getChild("right_lop_ear");
		this.leftLongLopEar = this.head.getChild("left_long_lop_ear");
		this.rightLongLopEar = this.head.getChild("right_long_lop_ear");
		this.mane = this.head.getChild("mane");
		this.wool = this.body.getChild("wool");
		this.collar = this.body.getChild("collar");
		this.frontLegs = this.body.getChild("frontlegs");
	}

	public static LayerDefinition createBreedBodyLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();

		PartDefinition body = root.addOrReplaceChild(
			"body",
			CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -6.0F, -9.0F, 8.0F, 6.0F, 10.0F),
			PartPose.offsetAndRotation(0.0F, 23.0F, 4.0F, -0.3927F, 0.0F, 0.0F)
		);

		body.addOrReplaceChild(
			"tail",
			CubeListBuilder.create().texOffs(20, 16).addBox(-2.0F, -3.0084F, -1.0125F, 4.0F, 4.0F, 4.0F),
			PartPose.offset(0.0F, -4.9916F, 0.0125F)
		);

		PartDefinition head = body.addOrReplaceChild(
			"head",
			CubeListBuilder.create().texOffs(0, 16).addBox(-2.5F, -3.0F, -4.0F, 5.0F, 5.0F, 5.0F),
			PartPose.offsetAndRotation(0.0F, -5.2929F, -8.1213F, 0.3927F, 0.0F, 0.0F)
		);

		head.addOrReplaceChild(
			"left_ear",
			CubeListBuilder.create().texOffs(32, 0).addBox(-1.0F, -4.2929F, -0.1213F, 2.0F, 5.0F, 1.0F),
			PartPose.offset(1.5F, -3.7071F, -0.8787F)
		);

		head.addOrReplaceChild(
			"right_ear",
			CubeListBuilder.create().texOffs(26, 0).addBox(-1.0F, -4.2929F, -0.1213F, 2.0F, 5.0F, 1.0F),
			PartPose.offset(-1.5F, -3.7071F, -0.8787F)
		);

		// Custom 3D floppy lop ears hanging down beside the cheeks (Holland Lop / "Olive", Mini Lop, etc.)
		head.addOrReplaceChild(
			"right_lop_ear",
			CubeListBuilder.create().texOffs(0, 32).addBox(-1.6F, -0.5F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(-2.2F, -2.0F, -1.2F, 0.06F, 0.0F, 0.16F)
		);
		head.addOrReplaceChild(
			"left_lop_ear",
			CubeListBuilder.create().texOffs(12, 32).addBox(-0.4F, -0.5F, -1.0F, 2.0F, 6.0F, 2.0F),
			PartPose.offsetAndRotation(2.2F, -2.0F, -1.2F, 0.06F, 0.0F, -0.16F)
		);

		// Extra-long sweeping lop ears (English Lop, French Lop, Velveteen Lop)
		head.addOrReplaceChild(
			"right_long_lop_ear",
			CubeListBuilder.create().texOffs(24, 32).addBox(-1.6F, -0.5F, -1.0F, 2.0F, 9.0F, 2.0F),
			PartPose.offsetAndRotation(-2.2F, -2.0F, -1.2F, 0.08F, 0.0F, 0.20F)
		);
		head.addOrReplaceChild(
			"left_long_lop_ear",
			CubeListBuilder.create().texOffs(36, 32).addBox(-0.4F, -0.5F, -1.0F, 2.0F, 9.0F, 2.0F),
			PartPose.offsetAndRotation(2.2F, -2.0F, -1.2F, 0.08F, 0.0F, -0.20F)
		);

		// Fluffy 3D Lionhead mane ruff around head
		head.addOrReplaceChild(
			"mane",
			CubeListBuilder.create().texOffs(0, 43).addBox(-3.5F, -3.6F, -2.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.2F)),
			PartPose.offset(0.0F, 0.2F, -0.2F)
		);

		// Fluffy 3D Angora / Wooly coat around body
		body.addOrReplaceChild(
			"wool",
			CubeListBuilder.create().texOffs(22, 43).addBox(-4.5F, -6.5F, -9.5F, 9.0F, 7.0F, 11.0F, new CubeDeformation(0.25F)),
			PartPose.ZERO
		);

		// Cute 3D lettuce-green tamed collar with golden bell
		body.addOrReplaceChild(
			"collar",
			CubeListBuilder.create().texOffs(0, 55).addBox(-3.0F, -1.0F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.15F)),
			PartPose.offsetAndRotation(0.0F, -4.2F, -7.8F, 0.3927F, 0.0F, 0.0F)
		);

		PartDefinition frontLegs = body.addOrReplaceChild(
			"frontlegs",
			CubeListBuilder.create(),
			PartPose.offset(0.0F, -1.5349F, -6.3108F)
		);

		frontLegs.addOrReplaceChild(
			"right_front_leg",
			CubeListBuilder.create().texOffs(36, 18).addBox(-0.9F, -1.0F, -0.9F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(-2.0F, 1.9239F, 0.3827F, 0.3927F, 0.0F, 0.0F)
		);

		frontLegs.addOrReplaceChild(
			"left_front_leg",
			CubeListBuilder.create().texOffs(44, 18).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F),
			PartPose.offsetAndRotation(2.0F, 1.9239F, 0.4827F, 0.3927F, 0.0F, 0.0F)
		);

		PartDefinition backLegs = root.addOrReplaceChild(
			"backlegs",
			CubeListBuilder.create(),
			PartPose.offset(0.0F, 23.0F, 4.0F)
		);

		PartDefinition rightHindLeg = backLegs.addOrReplaceChild(
			"right_hind_leg",
			CubeListBuilder.create(),
			PartPose.offset(-3.0F, 0.5F, 0.0F)
		);

		rightHindLeg.addOrReplaceChild(
			"right_haunch",
			CubeListBuilder.create().texOffs(20, 24).addBox(-1.0F, 0.0F, -5.0F, 2.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, 0.3927F, 0.0F)
		);

		PartDefinition leftHindLeg = backLegs.addOrReplaceChild(
			"left_hind_leg",
			CubeListBuilder.create(),
			PartPose.offset(3.0F, 0.5F, 0.0F)
		);

		leftHindLeg.addOrReplaceChild(
			"left_haunch",
			CubeListBuilder.create().texOffs(36, 24).addBox(-1.0F, 0.0F, -5.0F, 2.0F, 1.0F, 6.0F),
			PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, -0.3927F, 0.0F)
		);

		return LayerDefinition.create(mesh, 64, 64);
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

		boolean isLop = earType == RabbitBreed.EarType.LOP;
		boolean isLongLop = earType == RabbitBreed.EarType.LONG_LOP;
		boolean isUpright = !isLop && !isLongLop;

		this.leftEar.visible = isUpright;
		this.rightEar.visible = isUpright;
		this.leftLopEar.visible = isLop;
		this.rightLopEar.visible = isLop;
		this.leftLongLopEar.visible = isLongLop;
		this.rightLongLopEar.visible = isLongLop;

		if (earType == RabbitBreed.EarType.DWARF) {
			this.leftEar.yScale = 0.62F;
			this.rightEar.yScale = 0.62F;
		} else if (earType == RabbitBreed.EarType.TALL) {
			this.leftEar.yScale = 1.28F;
			this.rightEar.yScale = 1.28F;
		} else {
			this.leftEar.yScale = 1.0F;
			this.rightEar.yScale = 1.0F;
		}

		// Gentle floppy ear sway when hopping
		float flap = Mth.sin(state.jumpCompletion * (float) Math.PI) * 0.22F;
		if (isLop) {
			this.rightLopEar.zRot = 0.16F + flap;
			this.leftLopEar.zRot = -0.16F - flap;
		} else if (isLongLop) {
			this.rightLongLopEar.zRot = 0.20F + flap * 1.2F;
			this.leftLongLopEar.zRot = -0.20F - flap * 1.2F;
		}

		this.mane.visible = breed != null && !state.isToast && breed.hasMane();
		this.wool.visible = breed != null && !state.isToast && breed.hasWool();
		this.collar.visible = ext.bunnymod$isTamed();

		// Cozy loaf/sitting pose when tamed and sitting!
		if (ext.bunnymod$isTamed() && ext.bunnymod$isSitting()) {
			this.body.xRot = -0.12F;
			this.body.y = 24.0F;
			this.head.xRot += -0.22F;
			this.frontLegs.xRot = -0.85F;
		}
	}
}
