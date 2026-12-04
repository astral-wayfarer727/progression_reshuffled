package astro.progression_reshuffled.entity.client.Endersent;

import astro.progression_reshuffled.ProgressionReshuffled;
import astro.progression_reshuffled.entity.client.ModEntityModelLayers;
import astro.progression_reshuffled.entity.client.Tarantula.TarantulaEyesFeatureRenderer;
import astro.progression_reshuffled.entity.client.Tarantula.TarantulaModel;
import astro.progression_reshuffled.entity.custom.EndersentEntity;
import astro.progression_reshuffled.entity.custom.TarantulaEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class EndersentRenderer extends MobEntityRenderer<EndersentEntity, EndersentRenderState, EndersentModel> {
    private static final Identifier TEXTURE = Identifier.of(ProgressionReshuffled.MOD_ID, "textures/entity/endersent/endersent.png");

    public EndersentRenderer(EntityRendererFactory.Context context) {
        super(context, new EndersentModel(context.getPart(ModEntityModelLayers.ENDERSENT)), 1.0F);
        this.addFeature(new EndersentEyesFeatureRenderer<>(this));
    }

    public EndersentRenderState createRenderState() {
        return new EndersentRenderState();
    }

    @Override
    public Identifier getTexture(EndersentRenderState state) {
        return TEXTURE;
    }

    public void updateRenderState(EndersentEntity endersentEntity, EndersentRenderState endersentRenderState, float f) {
        super.updateRenderState(endersentEntity, endersentRenderState, f);
        endersentRenderState.attackTicksLeft = endersentEntity.getAttackTicksLeft() > 0.0F ? endersentEntity.getAttackTicksLeft() - f : 0.0F;
        endersentRenderState.idleAnimationState.copyFrom(endersentEntity.idleAnimationState);
        endersentRenderState.walkAnimationState.copyFrom(endersentEntity.walkAnimationState);
    }
}
