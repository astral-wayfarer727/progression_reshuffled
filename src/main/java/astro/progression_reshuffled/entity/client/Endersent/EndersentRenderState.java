package astro.progression_reshuffled.entity.client.Endersent;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.ZombieEntityRenderState;
import net.minecraft.entity.AnimationState;

@Environment(EnvType.CLIENT)
public class EndersentRenderState extends LivingEntityRenderState {
    public float attackTicksLeft;
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState walkAnimationState = new AnimationState();
    public final AnimationState doubleSlamAnimationState = new AnimationState();
    public final AnimationState rightSlamAnimationState = new AnimationState();
    public final AnimationState leftSlamAnimationState = new AnimationState();
}
