package Me.D3rp.arglebargle.entity.client.ratking;

// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import Me.D3rp.arglebargle.Main;
import Me.D3rp.arglebargle.entity.custom.RatEntity;
import Me.D3rp.arglebargle.entity.custom.RatKingEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class RatKingModel<T extends Entity> extends HierarchicalModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.parse(Main.MOD_ID + "rat_king"), "main");
	private final ModelPart ratking;
	private final ModelPart head;
	private final ModelPart crown;
	private final ModelPart torso;
	private final ModelPart front_leg_l;
	private final ModelPart front_leg_r;
	private final ModelPart rear_leg_l;
	private final ModelPart front_leg_r2;
	private final ModelPart tail;
	private final ModelPart part_1;
	private final ModelPart part_2;
	private final ModelPart part_3;
	private final ModelPart part_4;
	private final ModelPart part_5;

	public RatKingModel(ModelPart root) {
		this.ratking = root.getChild("ratking");
		this.head = this.ratking.getChild("head");
		this.crown = this.head.getChild("crown");
		this.torso = this.ratking.getChild("torso");
		this.front_leg_l = this.ratking.getChild("front_leg_l");
		this.front_leg_r = this.ratking.getChild("front_leg_r");
		this.rear_leg_l = this.ratking.getChild("rear_leg_l");
		this.front_leg_r2 = this.ratking.getChild("front_leg_r2");
		this.tail = this.ratking.getChild("tail");
		this.part_1 = this.tail.getChild("part_1");
		this.part_2 = this.part_1.getChild("part_2");
		this.part_3 = this.part_2.getChild("part_3");
		this.part_4 = this.part_3.getChild("part_4");
		this.part_5 = this.part_4.getChild("part_5");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition ratking = partdefinition.addOrReplaceChild("ratking", CubeListBuilder.create(), PartPose.offset(0.0F, 22.0F, -10.0F));

		PartDefinition head = ratking.addOrReplaceChild("head", CubeListBuilder.create().texOffs(32, 40).addBox(-3.0001F, -1.7604F, -7.8F, 6.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 40).addBox(-5.0001F, -3.7604F, -3.8F, 10.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0001F, -8.2396F, -4.2F));

		PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(56, 34).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0948F, -3.8587F, 1.2004F, 0.0F, 0.2182F, -0.48F));

		PartDefinition cube_r2 = head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 58).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0951F, -3.8603F, 1.1996F, 0.0F, -0.2182F, 0.48F));

		PartDefinition crown = head.addOrReplaceChild("crown", CubeListBuilder.create().texOffs(52, 44).addBox(-3.0F, -14.0F, -8.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 24).addBox(-3.0F, -14.0F, -3.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(8, 58).addBox(4.0F, -14.0F, -6.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(44, 58).addBox(3.0F, -15.0F, -8.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 59).addBox(-4.0F, -15.0F, -8.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(60, 47).addBox(-4.0F, -15.0F, -3.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(48, 60).addBox(3.0F, -15.0F, -3.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 59).addBox(4.0F, -15.0F, -7.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(60, 55).addBox(-5.0F, -15.0F, -7.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(60, 51).addBox(4.0F, -15.0F, -4.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 58).addBox(-5.0F, -14.0F, -6.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(52, 60).addBox(-5.0F, -15.0F, -4.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(20, 58).addBox(4.0F, -16.0F, -8.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 58).addBox(4.0F, -16.0F, -3.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(36, 58).addBox(-5.0F, -16.0F, -3.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(40, 58).addBox(-5.0F, -16.0F, -8.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.0001F, 8.2396F, 4.2F));

		PartDefinition torso = ratking.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(0, 24).addBox(-8.0F, -3.0F, 11.0F, 14.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-10.0F, -5.0F, 19.0F, 18.0F, 10.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, -11.0F, -13.0F));

		PartDefinition front_leg_l = ratking.addOrReplaceChild("front_leg_l", CubeListBuilder.create().texOffs(32, 48).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.0F, -6.0F, 1.0F));

		PartDefinition front_leg_r = ratking.addOrReplaceChild("front_leg_r", CubeListBuilder.create().texOffs(40, 48).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, -6.0F, 1.0F));

		PartDefinition rear_leg_l = ratking.addOrReplaceChild("rear_leg_l", CubeListBuilder.create().texOffs(24, 52).addBox(-1.0F, 3.0F, -0.5F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(44, 31).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.0F, -6.0F, 16.5F));

		PartDefinition front_leg_r2 = ratking.addOrReplaceChild("front_leg_r2", CubeListBuilder.create().texOffs(44, 24).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(56, 27).addBox(-1.0F, 3.0F, -0.5F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, -6.0F, 16.5F));

		PartDefinition tail = ratking.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, -9.0F, 20.0F));

		PartDefinition part_1 = tail.addOrReplaceChild("part_1", CubeListBuilder.create().texOffs(48, 48).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition part_2 = part_1.addOrReplaceChild("part_2", CubeListBuilder.create().texOffs(0, 52).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 4.0F));

		PartDefinition part_3 = part_2.addOrReplaceChild("part_3", CubeListBuilder.create().texOffs(12, 52).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 4.0F));

		PartDefinition part_4 = part_3.addOrReplaceChild("part_4", CubeListBuilder.create().texOffs(52, 38).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 4.0F));

		PartDefinition part_5 = part_4.addOrReplaceChild("part_5", CubeListBuilder.create().texOffs(48, 54).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 4.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		this.applyHeadRotation(netHeadYaw, headPitch, ageInTicks);

		this.animateWalk(RatKingAnimations.RAT_KING_WALK, limbSwing, limbSwingAmount, 2f, 2.5f);
		this.animate(((RatKingEntity) entity).idleAnimationState, RatKingAnimations.RAT_KING_IDLE, ageInTicks, 1f);
	}

	private void applyHeadRotation(float pNetHeadYaw, float pHeadPitch, float pAgeInTicks) {
		pNetHeadYaw = Mth.clamp(pNetHeadYaw, -30.0F, 30.0F);
		pHeadPitch = Mth.clamp(pHeadPitch, -25.0F, 45.0F);

		this.head.yRot = pNetHeadYaw * ((float)Math.PI / 180F);
		this.head.xRot = pHeadPitch * ((float)Math.PI / 180F);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		ratking.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart root() {
		return ratking;
	}

}