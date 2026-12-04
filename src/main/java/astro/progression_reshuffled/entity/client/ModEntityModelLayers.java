package astro.progression_reshuffled.entity.client;

import astro.progression_reshuffled.ProgressionReshuffled;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class ModEntityModelLayers {
    public static final EntityModelLayer DEEPER = new EntityModelLayer(Identifier.of(ProgressionReshuffled.MOD_ID, "deeper"), "deeper");
    public static final EntityModelLayer TARANTULA = new EntityModelLayer(Identifier.of(ProgressionReshuffled.MOD_ID, "tarantula"), "tarantula");
    public static final EntityModelLayer WILDFIRE = new EntityModelLayer(Identifier.of(ProgressionReshuffled.MOD_ID, "wildfire"), "wildfire");
    public static final EntityModelLayer REVENANT = new EntityModelLayer(Identifier.of(ProgressionReshuffled.MOD_ID, "revenant"), "revenant");
    public static final EntityModelLayer ENDERSENT = new EntityModelLayer(Identifier.of(ProgressionReshuffled.MOD_ID, "endersent"), "endersent");
}
