package Me.D3rp.arglebargle.entity.client.rat;

// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

import Me.D3rp.arglebargle.entity.custom.RatEntity;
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

import static Me.D3rp.arglebargle.Main.MOD_ID;

public class RatModel<T extends Entity> extends HierarchicalModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.parse(MOD_ID + "rat"), "main");
	private final ModelPart rat;
	private final ModelPart head;
	private final ModelPart torso;
	private final ModelPart front_leg_l;
	private final ModelPart rear_leg_l;
	private final ModelPart rear_leg_r;
	private final ModelPart tail;
	private final ModelPart front_leg_r;

	public RatModel(ModelPart root) {
		this.rat = root.getChild("rat");
		this.head = this.rat.getChild("head");
		this.torso = this.rat.getChild("torso");
		this.front_leg_l = this.rat.getChild("front_leg_l");
		this.rear_leg_l = this.rat.getChild("rear_leg_l");
		this.rear_leg_r = this.rat.getChild("rear_leg_r");
		this.tail = this.rat.getChild("tail");
		this.front_leg_r = this.rat.getChild("front_leg_r");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition rat = partdefinition.addOrReplaceChild("rat", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition head = rat.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 26).addBox(-2.0F, 1.0F, -5.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 20).addBox(-3.0F, 0.0F, -3.0F, 5.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, -3.0F));

		PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(22, 17).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6359F, -0.2255F, -0.5224F, 0.0436F, -0.4363F, 0.48F));

		PartDefinition cube_r2 = head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(26, 17).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7214F, -0.2662F, -0.7167F, 0.0436F, 0.4363F, -0.48F));

		PartDefinition torso = rat.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(0, 12).addBox(-4.0F, -1.0F, -3.0F, 7.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-5.0F, -2.0F, 1.0F, 9.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, 0.0F));

		PartDefinition front_leg_l = rat.addOrReplaceChild("front_leg_l", CubeListBuilder.create().texOffs(22, 27).addBox(-1.0F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, -3.0F, -1.5F));

		PartDefinition rear_leg_l = rat.addOrReplaceChild("rear_leg_l", CubeListBuilder.create().texOffs(4, 30).addBox(-1.0F, 2.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(10, 26).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, -3.0F, 6.0F));

		PartDefinition rear_leg_r = rat.addOrReplaceChild("rear_leg_r", CubeListBuilder.create().texOffs(0, 30).addBox(0.0F, 2.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(16, 27).addBox(0.0F, 0.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -3.0F, 6.0F));

		PartDefinition tail = rat.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(22, 12).addBox(-1.0F, 1.0F, 4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, 8.0F));

		PartDefinition cube_r3 = tail.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(16, 20).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.5328F, 1.9915F, -0.5064F, 0.0F, 0.0F));

		PartDefinition front_leg_r = rat.addOrReplaceChild("front_leg_r", CubeListBuilder.create().texOffs(26, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, -3.0F, -1.5F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}



	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		this.applyHeadRotation(netHeadYaw, headPitch, ageInTicks);

		this.animateWalk(RatAnimations.RAT_WALK, limbSwing, limbSwingAmount, 2f, 2.5f);
		this.animate(((RatEntity) entity).idleAnimationState, RatAnimations.RAT_IDLE, ageInTicks, 1f);
	}

	private void applyHeadRotation(float pNetHeadYaw, float pHeadPitch, float pAgeInTicks) {
		pNetHeadYaw = Mth.clamp(pNetHeadYaw, -30.0F, 30.0F);
		pHeadPitch = Mth.clamp(pHeadPitch, -25.0F, 45.0F);

		this.head.yRot = pNetHeadYaw * ((float)Math.PI / 180F);
		this.head.xRot = pHeadPitch * ((float)Math.PI / 180F);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		rat.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart root() {
		return rat;
	}


}