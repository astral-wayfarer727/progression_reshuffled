package astro.progression_reshuffled.entity.client.Endersent;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.util.math.MathHelper;

// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class EndersentModel extends EntityModel<EndersentRenderState> {
	private final ModelPart root;
	private final ModelPart torso;
	private final ModelPart head;
	private final ModelPart l_arm;
	private final ModelPart l_lower_arm;
	private final ModelPart r_arm;
	private final ModelPart r_lower_arm;
	private final ModelPart r_leg;
	private final ModelPart l_leg;

	private final Animation idleAnimation;
	private final Animation walkAnimation;
	private final Animation doubleSlamAnimation;
	private final Animation rightSlamAnimation;
	private final Animation leftSlamAnimation;

	public EndersentModel(ModelPart root) {
        super(root);
        this.root = root.getChild("root");
		this.torso = this.root.getChild("torso");
		this.head = this.torso.getChild("head");
		this.l_arm = this.torso.getChild("l_arm");
		this.l_lower_arm = this.l_arm.getChild("l_lower_arm");
		this.r_arm = this.torso.getChild("r_arm");
		this.r_lower_arm = this.r_arm.getChild("r_lower_arm");
		this.r_leg = this.root.getChild("r_leg");
		this.l_leg = this.root.getChild("l_leg");

		this.idleAnimation = EndersentAnimations.IDLE.createAnimation(root);
		this.walkAnimation = EndersentAnimations.WALK.createAnimation(root);
		this.doubleSlamAnimation = EndersentAnimations.DOUBLE_SLAM.createAnimation(root);
		this.rightSlamAnimation = EndersentAnimations.RIGHT_SLAM.createAnimation(root);
		this.leftSlamAnimation = EndersentAnimations.LEFT_SLAM.createAnimation(root);

	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData root = modelPartData.addChild("root", ModelPartBuilder.create(), ModelTransform.origin(0.0F, -45.5F, 0.0F));

		ModelPartData torso = root.addChild("torso", ModelPartBuilder.create().uv(32, 0).cuboid(-7.0F, -21.5F, -4.0F, 14.0F, 29.0F, 8.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 0.0F, 0.0F));

		ModelPartData head = torso.addChild("head", ModelPartBuilder.create().uv(31, 66).cuboid(-4.5F, -11.0F, -5.0F, 9.0F, 14.0F, 6.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -18.5F, -4.0F));

		ModelPartData l_arm = torso.addChild("l_arm", ModelPartBuilder.create(), ModelTransform.origin(8.5F, -21.5F, 0.0F));

		ModelPartData upper_arm_r1 = l_arm.addChild("upper_arm_r1", ModelPartBuilder.create().uv(16, 50).cuboid(-1.5F, -17.0F, -2.0F, 3.0F, 34.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 17.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

		ModelPartData l_lower_arm = l_arm.addChild("l_lower_arm", ModelPartBuilder.create().uv(16, 0).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 46.0F, 4.0F, new Dilation(0.0F))
		.uv(32, 37).cuboid(-4.0F, 46.0F, -2.0F, 8.0F, 11.0F, 17.0F, new Dilation(0.0F)), ModelTransform.origin(0.5F, 34.0F, 0.0F));

		ModelPartData r_arm = torso.addChild("r_arm", ModelPartBuilder.create().uv(16, 50).cuboid(-1.5F, 0.0F, -2.0F, 3.0F, 34.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(-8.5F, -21.5F, 0.0F));

		ModelPartData r_lower_arm = r_arm.addChild("r_lower_arm", ModelPartBuilder.create().uv(32, 37).cuboid(-4.0F, 46.0F, -2.0F, 8.0F, 11.0F, 17.0F, new Dilation(0.0F)), ModelTransform.origin(-0.5F, 34.0F, 0.0F));

		ModelPartData lower_arm_r1 = r_lower_arm.addChild("lower_arm_r1", ModelPartBuilder.create().uv(16, 0).cuboid(-2.0F, -23.0F, -2.0F, 4.0F, 46.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 23.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

		ModelPartData r_leg = root.addChild("r_leg", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 62.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(-3.0F, 7.5F, 0.0F));

		ModelPartData l_leg = root.addChild("l_leg", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 62.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(3.0F, 7.5F, 0.0F));
		return TexturedModelData.of(modelData, 128, 128);
	}

	@Override
	public void setAngles(EndersentRenderState endersentRenderState) {
		this.getRootPart().traverse().forEach(ModelPart::resetTransform);

		super.setAngles(endersentRenderState);
		this.setHeadAngles(endersentRenderState.relativeHeadYaw, endersentRenderState.pitch);

		float f = endersentRenderState.attackTicksLeft;
		if (f > 0.0F) {
			this.r_arm.pitch = -2.0F + 1.5F * MathHelper.wrap(f, 10.0F);
			this.l_arm.pitch = -2.0F + 1.5F * MathHelper.wrap(f, 10.0F);
		}

		this.idleAnimation.apply(endersentRenderState.idleAnimationState, endersentRenderState.age);
		this.walkAnimation.applyWalking(endersentRenderState.limbSwingAnimationProgress, endersentRenderState.limbSwingAmplitude, 2.0F, 2.5f);
		this.doubleSlamAnimation.apply(endersentRenderState.doubleSlamAnimationState, endersentRenderState.age);
		this.rightSlamAnimation.apply(endersentRenderState.rightSlamAnimationState, endersentRenderState.age);
		this.leftSlamAnimation.apply(endersentRenderState.leftSlamAnimationState, endersentRenderState.age);
	}

	private void setHeadAngles(float headYaw, float headPitch) {
		headYaw = MathHelper.clamp(headYaw, -45.0F, 45.0F);
		headPitch = MathHelper.clamp(headPitch, -60.0F, 60.0F);

		this.head.yaw = headYaw * (float) (Math.PI / 180.0);
		this.head.pitch = headPitch * (float) (Math.PI / 180.0);
	}
}