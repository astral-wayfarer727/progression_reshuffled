package astro.progression_reshuffled.entity.client.Revenant;

import astro.progression_reshuffled.ProgressionReshuffled;
import astro.progression_reshuffled.entity.client.ModEntityModelLayers;
import astro.progression_reshuffled.entity.custom.RevenantEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class RevenantRenderer extends MobEntityRenderer<RevenantEntity, RevenantRenderState, RevenantModel<RevenantRenderState>> {

    private static final Identifier TEXTURE = Identifier.of(ProgressionReshuffled.MOD_ID, "textures/entity/revenant/revenant.png");

    public RevenantRenderer(EntityRendererFactory.Context context) {
        super(context, new RevenantModel<>(context.getPart(ModEntityModelLayers.REVENANT)), 0.55F);
    }

    @Override
    public RevenantRenderState createRenderState() {
        return new RevenantRenderState();
    }

    @Override
    public void updateRenderState(RevenantEntity revenantEntity, RevenantRenderState revenantRenderState, float f) {
        super.updateRenderState(revenantEntity, revenantRenderState, f);
        revenantRenderState.attacking = revenantEntity.isAttacking();
    }

    @Override
    public Identifier getTexture(RevenantRenderState revenantRenderState) {
        return TEXTURE;
    }
}
