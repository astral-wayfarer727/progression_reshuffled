package astro.progression_reshuffled.entity.client.Tarantula;

import astro.progression_reshuffled.ProgressionReshuffled;
import astro.progression_reshuffled.entity.client.ModEntityModelLayers;
import astro.progression_reshuffled.entity.custom.TarantulaEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.feature.SpiderEyesFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.SpiderEntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class TarantulaRenderer extends MobEntityRenderer<TarantulaEntity, LivingEntityRenderState, TarantulaModel> {
    private static final Identifier TEXTURE = Identifier.of(ProgressionReshuffled.MOD_ID, "textures/entity/tarantula/tarantula.png");

    public TarantulaRenderer(EntityRendererFactory.Context context) {
        super(context, new TarantulaModel(context.getPart(ModEntityModelLayers.TARANTULA)), 1.0F);
        this.addFeature(new TarantulaEyesFeatureRenderer<>(this));
    }

    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    protected float getLyingPositionRotationDegrees() {
        return 180.0F;
    }

    @Override
    public Identifier getTexture(LivingEntityRenderState state) {
        return TEXTURE;
    }

    public void updateRenderState(TarantulaEntity tarantulaEntity, LivingEntityRenderState livingEntityRenderState, float f) {
        super.updateRenderState(tarantulaEntity, livingEntityRenderState, f);
    }
}
