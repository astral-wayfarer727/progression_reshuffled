package astro.progression_reshuffled.entity.client.Revenant;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.ZombieEntityRenderState;

@Environment(EnvType.CLIENT)
public class RevenantRenderState extends ZombieEntityRenderState {
    public boolean attacking;
}
