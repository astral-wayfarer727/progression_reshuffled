package astro.progression_reshuffled.entity.client.Tarantula;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.math.MathHelper;

// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
@Environment(EnvType.CLIENT)
public class TarantulaModel extends EntityModel<LivingEntityRenderState> {
	private final ModelPart root;
	private final ModelPart neck;
	private final ModelPart torso;
	private final ModelPart head;
	private final ModelPart mandibles;
	private final ModelPart lf_leg;
	private final ModelPart rf_leg;
	private final ModelPart lfm_leg;
	private final ModelPart rfm_leg;
	private final ModelPart lbm_leg;
	private final ModelPart rbm_leg;
	private final ModelPart lb_leg;
	private final ModelPart rb_leg;

	public TarantulaModel(ModelPart root) {
		super(root);
		this.root = root.getChild("root");
		this.neck = this.root.getChild("neck");
		this.torso = this.root.getChild("torso");
		this.head = this.root.getChild("head");
		this.mandibles = this.head.getChild("mandibles");
		this.lf_leg = this.root.getChild("lf_leg");
		this.rf_leg = this.root.getChild("rf_leg");
		this.lfm_leg = this.root.getChild("lfm_leg");
		this.rfm_leg = this.root.getChild("rfm_leg");
		this.lbm_leg = this.root.getChild("lbm_leg");
		this.rbm_leg = this.root.getChild("rbm_leg");
		this.lb_leg = this.root.getChild("lb_leg");
		this.rb_leg = this.root.getChild("rb_leg");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData root = modelPartData.addChild("root", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 20.0F, -3.0F));

		ModelPartData neck = root.addChild("neck", ModelPartBuilder.create().uv(32, 45).cuboid(-3.5F, -6.0F, -4.0F, 7.0F, 7.0F, 9.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 0.0F, 1.75F));

		ModelPartData torso = root.addChild("torso", ModelPartBuilder.create().uv(0, 0).cuboid(-7.0F, -7.0F, -10.0F, 14.0F, 10.0F, 16.0F, new Dilation(0.0F))
				.uv(0, 73).cuboid(-7.0F, -7.0F, 6.0F, 14.0F, 10.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -3.0F, 13.0F));

		ModelPartData head = root.addChild("head", ModelPartBuilder.create().uv(0, 26).cuboid(-5.0F, -4.0F, -9.0F, 10.0F, 8.0F, 11.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -4.0F, -2.0F));

		ModelPartData mandibles = head.addChild("mandibles", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 1.0F, -10.0F));

		ModelPartData l_mandible_r1 = mandibles.addChild("l_mandible_r1", ModelPartBuilder.create().uv(43, 29).cuboid(-1.5F, -2.5F, -1.0F, 3.0F, 5.0F, 3.0F, new Dilation(0.0F))
				.uv(31, 29).cuboid(-5.5F, -2.5F, -1.0F, 3.0F, 5.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(2.0F, 1.0F, 0.0F, -0.2618F, 0.0F, 0.0F));

		ModelPartData lf_leg = root.addChild("lf_leg", ModelPartBuilder.create(), ModelTransform.of(3.5F, -0.5F, -1.5F, 0.121F, 0.6003F, 0.212F));

		ModelPartData lower_r1 = lf_leg.addChild("lower_r1", ModelPartBuilder.create().uv(0, 53).cuboid(-11.0F, -2.0F, -2.0F, 12.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(15.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData upper_r1 = lf_leg.addChild("upper_r1", ModelPartBuilder.create().uv(0, 67).cuboid(-1.0F, -1.5F, -1.5F, 12.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData fur_r1 = lf_leg.addChild("fur_r1", ModelPartBuilder.create().uv(42, 61).cuboid(-1.0F, -2.0F, -2.0F, 2.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(6.5147F, -8.4853F, 0.0F, -3.1416F, 0.0F, -2.3562F));

		ModelPartData rf_leg = root.addChild("rf_leg", ModelPartBuilder.create(), ModelTransform.of(-3.5F, -0.5F, -1.5F, 0.121F, -0.6003F, -0.212F));

		ModelPartData lower_r2 = rf_leg.addChild("lower_r2", ModelPartBuilder.create().uv(0, 45).cuboid(-1.0F, -2.0F, -2.0F, 12.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-15.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData upper_r2 = rf_leg.addChild("upper_r2", ModelPartBuilder.create().uv(0, 61).cuboid(-11.0F, -1.5F, -1.5F, 12.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData fur_r2 = rf_leg.addChild("fur_r2", ModelPartBuilder.create().uv(30, 61).cuboid(-1.0F, -2.0F, -2.0F, 2.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-6.5147F, -8.4853F, 0.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData lfm_leg = root.addChild("lfm_leg", ModelPartBuilder.create(), ModelTransform.of(4.0F, -0.5F, 1.0F, 0.0385F, 0.2148F, 0.1787F));

		ModelPartData lower_r3 = lfm_leg.addChild("lower_r3", ModelPartBuilder.create().uv(0, 45).cuboid(-11.0F, -2.0F, -2.0F, 12.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(15.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData upper_r3 = lfm_leg.addChild("upper_r3", ModelPartBuilder.create().uv(0, 61).cuboid(-1.0F, -1.5F, -1.5F, 12.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData fur_r3 = lfm_leg.addChild("fur_r3", ModelPartBuilder.create().uv(30, 61).cuboid(-1.0F, -2.0F, -2.0F, 2.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(6.5147F, -8.4853F, 0.0F, -3.1416F, 0.0F, -2.3562F));

		ModelPartData rfm_leg = root.addChild("rfm_leg", ModelPartBuilder.create(), ModelTransform.of(-4.0F, -0.5F, 1.0F, 0.0385F, -0.2148F, -0.1787F));

		ModelPartData lower_r4 = rfm_leg.addChild("lower_r4", ModelPartBuilder.create().uv(0, 53).cuboid(-1.0F, -2.0F, -2.0F, 12.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-15.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData upper_r4 = rfm_leg.addChild("upper_r4", ModelPartBuilder.create().uv(0, 66).cuboid(-11.0F, -1.5F, -1.5F, 12.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData fur_r4 = rfm_leg.addChild("fur_r4", ModelPartBuilder.create().uv(42, 61).cuboid(-1.0F, -2.0F, -2.0F, 2.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-6.5147F, -8.4853F, 0.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData lbm_leg = root.addChild("lbm_leg", ModelPartBuilder.create(), ModelTransform.of(4.0F, -0.5F, 3.5F, -0.0385F, -0.2148F, 0.1787F));

		ModelPartData lower_r5 = lbm_leg.addChild("lower_r5", ModelPartBuilder.create().uv(0, 53).cuboid(-11.0F, -2.0F, -2.0F, 12.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(15.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData upper_r5 = lbm_leg.addChild("upper_r5", ModelPartBuilder.create().uv(0, 66).cuboid(-1.0F, -1.5F, -1.5F, 12.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData fur_r5 = lbm_leg.addChild("fur_r5", ModelPartBuilder.create().uv(42, 61).cuboid(-1.0F, -2.0F, -2.0F, 2.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(6.5147F, -8.4853F, 0.0F, -3.1416F, 0.0F, -2.3562F));

		ModelPartData rbm_leg = root.addChild("rbm_leg", ModelPartBuilder.create(), ModelTransform.of(-4.0F, -0.5F, 3.5F, -0.0385F, 0.2148F, -0.1787F));

		ModelPartData lower_r6 = rbm_leg.addChild("lower_r6", ModelPartBuilder.create().uv(0, 45).cuboid(-1.0F, -2.0F, -2.0F, 12.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-15.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData upper_r6 = rbm_leg.addChild("upper_r6", ModelPartBuilder.create().uv(0, 61).cuboid(-11.0F, -1.5F, -1.5F, 12.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData fur_r6 = rbm_leg.addChild("fur_r6", ModelPartBuilder.create().uv(30, 61).cuboid(-1.0F, -2.0F, -2.0F, 2.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-6.5147F, -8.4853F, 0.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData lb_leg = root.addChild("lb_leg", ModelPartBuilder.create(), ModelTransform.of(3.5F, -0.5F, 6.0F, -0.121F, -0.6003F, 0.212F));

		ModelPartData lower_r7 = lb_leg.addChild("lower_r7", ModelPartBuilder.create().uv(0, 45).cuboid(-11.0F, -2.0F, -2.0F, 12.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(15.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData upper_r7 = lb_leg.addChild("upper_r7", ModelPartBuilder.create().uv(0, 61).cuboid(-1.0F, -1.5F, -1.5F, 12.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData fur_r7 = lb_leg.addChild("fur_r7", ModelPartBuilder.create().uv(30, 61).cuboid(-1.0F, -2.0F, -2.0F, 2.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(6.5147F, -8.4853F, 0.0F, -3.1416F, 0.0F, -2.3562F));

		ModelPartData rb_leg = root.addChild("rb_leg", ModelPartBuilder.create(), ModelTransform.of(-3.5F, -0.5F, 6.0F, -0.121F, 0.6003F, -0.212F));

		ModelPartData lower_r8 = rb_leg.addChild("lower_r8", ModelPartBuilder.create().uv(0, 53).cuboid(-1.0F, -2.0F, -2.0F, 12.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-15.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData upper_r8 = rb_leg.addChild("upper_r8", ModelPartBuilder.create().uv(0, 66).cuboid(-11.0F, -1.5F, -1.5F, 12.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData fur_r8 = rb_leg.addChild("fur_r8", ModelPartBuilder.create().uv(42, 61).cuboid(-1.0F, -2.0F, -2.0F, 2.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-6.5147F, -8.4853F, 0.0F, 0.0F, 0.0F, -0.7854F));
		return TexturedModelData.of(modelData, 64, 128);
	}

	@Override
	public void setAngles(LivingEntityRenderState livingEntityRenderState) {
		this.getRootPart().traverse().forEach(ModelPart::resetTransform);

		super.setAngles(livingEntityRenderState);
		this.setHeadAngles(livingEntityRenderState.relativeHeadYaw, livingEntityRenderState.pitch);

		this.mandibles.pitch = this.mandibles.pitch + 0.075F * MathHelper.sin(livingEntityRenderState.age * 1.0F * 0.05F);
		this.mandibles.roll = this.mandibles.roll + 0.03F * MathHelper.sin(livingEntityRenderState.age * 1.0F * 0.0457654654F);
		this.mandibles.yaw = this.mandibles.yaw + 0.03F * MathHelper.sin(livingEntityRenderState.age * 1.0F * 0.0656835625F);

		float f = livingEntityRenderState.limbSwingAnimationProgress * 0.6662F;
		float g = livingEntityRenderState.limbSwingAmplitude;
		float h = -(MathHelper.cos(f * 2.0F + 0.0F) * 0.4F) * g;
		float i = -(MathHelper.cos(f * 2.0F + (float) Math.PI) * 0.4F) * g;
		float j = -(MathHelper.cos(f * 2.0F + (float) (Math.PI / 2)) * 0.4F) * g;
		float k = -(MathHelper.cos(f * 2.0F + (float) (Math.PI * 3.0 / 2.0)) * 0.4F) * g;
		float l = Math.abs(MathHelper.sin(f + 0.0F) * 0.4F) * g;
		float m = Math.abs(MathHelper.sin(f + (float) Math.PI) * 0.4F) * g;
		float n = Math.abs(MathHelper.sin(f + (float) (Math.PI / 2)) * 0.4F) * g;
		float o = Math.abs(MathHelper.sin(f + (float) (Math.PI * 3.0 / 2.0)) * 0.4F) * g;
		this.rb_leg.yaw += h;
		this.lb_leg.yaw -= h;
		this.rbm_leg.yaw += i;
		this.lbm_leg.yaw -= i;
		this.rfm_leg.yaw += j;
		this.lfm_leg.yaw -= j;
		this.rf_leg.yaw += k;
		this.lf_leg.yaw -= k;
		this.rb_leg.roll += l;
		this.lb_leg.roll -= l;
		this.rbm_leg.roll += m;
		this.lbm_leg.roll -= m;
		this.rfm_leg.roll += n;
		this.lfm_leg.roll -= n;
		this.rf_leg.roll += o;
		this.lf_leg.roll -= o;
	}

	private void setHeadAngles(float headYaw, float headPitch) {
		headYaw = MathHelper.clamp(headYaw, -25.0F, 25.0F);
		headPitch = MathHelper.clamp(headPitch, -75.0F, 75.0F);

		this.head.yaw = headYaw * (float) (Math.PI / 180.0);
		this.head.pitch = headPitch * (float) (Math.PI / 180.0);
	}
}