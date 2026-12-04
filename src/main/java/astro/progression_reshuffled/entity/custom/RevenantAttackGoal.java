package astro.progression_reshuffled.entity.custom;

import net.minecraft.entity.ai.goal.MeleeAttackGoal;

public class RevenantAttackGoal extends MeleeAttackGoal {
    private final RevenantEntity revenant;
    private int ticks;

    public RevenantAttackGoal(RevenantEntity revenant, double speed, boolean pauseWhenMobIdle) {
        super(revenant, speed, pauseWhenMobIdle);
        this.revenant = revenant;
    }

    @Override
    public void start() {
        super.start();
        this.ticks = 0;
    }

    @Override
    public void stop() {
        super.stop();
        this.revenant.setAttacking(false);
    }

    @Override
    public void tick() {
        super.tick();
        this.ticks++;
        if (this.ticks >= 5 && this.getCooldown() < this.getMaxCooldown() / 2) {
            this.revenant.setAttacking(true);
        } else {
            this.revenant.setAttacking(false);
        }
    }
}
