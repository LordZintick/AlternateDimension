// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelpuff<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "puff"), "main");
	private final ModelPart body;
	private final ModelPart rightear;
	private final ModelPart leftear;
	private final ModelPart left_front_foot;
	private final ModelPart left_back_foot;
	private final ModelPart right_front_foot;
	private final ModelPart right_back_foot;

	public Modelpuff(ModelPart root) {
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

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(
				-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 19.0F, 0.0F));

		PartDefinition rightear = body.addOrReplaceChild("rightear", CubeListBuilder.create().texOffs(0, 16)
				.addBox(-1.0F, -6.0F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-2.0F, -4.0F, -3.5F));

		PartDefinition leftear = body.addOrReplaceChild("leftear", CubeListBuilder.create().texOffs(6, 16).addBox(-1.0F,
				-6.0F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -4.0F, -3.5F));

		PartDefinition left_front_foot = body.addOrReplaceChild("left_front_foot", CubeListBuilder.create()
				.texOffs(12, 16).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(2.0F, 3.0F, -2.0F));

		PartDefinition left_back_foot = body.addOrReplaceChild("left_back_foot", CubeListBuilder.create()
				.texOffs(20, 20).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(2.0F, 3.0F, 2.0F));

		PartDefinition right_front_foot = body.addOrReplaceChild("right_front_foot", CubeListBuilder.create()
				.texOffs(12, 20).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-2.0F, 3.0F, -2.0F));

		PartDefinition right_back_foot = body.addOrReplaceChild("right_back_foot", CubeListBuilder.create()
				.texOffs(20, 16).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-2.0F, 3.0F, 2.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {
	}
}