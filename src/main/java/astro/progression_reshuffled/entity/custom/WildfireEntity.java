package astro.progression_reshuffled.entity.custom;

import net.minecraft.entity.AnimationState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.BlazeEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.SmallFireballEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.*;

import java.util.EnumSet;

public class WildfireEntity extends HostileEntity {
    private float eyeOffset = 0.5F;
    private int eyeOffsetCooldown;
    public final AnimationState rotationAnimationState = new AnimationState();
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState targetAnimationState = new AnimationState();
    private static final TrackedData<Byte> WILDFIRE_FLAGS = DataTracker.registerData(WildfireEntity.class, TrackedDataHandlerRegistry.BYTE);

    public WildfireEntity(EntityType<? extends WildfireEntity> entityType, World world) {
        super(entityType, world);
        this.setPathfindingPenalty(PathNodeType.WATER, -1.0F);
        this.setPathfindingPenalty(PathNodeType.LAVA, 8.0F);
        this.setPathfindingPenalty(PathNodeType.DANGER_FIRE, 0.0F);
        this.setPathfindingPenalty(PathNodeType.DAMAGE_FIRE, 0.0F);
        this.experiencePoints = 100;
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(WILDFIRE_FLAGS, (byte)0);
    }

    @Override
    public int getLimitPerChunk() {
        return 1;
    }

    private void setupAnimationStates() {
        if (this.getEntityWorld().isClient()) {
            if (this.isAlive()) {
                this.rotationAnimationState.startIfNotRunning(this.age);
            }

            if (this.isFireActive()) {
                this.idleAnimationState.stop();
                this.targetAnimationState.startIfNotRunning(this.age);
            }
            if (!this.isFireActive()) {
                this.targetAnimationState.stop();
                this.idleAnimationState.startIfNotRunning(this.age);
            }
        }
    }

    @Override
    public boolean damage(ServerWorld world, DamageSource source, float amount) {
        if ((source.isIn(DamageTypeTags.IS_PROJECTILE)) && (!this.isFireActive()))  {
            return false;
        }

        return super.damage(world, source, amount);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getEntityWorld().isClient()) {
            this.setupAnimationStates();
        }
    }

    @Override
    public void tickMovement() {
        if (!this.isOnGround() && this.getVelocity().y < 0.0) {
            this.setVelocity(this.getVelocity().multiply(1.0, 0.6, 1.0));
        }

        if (this.getEntityWorld().isClient()) {
            if (this.random.nextInt(24) == 0 && !this.isSilent()) {
                this.getEntityWorld()
                        .playSoundClient(
                                this.getX() + 0.5,
                                this.getY() + 0.5,
                                this.getZ() + 0.5,
                                SoundEvents.ENTITY_BLAZE_BURN,
                                this.getSoundCategory(),
                                1.0F + this.random.nextFloat(),
                                this.random.nextFloat() * 0.7F + 0.3F,
                                false
                        );
            }

            for (int i = 0; i < 2; i++) {
                this.getEntityWorld().addParticleClient(ParticleTypes.LARGE_SMOKE, this.getParticleX(0.5), this.getRandomBodyY(), this.getParticleZ(0.5), 0.0, 0.0, 0.0);
            }
        }

        super.tickMovement();
    }



    //Goals and Attributes
    @Override
    protected void initGoals() {
        this.goalSelector.add(4, new WildfireEntity.ShootFireballGoal(this));
        this.goalSelector.add(5, new GoToWalkTargetGoal(this, 1.0));
        this.goalSelector.add(7, new WanderAroundFarGoal(this, 1.0, 0.0F));
        this.goalSelector.add(8, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(8, new LookAtEntityGoal(this, BlazeEntity.class, 8.0F));
        this.goalSelector.add(8, new LookAroundGoal(this));
        this.targetSelector.add(1, new RevengeGoal(this).setGroupRevenge());
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    public static DefaultAttributeContainer.Builder createWildfireAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.EXPLOSION_KNOCKBACK_RESISTANCE, 1.0)
                .add(EntityAttributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(EntityAttributes.SCALE, 1.33)
                .add(EntityAttributes.ATTACK_DAMAGE, 8.0)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.2F)
                .add(EntityAttributes.FOLLOW_RANGE, 35.0)
                .add(EntityAttributes.MAX_HEALTH, 70.0);
    }



    //Sounds
    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_BLAZE_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_BLAZE_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_BLAZE_DEATH;
    }

    @Override
    public float getSoundPitch() {
        return (this.random.nextFloat() - this.random.nextFloat()) * 0.15F + 0.65F;
    }

    @Override
    public float getBrightnessAtEyes() {
        return 1.0F;
    }



    //Fire Related
    @Override
    public boolean hurtByWater() {
        return true;
    }

    @Override
    public boolean isFireImmune() {
        return true;
    }

    @Override
    public boolean isOnFire() {
        return this.isFireActive();
    }

    public boolean isFireActive() {
        return (this.dataTracker.get(WILDFIRE_FLAGS) & 1) != 0;
    }

    void setFireActive(boolean fireActive) {
        byte b = this.dataTracker.get(WILDFIRE_FLAGS);
        if (fireActive) {
            b = (byte)(b | 1);
        } else {
            b = (byte)(b & -2);
        }

        this.dataTracker.set(WILDFIRE_FLAGS, b);
    }



    //Custom Fireball Goal
    @Override
    protected void mobTick(ServerWorld world) {
        this.eyeOffsetCooldown--;
        if (this.eyeOffsetCooldown <= 0) {
            this.eyeOffsetCooldown = 100;
            this.eyeOffset = (float)this.random.nextTriangular(0.5, 6.891);
        }

        LivingEntity livingEntity = this.getTarget();
        if (livingEntity != null && livingEntity.getEyeY() > this.getEyeY() + this.eyeOffset && this.canTarget(livingEntity)) {
            Vec3d vec3d = this.getVelocity();
            this.setVelocity(this.getVelocity().add(0.0, (0.3F - vec3d.y) * 0.3F, 0.0));
            this.velocityDirty = true;
        }

        super.mobTick(world);
    }

    static class ShootFireballGoal extends Goal {
        private final WildfireEntity wildfire;
        private int fireballsFired;
        private int fireballCooldown;
        private int targetNotVisibleTicks;

        public ShootFireballGoal(WildfireEntity wildfire) {
            this.wildfire = wildfire;
            this.setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
        }

        @Override
        public boolean canStart() {
            LivingEntity livingEntity = this.wildfire.getTarget();
            return livingEntity != null && livingEntity.isAlive() && this.wildfire.canTarget(livingEntity);
        }

        @Override
        public void start() {
            this.fireballsFired = 0;
        }

        @Override
        public void stop() {
            this.wildfire.setFireActive(false);
            this.targetNotVisibleTicks = 0;
        }

        @Override
        public boolean shouldRunEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            this.fireballCooldown--;
            LivingEntity livingEntity = this.wildfire.getTarget();
            if (livingEntity != null) {
                boolean bl = this.wildfire.getVisibilityCache().canSee(livingEntity);
                if (bl) {
                    this.targetNotVisibleTicks = 0;
                } else {
                    this.targetNotVisibleTicks++;
                }

                double d = this.wildfire.squaredDistanceTo(livingEntity);
                if (d < 6.0) {
                    if (!bl) {
                        return;
                    }

                    if (this.fireballCooldown <= 0) {
                        this.fireballCooldown = 10;
                        this.wildfire.tryAttack(getServerWorld(this.wildfire), livingEntity);
                    }

                    this.wildfire.getMoveControl().moveTo(livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), 1.25);
                } else if (d < this.getFollowRange() * this.getFollowRange() && bl) {
                    double e = livingEntity.getX() - this.wildfire.getX();
                    double f = livingEntity.getBodyY(0.5) - this.wildfire.getBodyY(0.5);
                    double g = livingEntity.getZ() - this.wildfire.getZ();
                    if (this.fireballCooldown <= 0) {
                        this.fireballsFired++;
                        if (this.fireballsFired == 1) {
                            this.fireballCooldown = 40;
                            this.wildfire.setFireActive(true);
                        } else if (this.fireballsFired <= 6) {
                            this.fireballCooldown = 5;
                        } else {
                            this.fireballCooldown = 60;
                            this.fireballsFired = 0;
                            this.wildfire.setFireActive(false);
                        }

                        if (this.fireballsFired > 1) {
                            double h = Math.sqrt(Math.sqrt(d)) * 0.5;
                            if (!this.wildfire.isSilent()) {
                                this.wildfire.getEntityWorld().syncWorldEvent(null, WorldEvents.BLAZE_SHOOTS, this.wildfire.getBlockPos(), 0);
                            }

                            for (int i = 0; i < 1; i++) {
                                Vec3d vec3d = new Vec3d(this.wildfire.getRandom().nextTriangular(e, 0.625 * h), f, this.wildfire.getRandom().nextTriangular(g, 0.625 * h));
                                SmallFireballEntity smallFireballEntity = new SmallFireballEntity(this.wildfire.getEntityWorld(), this.wildfire, vec3d.normalize());
                                smallFireballEntity.setPosition(smallFireballEntity.getX(), this.wildfire.getBodyY(0.6) + 0.6, smallFireballEntity.getZ());
                                this.wildfire.getEntityWorld().spawnEntity(smallFireballEntity);
                            }
                        }
                    }

                    this.wildfire.getLookControl().lookAt(livingEntity, 10.0F, 10.0F);
                } else if (this.targetNotVisibleTicks < 5) {
                    this.wildfire.getMoveControl().moveTo(livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), 1.0);
                }

                super.tick();
            }
        }

        private double getFollowRange() {
            return this.wildfire.getAttributeValue(EntityAttributes.FOLLOW_RANGE);
        }
    }
}