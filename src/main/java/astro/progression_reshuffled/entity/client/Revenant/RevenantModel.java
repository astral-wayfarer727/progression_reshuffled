package astro.progression_reshuffled.entity.client.Revenant;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.AbstractZombieModel;
import net.minecraft.client.render.entity.model.ArmPosing;

// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

@Environment(EnvType.CLIENT)
public class RevenantModel<S extends RevenantRenderState> extends AbstractZombieModel<S> {
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart hat;
	private final ModelPart right_arm;
	private final ModelPart left_arm;
	private final ModelPart right_leg;
	private final ModelPart left_leg;
	public RevenantModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
		this.head = root.getChild("head");
		this.hat = this.head.getChild("hat");
		this.right_arm = root.getChild("right_arm");
		this.left_arm = root.getChild("left_arm");
		this.right_leg = root.getChild("right_leg");
		this.left_leg = root.getChild("left_leg");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(32, 16).cuboid(-4.5F, 2.0F, -2.0F, 9.0F, 6.0F, 4.0F, new Dilation(0.0F))
				.uv(0, 32).cuboid(-5.5F, -6.0F, -3.0F, 11.0F, 8.0F, 6.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 2.0F, 0.0F));

		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -4.0F, 0.0F));

		ModelPartData hat = head.addChild("hat", ModelPartBuilder.create().uv(0, 16).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(0.33F)), ModelTransform.origin(0.0F, 0.0F, 0.0F));

		ModelPartData right_arm = modelPartData.addChild("right_arm", ModelPartBuilder.create().uv(16, 46).cuboid(-2.5F, -1.25F, -2.0F, 4.0F, 14.0F, 4.0F, new Dilation(0.0F))
				.uv(40, 30).mirrored().cuboid(-2.0F, -0.25F, -1.5F, 3.0F, 13.0F, 3.0F, new Dilation(-0.01F)).mirrored(false), ModelTransform.origin(-6.0F, -2.75F, 0.0F));

		ModelPartData shoulder_r1 = right_arm.addChild("shoulder_r1", ModelPartBuilder.create().uv(32, 0).cuboid(-4.0F, -3.5F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(-0.95F)), ModelTransform.of(-0.5F, -0.75F, 0.0F, 0.0F, 1.5708F, 0.0F));

		ModelPartData left_arm = modelPartData.addChild("left_arm", ModelPartBuilder.create().uv(0, 46).cuboid(-1.5F, -1.25F, -2.0F, 4.0F, 14.0F, 4.0F, new Dilation(0.0F))
				.uv(52, 30).cuboid(-1.0F, -0.25F, -1.5F, 3.0F, 13.0F, 3.0F, new Dilation(-0.01F)), ModelTransform.origin(6.0F, -2.75F, 0.0F));

		ModelPartData shoulder_r2 = left_arm.addChild("shoulder_r2", ModelPartBuilder.create().uv(32, 0).mirrored().cuboid(-4.0F, -3.5F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(-0.95F)).mirrored(false), ModelTransform.of(0.5F, -0.75F, 0.0F, 0.0F, -1.5708F, 0.0F));

		ModelPartData right_leg = modelPartData.addChild("right_leg", ModelPartBuilder.create().uv(52, 30).cuboid(-1.75F, 3.0F, -1.5F, 3.0F, 13.0F, 3.0F, new Dilation(-0.01F))
				.uv(32, 46).cuboid(-2.25F, 2.0F, -2.0F, 4.0F, 14.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(-2.0F, 8.0F, 0.0F));

		ModelPartData left_leg = modelPartData.addChild("left_leg", ModelPartBuilder.create().uv(40, 30).mirrored().cuboid(-1.25F, 3.0F, -1.5F, 3.0F, 13.0F, 3.0F, new Dilation(-0.01F)).mirrored(false)
				.uv(48, 46).cuboid(-1.75F, 2.0F, -2.0F, 4.0F, 14.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(2.0F, 8.0F, 0.0F));
		return TexturedModelData.of(modelData, 64, 64);
	}

	@Override
	public void setAngles(S revenantRenderState) {
		super.setAngles(revenantRenderState);
		ArmPosing.zombieArms(this.leftArm, this.rightArm, revenantRenderState.attacking, revenantRenderState);
	}
}