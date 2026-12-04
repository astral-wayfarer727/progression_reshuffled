package astro.progression_reshuffled.entity.custom;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import org.jspecify.annotations.Nullable;

import java.util.EnumSet;

public class DeeperIgniteGoal extends Goal {
    private final DeeperEntity deeper;
    private @Nullable LivingEntity target;

    public DeeperIgniteGoal(DeeperEntity deeper) {
        this.deeper = deeper;
        this.setControls(EnumSet.of(Goal.Control.MOVE));
    }

    @Override
    public boolean canStart() {
        LivingEntity livingEntity = this.deeper.getTarget();
        return this.deeper.getFuseSpeed() > 0 || livingEntity != null && this.deeper.squaredDistanceTo(livingEntity) < 9.0;
    }

    @Override
    public void start() {
        this.deeper.getNavigation().stop();
        this.target = this.deeper.getTarget();
    }

    @Override
    public void stop() {
        this.target = null;
    }

    @Override
    public boolean shouldRunEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        if (this.target == null) {
            this.deeper.setFuseSpeed(-1);
        } else if (this.deeper.squaredDistanceTo(this.target) > 78.0) {
            this.deeper.setFuseSpeed(-1);
        } else if (!this.deeper.getVisibilityCache().canSee(this.target)) {
            this.deeper.setFuseSpeed(-1);
        } else {
            this.deeper.setFuseSpeed(1);
        }
    }
}
