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
public class Modelpuff extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("alternate_dimension", "modelpuff"), "main");
	public final ModelPart body;
	public final ModelPart rightear;
	public final ModelPart leftear;
	public final ModelPart left_front_foot;
	public final ModelPart left_back_foot;
	public final ModelPart right_front_foot;
	public final ModelPart right_back_foot;

	public Modelpuff(ModelPart root) {
		super(root);
		this.body = root.getChild("body");
		this.rightear = this.body.getChild("rightear");
		this.leftear = this.body.getChild("leftear");
		this.left_front_foot = this.body.getChild("left_front_foot");
		this.left_back_foot = this.body.getChild("left_back_foot");
		this.right_front_foot = this.body.getChild("right_front_foot");
		this.right_back_foot = this.body.getChild("right_back_foot");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 19.0F, 0.0F));
		PartDefinition rightear = body.addOrReplaceChild("rightear", CubeListBuilder.create().texOffs(0, 16).addBox(-1.0F, -6.0F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -4.0F, -3.5F));
		PartDefinition leftear = body.addOrReplaceChild("leftear", CubeListBuilder.create().texOffs(6, 16).addBox(-1.0F, -6.0F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -4.0F, -3.5F));
		PartDefinition left_front_foot = body.addOrReplaceChild("left_front_foot", CubeListBuilder.create().texOffs(12, 16).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 3.0F, -2.0F));
		PartDefinition left_back_foot = body.addOrReplaceChild("left_back_foot", CubeListBuilder.create().texOffs(20, 20).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 3.0F, 2.0F));
		PartDefinition right_front_foot = body.addOrReplaceChild("right_front_foot", CubeListBuilder.create().texOffs(12, 20).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 3.0F, -2.0F));
		PartDefinition right_back_foot = body.addOrReplaceChild("right_back_foot", CubeListBuilder.create().texOffs(20, 16).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 3.0F, 2.0F));
		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

	}
}