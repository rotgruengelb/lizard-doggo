// Made with Blockbench 5.1.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class lizard_doggo<T extends LizardDoggoEntity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "lizard_doggo"), "main");
	private final ModelPart bone;
	private final ModelPart torso_tail;
	private final ModelPart body;
	private final ModelPart upper_body;
	private final ModelPart tail_start2;
	private final ModelPart lower_body;
	private final ModelPart tail_start;
	private final ModelPart tail;
	private final ModelPart tail_end;
	private final ModelPart tail_main;
	private final ModelPart head;
	private final ModelPart ears;
	private final ModelPart right;
	private final ModelPart ear_right_start;
	private final ModelPart ear_right_mid;
	private final ModelPart ear_right_end;
	private final ModelPart left;
	private final ModelPart ear_left_start;
	private final ModelPart ear_left_mid;
	private final ModelPart ear_left_end;
	private final ModelPart head2;
	private final ModelPart head_jaw;
	private final ModelPart tongue;
	private final ModelPart legs;
	private final ModelPart front;
	private final ModelPart leg_front_right;
	private final ModelPart leg_front_left;
	private final ModelPart back;
	private final ModelPart leg_back_right;
	private final ModelPart leg_back_left;

	public lizard_doggo(ModelPart root) {
		this.bone = root.getChild("bone");
		this.torso_tail = this.bone.getChild("torso_tail");
		this.body = this.torso_tail.getChild("body");
		this.upper_body = this.body.getChild("upper_body");
		this.tail_start2 = this.torso_tail.getChild("tail_start2");
		this.lower_body = this.tail_start2.getChild("lower_body");
		this.tail_start = this.tail_start2.getChild("tail_start");
		this.tail = this.torso_tail.getChild("tail");
		this.tail_end = this.tail.getChild("tail_end");
		this.tail_main = this.tail.getChild("tail_main");
		this.head = this.bone.getChild("head");
		this.ears = this.head.getChild("ears");
		this.right = this.ears.getChild("right");
		this.ear_right_start = this.right.getChild("ear_right_start");
		this.ear_right_mid = this.ear_right_start.getChild("ear_right_mid");
		this.ear_right_end = this.ear_right_mid.getChild("ear_right_end");
		this.left = this.ears.getChild("left");
		this.ear_left_start = this.left.getChild("ear_left_start");
		this.ear_left_mid = this.ear_left_start.getChild("ear_left_mid");
		this.ear_left_end = this.ear_left_mid.getChild("ear_left_end");
		this.head2 = this.head.getChild("head2");
		this.head_jaw = this.head.getChild("head_jaw");
		this.tongue = this.head.getChild("tongue");
		this.legs = this.bone.getChild("legs");
		this.front = this.legs.getChild("front");
		this.leg_front_right = this.front.getChild("leg_front_right");
		this.leg_front_left = this.front.getChild("leg_front_left");
		this.back = this.legs.getChild("back");
		this.leg_back_right = this.back.getChild("leg_back_right");
		this.leg_back_left = this.back.getChild("leg_back_left");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0F, 19.0F, 5.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition torso_tail = bone.addOrReplaceChild("torso_tail", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition body = torso_tail.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 7.0F));

		PartDefinition upper_body = body.addOrReplaceChild("upper_body", CubeListBuilder.create().texOffs(0, 12).addBox(-4.0F, -5.0F, 0.0F, 8.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 0.0F, -1.0F));

		PartDefinition upper_body_r1 = upper_body.addOrReplaceChild("upper_body_r1", CubeListBuilder.create().texOffs(1, 12).addBox(-3.0F, -1.688F, -3.2259F, 6.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.4F, 3.1F, -0.1047F, 0.0F, 0.0F));

		PartDefinition tail_start2 = torso_tail.addOrReplaceChild("tail_start2", CubeListBuilder.create(), PartPose.offset(2.0F, -6.0F, 6.0F));

		PartDefinition lower_body = tail_start2.addOrReplaceChild("lower_body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -5.0F, 0.1F, 6.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 6.0F, -7.1F));

		PartDefinition tail_start = tail_start2.addOrReplaceChild("tail_start", CubeListBuilder.create().texOffs(0, 23).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition tail = torso_tail.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(2.0F, -3.0F, -1.0F));

		PartDefinition tail_end = tail.addOrReplaceChild("tail_end", CubeListBuilder.create().texOffs(26, 16).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.106F, -0.8795F, -6.543F));

		PartDefinition tail_main = tail.addOrReplaceChild("tail_main", CubeListBuilder.create().texOffs(25, 23).addBox(-1.5F, -1.0F, -6.0F, 3.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.106F, -0.8795F, -3.043F));

		PartDefinition head = bone.addOrReplaceChild("head", CubeListBuilder.create().texOffs(8, 34).addBox(-1.5F, -4.0F, 5.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -2.5F, 11.0F));

		PartDefinition ears = head.addOrReplaceChild("ears", CubeListBuilder.create(), PartPose.offset(-3.0F, 7.5F, 1.0F));

		PartDefinition right = ears.addOrReplaceChild("right", CubeListBuilder.create(), PartPose.offset(7.0F, 4.0F, -1.0F));

		PartDefinition ear_right_start = right.addOrReplaceChild("ear_right_start", CubeListBuilder.create().texOffs(18, 34).addBox(0.0F, 0.0F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, -16.5F, 1.0F));

		PartDefinition ear_right_mid = ear_right_start.addOrReplaceChild("ear_right_mid", CubeListBuilder.create().texOffs(24, 37).addBox(0.0F, 0.0F, -1.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition ear_right_end = ear_right_mid.addOrReplaceChild("ear_right_end", CubeListBuilder.create().texOffs(36, 33).addBox(0.0F, 0.0F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 4.0F, 0.0F));

		PartDefinition left = ears.addOrReplaceChild("left", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition ear_left_start = left.addOrReplaceChild("ear_left_start", CubeListBuilder.create().texOffs(18, 34).mirror().addBox(-1.0F, 0.0F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, -12.5F, 0.0F));

		PartDefinition ear_left_mid = ear_left_start.addOrReplaceChild("ear_left_mid", CubeListBuilder.create().texOffs(24, 37).mirror().addBox(-1.0F, 0.0F, -1.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition ear_left_end = ear_left_mid.addOrReplaceChild("ear_left_end", CubeListBuilder.create().texOffs(36, 33).mirror().addBox(-1.0F, -0.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 4.1F, 0.0F));

		PartDefinition head2 = head.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(26, 0).addBox(-3.0F, -6.0F, 0.0F, 6.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition head_jaw = head.addOrReplaceChild("head_jaw", CubeListBuilder.create().texOffs(26, 10).addBox(-3.0F, -1.0F, 0.0F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition tongue = head.addOrReplaceChild("tongue", CubeListBuilder.create().texOffs(24, 33).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 5.0F));

		PartDefinition legs = bone.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(4.0F, 5.0F, 9.0F));

		PartDefinition front = legs.addOrReplaceChild("front", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition leg_front_right = front.addOrReplaceChild("leg_front_right", CubeListBuilder.create().texOffs(0, 34).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.0F, 0.0F));

		PartDefinition leg_front_left = front.addOrReplaceChild("leg_front_left", CubeListBuilder.create().texOffs(0, 34).mirror().addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-4.0F, -5.0F, 0.0F));

		PartDefinition back = legs.addOrReplaceChild("back", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -8.0F));

		PartDefinition leg_back_right = back.addOrReplaceChild("leg_back_right", CubeListBuilder.create().texOffs(0, 34).addBox(-0.99F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.0F, 0.0F));

		PartDefinition leg_back_left = back.addOrReplaceChild("leg_back_left", CubeListBuilder.create().texOffs(0, 34).mirror().addBox(-1.01F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-4.0F, -5.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(LizardDoggoEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}