package com.lordkittycat.alternate_dimension.client.model;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class Modelmimic extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("alternate_dimension", "modelmimic"), "main");
	public final ModelPart base;
	public final ModelPart teeth;
	public final ModelPart lid;
	public final ModelPart knob;
	public final ModelPart topteeth;

	public Modelmimic(ModelPart root) {
		super(root);
		this.base = root.getChild("base");
		this.teeth = this.base.getChild("teeth");
		this.lid = this.base.getChild("lid");
		this.knob = this.lid.getChild("knob");
		this.topteeth = this.lid.getChild("topteeth");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition base = partdefinition.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 19).addBox(-7.0F, -6.75F, -7.25F, 14.0F, 10.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 17.25F, -0.25F, 3.1416F, 0.0F, 0.0F));
		PartDefinition teeth = base.addOrReplaceChild("teeth",
				CubeListBuilder.create().texOffs(2, 4).addBox(3.0F, 10.0F, 21.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4).addBox(1.0F, 10.0F, 21.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4)
						.addBox(-1.0F, 10.0F, 21.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4).addBox(-3.0F, 10.0F, 21.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4)
						.addBox(-5.0F, 10.0F, 21.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -6.75F, -16.25F));
		PartDefinition tooth_r1 = teeth.addOrReplaceChild("tooth_r1",
				CubeListBuilder.create().texOffs(2, 4).addBox(-4.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4).addBox(-2.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4)
						.addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4).addBox(1.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4)
						.addBox(3.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0F, 10.5F, 15.5F, 0.0F, 1.5708F, 0.0F));
		PartDefinition tooth_r2 = teeth.addOrReplaceChild("tooth_r2",
				CubeListBuilder.create().texOffs(2, 4).addBox(3.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4).addBox(1.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4)
						.addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4).addBox(-2.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4)
						.addBox(-4.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.0F, 10.5F, 16.5F, 0.0F, 1.5708F, 0.0F));
		PartDefinition lid = base.addOrReplaceChild("lid", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.5F, -7.5F, 3.1416F, 0.0F, 0.0F));
		PartDefinition lid_r1 = lid.addOrReplaceChild("lid_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-7.0F, -9.0F, 7.0F, 14.0F, 5.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.75F, 6.75F, 3.1416F, 0.0F, 0.0F));
		PartDefinition knob = lid.addOrReplaceChild("knob", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.25F, -14.75F, 3.1416F, 0.0F, 0.0F));
		PartDefinition topteeth = lid.addOrReplaceChild("topteeth",
				CubeListBuilder.create().texOffs(2, 4).addBox(3.5F, 0.5F, 12.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4).addBox(1.5F, 0.5F, 12.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4)
						.addBox(-0.5F, 0.5F, 12.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4).addBox(-2.5F, 0.5F, 12.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4)
						.addBox(-4.5F, 0.5F, 12.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.5F, -0.25F, -0.25F, -3.1416F, 0.0F, 3.1416F));
		PartDefinition tooth_r3 = topteeth.addOrReplaceChild("tooth_r3",
				CubeListBuilder.create().texOffs(2, 4).addBox(-4.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4).addBox(-2.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4)
						.addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4).addBox(1.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4)
						.addBox(3.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.5F, 1.0F, 7.5F, 0.0F, -1.5708F, 0.0F));
		PartDefinition tooth_r4 = topteeth.addOrReplaceChild("tooth_r4",
				CubeListBuilder.create().texOffs(2, 4).addBox(3.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4).addBox(1.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4)
						.addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4).addBox(-2.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 4)
						.addBox(-4.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.5F, 1.0F, 6.5F, 0.0F, -1.5708F, 0.0F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

	}
}