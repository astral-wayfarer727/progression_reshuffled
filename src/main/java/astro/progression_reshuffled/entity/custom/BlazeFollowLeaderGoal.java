package astro.progression_reshuffled.entity.custom;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.mob.BlazeEntity;

import java.util.List;

public class BlazeFollowLeaderGoal extends Goal {
    private final BlazeEntity blaze;
    private final Class<? extends LivingEntity> leaderClass;
    private LivingEntity leader;
    private final double speed;
    private final float maxDistance;
    private final float minDistance;
    private int delay;

    public BlazeFollowLeaderGoal(BlazeEntity blaze, Class<? extends LivingEntity> leaderClass, double speed, float maxDistance, float minDistance) {
        this.blaze = blaze;
        this.leaderClass = leaderClass;
        this.speed = speed;
        this.maxDistance = maxDistance;
        this.minDistance = minDistance;
    }

    @Override
    public boolean canStart() {
        List<? extends LivingEntity> list = this.blaze.getEntityWorld().getEntitiesByClass(this.leaderClass, this.blaze.getBoundingBox().expand(this.maxDistance), entity -> true);
        if (list.isEmpty()) {
            return false;
        } else {
            this.leader = list.getFirst();
            return true;
        }
    }

    @Override
    public boolean shouldContinue() {
        return this.leader != null && this.leader.isAlive() && this.blaze.squaredDistanceTo(this.leader) <= (double) (this.maxDistance * this.maxDistance);
    }

    @Override
    public void start() {
        this.delay = 0;
    }

    @Override
    public void stop() {
        this.leader = null;
        this.blaze.getNavigation().stop();
    }

    @Override
    public void tick() {
        if (--this.delay <= 0) {
            this.delay = this.getTickCount(10);
            if (this.blaze.squaredDistanceTo(this.leader) > (double)(this.minDistance * this.minDistance)) {
                this.blaze.getNavigation().startMovingTo(this.leader, this.speed);
            } else {
                this.blaze.getNavigation().stop();
            }
        }
    }
}