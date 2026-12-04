package astro.progression_reshuffled.entity.client.Wildfire;

import astro.progression_reshuffled.ProgressionReshuffled;
import astro.progression_reshuffled.entity.client.ModEntityModelLayers;
import astro.progression_reshuffled.entity.custom.WildfireEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

@Environment(EnvType.CLIENT)
public class WildfireRenderer extends MobEntityRenderer<WildfireEntity, WildfireRenderState, WildfireModel> {
    private static final Identifier TEXTURE = Identifier.of(ProgressionReshuffled.MOD_ID, "textures/entity/wildfire/wildfire.png");

    public WildfireRenderer(EntityRendererFactory.Context context) {
        super(context, new WildfireModel(context.getPart(ModEntityModelLayers.WILDFIRE)), 0.7F);
    }

    protected int getBlockLight(WildfireEntity wildfireEntity, BlockPos blockPos) {
        return 15;
    }

    @Override
    public Identifier getTexture(WildfireRenderState state) {
        return TEXTURE;
    }

    public WildfireRenderState createRenderState() {
        return new WildfireRenderState();
    }

    @Override
    public void updateRenderState(WildfireEntity wildfireEntity, WildfireRenderState wildfireRenderState, float f) {
        super.updateRenderState(wildfireEntity, wildfireRenderState, f);
        wildfireRenderState.isFireActive = wildfireEntity.isFireActive();
        wildfireRenderState.rotationAnimationState.copyFrom(wildfireEntity.rotationAnimationState);
        wildfireRenderState.idleAnimationState.copyFrom(wildfireEntity.idleAnimationState);
        wildfireRenderState.targetAnimationState.copyFrom(wildfireEntity.targetAnimationState);
    }
}
