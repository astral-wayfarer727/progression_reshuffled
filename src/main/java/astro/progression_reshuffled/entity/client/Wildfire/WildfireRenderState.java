package astro.progression_reshuffled.entity.client.Wildfire;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.AnimationState;

@Environment(EnvType.CLIENT)
public class WildfireRenderState extends LivingEntityRenderState {
    public boolean isFireActive;
    public final AnimationState rotationAnimationState = new AnimationState();
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState targetAnimationState = new AnimationState();
}
