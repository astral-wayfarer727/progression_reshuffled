package astro.progression_reshuffled;

import astro.progression_reshuffled.block.AdvancedFurnaceScreen;
import astro.progression_reshuffled.entity.ModEntities;
import astro.progression_reshuffled.entity.client.Deeper.DeeperModel;
import astro.progression_reshuffled.entity.client.Deeper.DeeperRenderer;
import astro.progression_reshuffled.entity.client.Endersent.EndersentModel;
import astro.progression_reshuffled.entity.client.Endersent.EndersentRenderer;
import astro.progression_reshuffled.entity.client.ModEntityModelLayers;
import astro.progression_reshuffled.entity.client.Revenant.RevenantModel;
import astro.progression_reshuffled.entity.client.Revenant.RevenantRenderer;
import astro.progression_reshuffled.entity.client.Tarantula.TarantulaModel;
import astro.progression_reshuffled.entity.client.Tarantula.TarantulaRenderer;
import astro.progression_reshuffled.entity.client.Wildfire.WildfireModel;
import astro.progression_reshuffled.entity.client.Wildfire.WildfireRenderer;
import astro.progression_reshuffled.entity.client.WildfireShield.WildfireShieldModel;
import astro.progression_reshuffled.entity.client.WildfireShield.WildfireShieldRenderer;
import astro.progression_reshuffled.util.PRScreenHandlers;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.render.item.model.special.SpecialModelTypes;
import net.minecraft.util.Identifier;

public class PRClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HandledScreens.register(PRScreenHandlers.ADVANCED_FURNACE_SCREEN_HANDLER, AdvancedFurnaceScreen::new);

        EntityModelLayerRegistry.registerModelLayer(ModEntityModelLayers.DEEPER, DeeperModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.DEEPER, DeeperRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(ModEntityModelLayers.TARANTULA, TarantulaModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.TARANTULA, TarantulaRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(ModEntityModelLayers.WILDFIRE, WildfireModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.WILDFIRE, WildfireRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(ModEntityModelLayers.REVENANT, RevenantModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.REVENANT, RevenantRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(ModEntityModelLayers.ENDERSENT, EndersentModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.ENDERSENT, EndersentRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(WildfireShieldModel.WILDFIRE_SHIELD, WildfireShieldModel::getTexturedModelData);
        SpecialModelTypes.ID_MAPPER.put(Identifier.of(ProgressionReshuffled.MOD_ID, "wildfire_shield_model"), WildfireShieldRenderer.Unbaked.CODEC);
    }
}
