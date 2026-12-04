package astro.progression_reshuffled.entity.client.Endersent;

import astro.progression_reshuffled.ProgressionReshuffled;
import astro.progression_reshuffled.entity.client.Endersent.EndersentModel;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.feature.EyesFeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class EndersentEyesFeatureRenderer<M extends EndersentModel> extends EyesFeatureRenderer<EndersentRenderState, M> {
    private static final RenderLayer EYES = RenderLayers.eyes(Identifier.of(ProgressionReshuffled.MOD_ID, "textures/entity/endersent/endersent_eyes.png"));

    public EndersentEyesFeatureRenderer(FeatureRendererContext<EndersentRenderState, M> featureRendererContext) {
        super(featureRendererContext);
    }

    @Override
    public RenderLayer getEyesTexture() {
        return EYES;
    }
}
