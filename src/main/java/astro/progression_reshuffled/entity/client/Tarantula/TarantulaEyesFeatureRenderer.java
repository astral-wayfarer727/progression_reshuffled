package astro.progression_reshuffled.entity.client.Tarantula;

import astro.progression_reshuffled.ProgressionReshuffled;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.feature.EyesFeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class TarantulaEyesFeatureRenderer<M extends TarantulaModel> extends EyesFeatureRenderer<LivingEntityRenderState, M> {
    private static final RenderLayer EYES = RenderLayers.eyes(Identifier.of(ProgressionReshuffled.MOD_ID, "textures/entity/tarantula/tarantula_eyes.png"));

    public TarantulaEyesFeatureRenderer(FeatureRendererContext<LivingEntityRenderState, M> featureRendererContext) {
        super(featureRendererContext);
    }

    @Override
    public RenderLayer getEyesTexture() {
        return EYES;
    }
}
