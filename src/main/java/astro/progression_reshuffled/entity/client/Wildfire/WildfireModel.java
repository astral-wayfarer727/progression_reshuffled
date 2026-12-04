package astro.progression_reshuffled.entity.client.Wildfire;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.model.EntityModel;

// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
@Environment(EnvType.CLIENT)
public class WildfireModel extends EntityModel<WildfireRenderState> {
	private final ModelPart head;
	private final ModelPart core_rod;
	private final ModelPart shield_center;
	private final ModelPart l_shield;
	private final ModelPart r_shield;
	private final ModelPart f_shield;
	private final ModelPart b_shield;

	private final Animation rotationAnimation;
	private final Animation idleAnimation;
	private final Animation targetAnimation;

	public WildfireModel(ModelPart root) {
        super(root);
		this.head = root.getChild("head");
		this.core_rod = root.getChild("core_rod");
		this.shield_center = root.getChild("shield_center");
		this.l_shield = this.shield_center.getChild("l_shield");
		this.r_shield = this.shield_center.getChild("r_shield");
		this.f_shield = this.shield_center.getChild("f_shield");
		this.b_shield = this.shield_center.getChild("b_shield");

		this.rotationAnimation = WildfireAnimations.ROTATION.createAnimation(root);
		this.idleAnimation = WildfireAnimations.IDLE.createAnimation(root);
		this.targetAnimation = WildfireAnimations.TARGET.createAnimation(root);
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(32, 0).cuboid(-4.0F, -9.0F, -4.0F, 8.0F, 9.0F, 8.0F, new Dilation(0.5F))
				.uv(0, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -3.0F, 0.0F));

		ModelPartData core_rod = modelPartData.addChild("core_rod", ModelPartBuilder.create().uv(0, 21).cuboid(-2.0F, -7.0F, -2.0F, 4.0F, 24.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 6.0F, 0.0F));

		ModelPartData shield_center = modelPartData.addChild("shield_center", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 9.0F, 0.0F));

		ModelPartData l_shield = shield_center.addChild("l_shield", ModelPartBuilder.create(), ModelTransform.origin(10.0F, 0.0F, 0.0F));

		ModelPartData shield_r1 = l_shield.addChild("shield_r1", ModelPartBuilder.create().uv(16, 16).cuboid(0.0F, -7.0F, -6.0F, 2.0F, 22.0F, 12.0F, new Dilation(0.0F)), ModelTransform.of(1.0F, -4.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

		ModelPartData r_shield = shield_center.addChild("r_shield", ModelPartBuilder.create().uv(16, 16).cuboid(-1.0F, -11.0F, -6.0F, 2.0F, 22.0F, 12.0F, new Dilation(0.0F)), ModelTransform.origin(-10.0F, 0.0F, 0.0F));

		ModelPartData f_shield = shield_center.addChild("f_shield", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, -10.0F));

		ModelPartData shield_r2 = f_shield.addChild("shield_r2", ModelPartBuilder.create().uv(16, 16).cuboid(-2.0F, -7.0F, -6.0F, 2.0F, 22.0F, 12.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -4.0F, 1.0F, 0.0F, -1.5708F, 0.0F));

		ModelPartData b_shield = shield_center.addChild("b_shield", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 10.0F));

		ModelPartData shield_r3 = b_shield.addChild("shield_r3", ModelPartBuilder.create().uv(16, 16).cuboid(0.0F, -7.0F, -6.0F, 2.0F, 22.0F, 12.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -4.0F, 1.0F, 0.0F, 1.5708F, 0.0F));
		return TexturedModelData.of(modelData, 64, 64);
	}

	@Override
	public void setAngles(WildfireRenderState wildfireRenderState) {
		this.getRootPart().traverse().forEach(ModelPart::resetTransform);

		super.setAngles(wildfireRenderState);
		this.setHeadAngles(wildfireRenderState.relativeHeadYaw, wildfireRenderState.pitch);

		this.rotationAnimation.apply(wildfireRenderState.rotationAnimationState, wildfireRenderState.age);
		if (wildfireRenderState.isFireActive){
			this.targetAnimation.apply(wildfireRenderState.targetAnimationState, wildfireRenderState.age);
		}
		if (!wildfireRenderState.isFireActive){
			this.idleAnimation.apply(wildfireRenderState.idleAnimationState, wildfireRenderState.age);
		}
	}

	private void setHeadAngles(float headYaw, float headPitch) {
		this.head.yaw = headYaw * (float) (Math.PI / 180.0);
		this.head.pitch = headPitch * (float) (Math.PI / 180.0);
	}
}