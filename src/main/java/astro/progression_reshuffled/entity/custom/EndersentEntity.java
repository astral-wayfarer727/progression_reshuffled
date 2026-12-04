package astro.progression_reshuffled.entity.custom;

import astro.progression_reshuffled.util.PRSound;
import net.minecraft.block.BlockState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttackRangeComponent;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.Angerable;
import net.minecraft.entity.mob.EndermiteEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.potion.Potions;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Identifier;
import net.minecraft.util.TimeHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;

import java.util.EnumSet;

public class EndersentEntity extends HostileEntity implements Angerable {
    private static final double ATTACK_RANGE = Math.sqrt(2.04F) + 0.925F;
    private static final Identifier ATTACKING_SPEED_MODIFIER_ID = Identifier.ofVanilla("attacking");
    private static final EntityAttributeModifier ATTACKING_SPEED_BOOST = new EntityAttributeModifier(
            ATTACKING_SPEED_MODIFIER_ID, 0.125F, EntityAttributeModifier.Operation.ADD_VALUE
    );
    private static final TrackedData<Boolean> ANGRY = DataTracker.registerData(EndersentEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    private static final TrackedData<Boolean> ATTACKING = DataTracker.registerData(EndersentEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    private static final UniformIntProvider ANGER_TIME_RANGE = TimeHelper.betweenSeconds(20, 39);
    private int ageWhenTargetSet;
    private long angerEndTime;
    private @Nullable LazyEntityReference<LivingEntity> angryAt;
    boolean isPlayerStaring(PlayerEntity player) {
        return !LivingEntity.NOT_WEARING_GAZE_DISGUISE_PREDICATE.test(player) ? false : this.isEntityLookingAtMe(player, 0.025, true, false, this.getEyeY());
    }
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState walkAnimationState = new AnimationState();

    public EndersentEntity(EntityType<? extends EndersentEntity> entityType, World world) {
        super(entityType, world);
        this.setPathfindingPenalty(PathNodeType.WATER, -1.0F);
        this.experiencePoints = 300;
    }

    @Override
    public void tick() {
        super.tick();

        if (this.getEntityWorld().isClient()) {
            this.setupAnimationStates();
        }
    }

    private void setupAnimationStates() {
        if (!this.isMovingHorizontally()) {
            this.idleAnimationState.startIfNotRunning(this.age);
        }
    }

    @Override
    public void tickMovement() {
        if (this.getEntityWorld().isClient()) {
            for (int i = 0; i < 2; i++) {
                this.getEntityWorld()
                        .addParticleClient(
                                ParticleTypes.PORTAL,
                                this.getParticleX(0.5),
                                this.getRandomBodyY() - 0.25,
                                this.getParticleZ(0.5),
                                (this.random.nextDouble() - 0.5) * 2.0,
                                -this.random.nextDouble(),
                                (this.random.nextDouble() - 0.5) * 2.0
                        );
            }
        }
        if (this.attackTicksLeft > 0) {
            this.attackTicksLeft--;
        }

        this.jumping = false;
        if (!this.getEntityWorld().isClient()) {
            this.tickAngerLogic((ServerWorld)this.getEntityWorld(), true);
        }

        super.tickMovement();
    }

    @Override
    protected void mobTick(ServerWorld world) {
        if (world.isDay() && this.age >= this.ageWhenTargetSet + 600) {
            float f = this.getBrightnessAtEyes();
            if (f > 0.5F && world.isSkyVisible(this.getBlockPos()) && this.random.nextFloat() * 30.0F < (f - 0.4F) * 2.0F) {
                this.setTarget(null);
                this.teleportRandomly();
            }
        }

        super.mobTick(world);
    }

    @Override
    public int getLimitPerChunk() {
        return 1;
    }

    public boolean isInAttackRange(LivingEntity entity) {
        AttackRangeComponent attackRangeComponent = this.getActiveOrMainHandStack().get(DataComponentTypes.ATTACK_RANGE);
        double d;
        double e;
        if (attackRangeComponent == null) {
            d = ATTACK_RANGE;
            e = 0.0;
        } else {
            d = attackRangeComponent.getEffectiveMaxRange(this);
            e = attackRangeComponent.getEffectiveMinRange(this);
        }

        Box box = entity.getBoundingBox();
        return this.getAttackBox(d).intersects(box) && (e <= 0.0 || !this.getAttackBox(e).intersects(box));
    }



    //Goals and Attributes
    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new EndersentEntity.ChasePlayerGoal(this));
        this.goalSelector.add(2, new SlowAttackGoal(this, 1.0, true));
        this.goalSelector.add(7, new WanderAroundFarGoal(this, 1.0, 0.0F));
        this.goalSelector.add(8, new LookAtEntityGoal(this, PlayerEntity.class, 24.0F));
        this.goalSelector.add(8, new LookAroundGoal(this));
        this.targetSelector.add(1, new EndersentEntity.TeleportTowardsPlayerGoal(this, this::shouldAngerAt));
        this.targetSelector.add(2, new RevengeGoal(this));
        this.targetSelector.add(3, new ActiveTargetGoal<>(this, EndermiteEntity.class, true, false));
        this.targetSelector.add(4, new UniversalAngerGoal<>(this, false));
    }

    public static DefaultAttributeContainer.Builder createEndersentAttributes() {
        return EndersentEntity.createHostileAttributes()
                .add(EntityAttributes.MAX_HEALTH, 100.0)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.2F)
                .add(EntityAttributes.ATTACK_DAMAGE, 10.0)
                .add(EntityAttributes.ENTITY_INTERACTION_RANGE, 6.0)
                .add(EntityAttributes.ATTACK_SPEED, 12.0)
                .add(EntityAttributes.ATTACK_KNOCKBACK, 6.0)
                .add(EntityAttributes.SAFE_FALL_DISTANCE, 9.0)
                .add(EntityAttributes.FOLLOW_RANGE, 96)
                .add(EntityAttributes.STEP_HEIGHT, 2.1);
    }



    //Data Related
    @Override
    public void setTarget(@Nullable LivingEntity target) {
        super.setTarget(target);
        EntityAttributeInstance entityAttributeInstance = this.getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
        if (target == null) {
            this.ageWhenTargetSet = 0;
            this.dataTracker.set(ANGRY, false);
            entityAttributeInstance.removeModifier(ATTACKING_SPEED_MODIFIER_ID);
        } else {
            this.ageWhenTargetSet = this.age;
            this.dataTracker.set(ANGRY, true);
            if (!entityAttributeInstance.hasModifier(ATTACKING_SPEED_MODIFIER_ID)) {
                entityAttributeInstance.addTemporaryModifier(ATTACKING_SPEED_BOOST);
            }
        }
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(ANGRY, false);
        builder.add(ATTACKING, false);
    }

    public void setAttacking(boolean attacking) {
        this.dataTracker.set(ATTACKING, attacking);
    }

    @Override
    public boolean isAttacking() {
        return this.dataTracker.get(ATTACKING);
    }

    private float getAttackDamage() {
        return (float)this.getAttributeValue(EntityAttributes.ATTACK_DAMAGE);
    }

    @Override
    public boolean tryAttack(ServerWorld world, Entity target) {
        this.attackTicksLeft = 10;
        world.sendEntityStatus(this, EntityStatuses.PLAY_ATTACK_SOUND);
        float f = (float)this.getAttributeValue(EntityAttributes.ATTACK_DAMAGE);
        ItemStack itemStack = this.getWeaponStack();
        assert itemStack != null;
        DamageSource damageSource = itemStack.getDamageSource(this, () -> this.getDamageSources().mobAttack(this));
        f = EnchantmentHelper.getDamage(world, itemStack, target, damageSource, f);
        f += itemStack.getItem().getBonusAttackDamage(target, f, damageSource);
        Vec3d vec3d = target.getVelocity();
        boolean bl = target.damage(world, damageSource, f);
        if (bl) {
            this.knockbackTarget(target, this.getAttackKnockbackAgainst(target, damageSource), vec3d);
            if (target instanceof LivingEntity livingEntity) {
                itemStack.postHit(livingEntity, this);
            }

            EnchantmentHelper.onTargetDamaged(world, target, damageSource);
            this.onAttacking(target);
            this.playAttackSound();
        }

        this.useAttackEnchantmentEffects();
        return bl;
    }

    private int attackTicksLeft;

    public int getAttackTicksLeft() {
        return this.attackTicksLeft;
    }

    @Override
    public void handleStatus(byte status) {
        if (status == EntityStatuses.PLAY_ATTACK_SOUND) {
            this.attackTicksLeft = 10;
            this.playSound(SoundEvents.ENTITY_IRON_GOLEM_ATTACK, 1.0F, 0.5F);
        } else {
            super.handleStatus(status);
        }
    }

    @Override
    public void chooseRandomAngerTime() {
        this.setAngerDuration(ANGER_TIME_RANGE.get(this.random));
    }

    @Override
    public void setAngerEndTime(long angerEndTime) {
        this.angerEndTime = angerEndTime;
    }

    @Override
    public long getAngerEndTime() {
        return this.angerEndTime;
    }

    @Override
    public void setAngryAt(@Nullable LazyEntityReference<LivingEntity> angryAt) {
        this.angryAt = angryAt;
    }

    @Override
    public @Nullable LazyEntityReference<LivingEntity> getAngryAt() {
        return this.angryAt;
    }

    @Override
    protected void writeCustomData(WriteView view) {
        super.writeCustomData(view);
        this.writeAngerToData(view);
    }

    @Override
    protected void readCustomData(ReadView view) {
        super.readCustomData(view);
        this.readAngerFromData(this.getEntityWorld(), view);
    }



    //Sounds
    @Override
    protected SoundEvent getAmbientSound() {
        return this.isAngry() ? PRSound.ENDERSENT_ANGRY : PRSound.ENDERSENT_IDLE;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return PRSound.ENDERSENT_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return PRSound.ENDERSENT_DEATH;
    }

    @Override
    protected float getSoundVolume() {
        return 4.0F;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(PRSound.ENDERSENT_STEP, 4.0F, 1.0F);
    }

    @Override
    protected float calculateNextStepSoundDistance() {
        return this.distanceTraveled + 2.025F;
    }



    //Damaging, Custom Goals, Etc
    @Override
    public boolean damage(ServerWorld world, DamageSource source, float amount) {
        if (this.isInvulnerableTo(world, source)) {
            return false;
        }

        PotionEntity potionEntity2 = source.getSource() instanceof PotionEntity potionEntity ? potionEntity : null;
        if (!source.isIn(DamageTypeTags.IS_PROJECTILE) && potionEntity2 == null) {
            boolean bl = super.damage(world, source, amount);
            if (!(source.getAttacker() instanceof LivingEntity) && this.random.nextInt(10) != 0) {
                this.teleportRandomly();
            }

            return bl;
        } else {
            boolean bl = potionEntity2 != null && this.damageFromPotion(world, source, potionEntity2, amount);

            for (int i = 0; i < 64; i++) {
                if (this.teleportRandomly()) {
                    return true;
                }
            }

            return bl;
        }
    }

    private boolean damageFromPotion(ServerWorld world, DamageSource source, PotionEntity potion, float amount) {
        ItemStack itemStack = potion.getStack();
        PotionContentsComponent potionContentsComponent = itemStack.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT);
        return potionContentsComponent.matches(Potions.WATER) ? super.damage(world, source, amount) : false;
    }

    public boolean isAngry() {
        return this.dataTracker.get(ANGRY);
    }

    static class ChasePlayerGoal extends Goal {
        private final EndersentEntity endersent;
        private @Nullable LivingEntity target;

        public ChasePlayerGoal(EndersentEntity endersent) {
            this.endersent = endersent;
            this.setControls(EnumSet.of(Goal.Control.JUMP, Goal.Control.MOVE));
        }

        @Override
        public boolean canStart() {
            this.target = this.endersent.getTarget();
            if (this.target instanceof PlayerEntity) {
                double d = this.target.squaredDistanceTo(this.endersent);
                return d > 256.0;
            } else {
                return false;
            }
        }

        @Override
        public void start() {
            this.endersent.getNavigation().stop();
        }

        @Override
        public void tick() {
            this.endersent.getLookControl().lookAt(this.target.getX(), this.target.getEyeY(), this.target.getZ());
        }
    }

    static class TeleportTowardsPlayerGoal extends ActiveTargetGoal<PlayerEntity> {
        private final EndersentEntity endersent;
        private @Nullable PlayerEntity targetPlayer;
        private int lookAtPlayerWarmup;
        private int ticksSinceUnseenTeleport;
        private final TargetPredicate staringPlayerPredicate;
        private final TargetPredicate validTargetPredicate = TargetPredicate.createAttackable().ignoreVisibility();
        private final TargetPredicate.EntityPredicate angerPredicate;

        public TeleportTowardsPlayerGoal(EndersentEntity endersent, TargetPredicate.@Nullable EntityPredicate targetPredicate) {
            super(endersent, PlayerEntity.class, 10, false, false, targetPredicate);
            this.endersent = endersent;
            this.angerPredicate = (playerEntity, world) -> (endersent.isPlayerStaring((PlayerEntity)playerEntity) || endersent.shouldAngerAt(playerEntity, world))
                    && !endersent.hasPassengerDeep(playerEntity);
            this.staringPlayerPredicate = TargetPredicate.createAttackable().setBaseMaxDistance(this.getFollowRange()).setPredicate(this.angerPredicate);
        }

        @Override
        public boolean canStart() {
            this.targetPlayer = getServerWorld(this.endersent).getClosestPlayer(this.staringPlayerPredicate.setBaseMaxDistance(this.getFollowRange()), this.endersent);
            return this.targetPlayer != null;
        }

        @Override
        public void start() {
            this.lookAtPlayerWarmup = this.getTickCount(5);
            this.ticksSinceUnseenTeleport = 0;
        }

        @Override
        public void stop() {
            this.targetPlayer = null;
            super.stop();
        }

        @Override
        public boolean shouldContinue() {
            if (this.targetPlayer != null) {
                if (!this.angerPredicate.test(this.targetPlayer, getServerWorld(this.endersent))) {
                    return false;
                }

                this.endersent.lookAtEntity(this.targetPlayer, 10.0F, 10.0F);
                return true;
            } else {
                if (this.targetEntity != null) {
                    if (this.endersent.hasPassengerDeep(this.targetEntity)) {
                        return false;
                    }

                    if (this.validTargetPredicate.test(getServerWorld(this.endersent), this.endersent, this.targetEntity)) {
                        return true;
                    }
                }

                return super.shouldContinue();
            }
        }

        @Override
        public void tick() {
            if (this.endersent.getTarget() == null) {
                super.setTargetEntity(null);
            }

            if (this.targetPlayer != null) {
                if (--this.lookAtPlayerWarmup <= 0) {
                    this.targetEntity = this.targetPlayer;
                    this.targetPlayer = null;
                    super.start();
                }
            } else {
                if (this.targetEntity != null && !this.endersent.hasVehicle()) {
                    if (this.endersent.isPlayerStaring((PlayerEntity)this.targetEntity)) {
                        if (this.targetEntity.squaredDistanceTo(this.endersent) < 16.0) {
                            this.endersent.teleportRandomly();
                        }

                        this.ticksSinceUnseenTeleport = 0;
                    } else if (this.targetEntity.squaredDistanceTo(this.endersent) > 256.0
                            && this.ticksSinceUnseenTeleport++ >= this.getTickCount(30)
                            && this.endersent.teleportTo(this.targetEntity)) {
                        this.ticksSinceUnseenTeleport = 0;
                    }
                }

                super.tick();
            }
        }
    }

    protected boolean teleportRandomly() {
        if (!this.getEntityWorld().isClient() && this.isAlive()) {
            double d = this.getX() + (this.random.nextDouble() - 0.5) * 64.0;
            double e = this.getY() + (this.random.nextInt(64) - 32);
            double f = this.getZ() + (this.random.nextDouble() - 0.5) * 64.0;
            return this.teleportTo(d, e, f);
        } else {
            return false;
        }
    }

    boolean teleportTo(Entity entity) {
        Vec3d vec3d = new Vec3d(this.getX() - entity.getX(), this.getBodyY(0.5) - entity.getEyeY(), this.getZ() - entity.getZ());
        vec3d = vec3d.normalize();
        double d = 16.0;
        double e = this.getX() + (this.random.nextDouble() - 0.5) * 8.0 - vec3d.x * 16.0;
        double f = this.getY() + (this.random.nextInt(16) - 8) - vec3d.y * 16.0;
        double g = this.getZ() + (this.random.nextDouble() - 0.5) * 8.0 - vec3d.z * 16.0;
        return this.teleportTo(e, f, g);
    }

    private boolean teleportTo(double x, double y, double z) {
        BlockPos.Mutable mutable = new BlockPos.Mutable(x, y, z);

        while (mutable.getY() > this.getEntityWorld().getBottomY() && !this.getEntityWorld().getBlockState(mutable).blocksMovement()) {
            mutable.move(Direction.DOWN);
        }

        BlockState blockState = this.getEntityWorld().getBlockState(mutable);
        boolean bl = blockState.blocksMovement();
        boolean bl2 = blockState.getFluidState().isIn(FluidTags.WATER);
        if (bl && !bl2) {
            Vec3d vec3d = this.getEntityPos();
            boolean bl3 = this.teleport(x, y, z, true);
            if (bl3) {
                this.getEntityWorld().emitGameEvent(GameEvent.TELEPORT, vec3d, GameEvent.Emitter.of(this));
                if (!this.isSilent()) {
                    this.getEntityWorld().playSound(null, this.lastX, this.lastY, this.lastZ, SoundEvents.ENTITY_ENDERMAN_TELEPORT, this.getSoundCategory(), 1.0F, 0.8F);
                    this.playSound(SoundEvents.ENTITY_ENDERMAN_TELEPORT, 1.0F, 0.8F);
                }
            }

            return bl3;
        } else {
            return false;
        }
    }

    @Override
    public float getPathfindingFavor(BlockPos pos, WorldView world) {
        return 0.0F;
    }

    public static boolean canSpawn(EntityType<EndersentEntity> endersentEntity, ServerWorldAccess serverWorldAccess, SpawnReason spawnReason, BlockPos blockPos, Random random) {
        return HostileEntity.canSpawnInDark(endersentEntity, serverWorldAccess, spawnReason, blockPos, random);
    }
}
