package astro.progression_reshuffled.entity.client.Deeper;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.CreeperEntityRenderState;
import net.minecraft.entity.AnimationState;

@Environment(EnvType.CLIENT)
public class DeeperRenderState extends CreeperEntityRenderState {
    public final AnimationState idleAnimationState = new AnimationState();
}
