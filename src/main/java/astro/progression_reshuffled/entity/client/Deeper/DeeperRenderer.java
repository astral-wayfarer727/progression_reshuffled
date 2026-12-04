package astro.progression_reshuffled.entity.client.Deeper;

import astro.progression_reshuffled.ProgressionReshuffled;
import astro.progression_reshuffled.entity.client.ModEntityModelLayers;
import astro.progression_reshuffled.entity.custom.DeeperEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class DeeperRenderer extends MobEntityRenderer<DeeperEntity, DeeperRenderState, DeeperModel> {

    private static final Identifier TEXTURE = Identifier.of(ProgressionReshuffled.MOD_ID, "textures/entity/deeper/deeper.png");

    public DeeperRenderer(EntityRendererFactory.Context context) {
        super(context, new DeeperModel(context.getPart(ModEntityModelLayers.DEEPER)), 0.825F);
    }

    @Override
    public DeeperRenderState createRenderState() {
        return new DeeperRenderState();
    }

    protected void scale(DeeperRenderState deeperRenderState, MatrixStack matrixStack) {
        float f = deeperRenderState.fuseTime;
        float g = 1.0F + MathHelper.sin(f * 175.0F) * f * 0.015F;
        f = MathHelper.clamp(f, 0.0F, 1.0F);
        f *= f;
        f *= f;
        float h = (1.0F + f * 0.5F) * g;
        float i = (1.0F + f * 0.15F) / g;
        matrixStack.scale(h, i, h);
    }

    protected float getAnimationCounter(DeeperRenderState deeperRenderState) {
        float f = deeperRenderState.fuseTime;
        return (int)(f * 20.0F) % 2 == 0 ? 0.0F : MathHelper.clamp(f, 0.5F, 1.0F);
    }

    @Override
    public void render(DeeperRenderState deeperRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) {
        super.render(deeperRenderState, matrixStack, orderedRenderCommandQueue, cameraRenderState);
    }

    public void updateRenderState(DeeperEntity deeperEntity, DeeperRenderState deeperRenderState, float f) {
        super.updateRenderState(deeperEntity, deeperRenderState, f);
        deeperRenderState.fuseTime = deeperEntity.getLerpedFuseTime(f);
        deeperRenderState.charged = deeperEntity.isCharged();
        deeperRenderState.idleAnimationState.copyFrom(deeperEntity.idleAnimationState);
    }

    @Override
    public Identifier getTexture(DeeperRenderState deeperRenderState) {
            return TEXTURE;
    }
}
