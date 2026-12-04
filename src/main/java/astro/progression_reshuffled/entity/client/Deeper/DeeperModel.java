// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

package astro.progression_reshuffled.entity.client.Deeper;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class DeeperModel extends EntityModel<DeeperRenderState> {
    private final ModelPart root;
    private final ModelPart torso;
    private final ModelPart rf_leg;
    private final ModelPart lf_leg;
    private final ModelPart rb_leg;
    private final ModelPart lb_leg;

    private final Animation idleAnimation;

    public DeeperModel(ModelPart root) {
        super(root);
        this.root = root.getChild("root");
        this.torso = this.root.getChild("torso");
        this.rf_leg = this.root.getChild("rf_leg");
        this.lf_leg = this.root.getChild("lf_leg");
        this.rb_leg = this.root.getChild("rb_leg");
        this.lb_leg = this.root.getChild("lb_leg");

        this.idleAnimation = DeeperAnimations.IDLE.createAnimation(root);
    }
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData root = modelPartData.addChild("root", ModelPartBuilder.create(), ModelTransform.origin(4.0F, 20.5F, 6.5F));

        ModelPartData torso = root.addChild("torso", ModelPartBuilder.create().uv(10, 36).cuboid(-6.0F, -12.0F, -6.0F, 12.0F, 6.0F, 12.0F, new Dilation(0.5F))
                .uv(0, 0).cuboid(-6.0F, -12.0F, -6.0F, 12.0F, 24.0F, 12.0F, new Dilation(0.0F)), ModelTransform.origin(-4.0F, -14.5F, -6.5F));

        ModelPartData rf_leg = root.addChild("rf_leg", ModelPartBuilder.create().uv(36, 4).cuboid(-3.0F, 0.0F, -3.0F, 6.0F, 3.0F, 5.0F, new Dilation(0.5F))
                .uv(0, 36).cuboid(-3.0F, 0.0F, -3.0F, 6.0F, 7.0F, 5.0F, new Dilation(0.0F)), ModelTransform.origin(-8.0F, -3.5F, -12.5F));

        ModelPartData lf_leg = root.addChild("lf_leg", ModelPartBuilder.create().uv(36, 4).cuboid(-3.0F, 0.0F, -3.0F, 6.0F, 3.0F, 5.0F, new Dilation(0.5F))
                .uv(0, 36).cuboid(-3.0F, 0.0F, -3.0F, 6.0F, 7.0F, 5.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -3.5F, -12.5F));

        ModelPartData rb_leg = root.addChild("rb_leg", ModelPartBuilder.create().uv(36, 4).cuboid(-3.0F, 0.0F, -2.0F, 6.0F, 3.0F, 5.0F, new Dilation(0.5F))
                .uv(0, 36).cuboid(-3.0F, 0.0F, -2.0F, 6.0F, 7.0F, 5.0F, new Dilation(0.0F)), ModelTransform.origin(-8.0F, -3.5F, -0.5F));

        ModelPartData lb_leg = root.addChild("lb_leg", ModelPartBuilder.create().uv(36, 4).cuboid(-3.0F, 0.0F, -2.0F, 6.0F, 3.0F, 5.0F, new Dilation(0.5F))
                .uv(0, 36).cuboid(-3.0F, 0.0F, -2.0F, 6.0F, 7.0F, 5.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -3.5F, -0.5F));
        return TexturedModelData.of(modelData, 64, 64);
    }
    @Override
    public void setAngles(DeeperRenderState deeperRenderState) {
        this.getRootPart().traverse().forEach(ModelPart::resetTransform);

        super.setAngles(deeperRenderState);
        this.setHeadAngles(deeperRenderState.relativeHeadYaw, deeperRenderState.pitch);

        float f = deeperRenderState.limbSwingAmplitude;
        float g = deeperRenderState.limbSwingAnimationProgress;
        this.lb_leg.pitch = MathHelper.cos(g * 0.6662F) * 1.4F * f;
        this.rb_leg.pitch = MathHelper.cos(g * 0.6662F + (float) Math.PI) * 1.4F * f;
        this.lf_leg.pitch = MathHelper.cos(g * 0.6662F + (float) Math.PI) * 1.4F * f;
        this.rf_leg.pitch = MathHelper.cos(g * 0.6662F) * 1.4F * f;
        this.rf_leg.yaw = 0.0F;
        this.lf_leg.yaw = 0.0F;
        this.rb_leg.yaw = 0.0F;
        this.lb_leg.yaw = 0.0F;

        this.idleAnimation.apply(deeperRenderState.idleAnimationState, deeperRenderState.age);
    }

    private void setHeadAngles(float headYaw, float headPitch) {
        headYaw = MathHelper.clamp(headYaw, -15.0F, 15.0F);
        headPitch = MathHelper.clamp(headPitch, -10.0F, 10.0F);

        this.torso.yaw = headYaw * (float) (Math.PI / 180.0);
        this.torso.pitch = headPitch * (float) (Math.PI / 180.0);
    }
}