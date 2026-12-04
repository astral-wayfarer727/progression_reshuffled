package astro.progression_reshuffled.entity.custom;

import astro.progression_reshuffled.util.PRSound;
import com.google.common.annotations.VisibleForTesting;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.conversion.EntityConversionContext;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.mob.ZombieVillagerEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.entity.passive.TurtleEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;

public class RevenantEntity extends HostileEntity {
    public RevenantEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
        this.experiencePoints = 25;
    }

    //Goals and Attributes
    @Override
    protected void initGoals() {
        this.goalSelector.add(3, new RevenantEntity.DestroyEggGoal(this, 1.0, 3));
        this.goalSelector.add(7, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(7, new LookAroundGoal(this));
        this.initCustomGoals();
    }

    protected void initCustomGoals() {
        this.goalSelector.add(1, new RevenantAttackGoal(this, 1.0, false));
        this.goalSelector.add(2, new AvoidSunlightGoal(this));
        this.goalSelector.add(3, new EscapeSunlightGoal(this, 1.0));
        this.goalSelector.add(4, new MoveThroughVillageGoal(this, 1.0, true, 4, this::canBreakDoors));
        this.goalSelector.add(6, new WanderAroundFarGoal(this, 1.0));
        this.targetSelector.add(1, new RevengeGoal(this));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, false));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, IronGolemEntity.class, true));
        this.targetSelector.add(3, new ActiveTargetGoal<>(this, MerchantEntity.class, false));
        this.targetSelector.add(5, new ActiveTargetGoal<>(this, TurtleEntity.class, 10, true, false, TurtleEntity.BABY_TURTLE_ON_LAND_FILTER));
    }

    class DestroyEggGoal extends StepAndDestroyBlockGoal {
        DestroyEggGoal(final PathAwareEntity mob, final double speed, final int maxYDifference) {
            super(Blocks.TURTLE_EGG, mob, speed, maxYDifference);
        }

        @Override
        public void tickStepping(WorldAccess world, BlockPos pos) {
            world.playSound(null, pos, SoundEvents.ENTITY_ZOMBIE_DESTROY_EGG, SoundCategory.HOSTILE, 0.5F, 0.9F + RevenantEntity.this.random.nextFloat() * 0.2F);
        }

        @Override
        public void onDestroyBlock(World world, BlockPos pos) {
            world.playSound(null, pos, SoundEvents.ENTITY_TURTLE_EGG_BREAK, SoundCategory.BLOCKS, 0.7F, 0.9F + world.random.nextFloat() * 0.2F);
        }

        @Override
        public double getDesiredDistanceToTarget() {
            return 1.14;
        }
    }

    public boolean canBreakDoors() {
        return true;
    }

    public static DefaultAttributeContainer.Builder createRevenantAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.MAX_HEALTH, 30F)
                .add(EntityAttributes.FOLLOW_RANGE, 25.0F)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.26F)
                .add(EntityAttributes.ATTACK_DAMAGE, 4.0F)
                .add(EntityAttributes.SCALE, 1.1F)
                .add(EntityAttributes.ARMOR, 3.5F);
    }



    //Sounds
    @Override
    protected SoundEvent getAmbientSound() {
        return PRSound.REVENANT_IDLE;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return PRSound.REVENANT_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return PRSound.REVENANT_DEATH;
    }

    protected SoundEvent getStepSound() {
        return PRSound.REVENANT_STEP;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(this.getStepSound(), 0.2F, 1.0F);
    }



    //Spawning and other Zombie related stuff
    @VisibleForTesting
    public boolean infectVillager(ServerWorld world, VillagerEntity villager) {
        ZombieVillagerEntity zombieVillagerEntity = villager.convertTo(
                EntityType.ZOMBIE_VILLAGER, EntityConversionContext.create(villager, true, true), zombieVillager -> {
                    zombieVillager.initialize(world, world.getLocalDifficulty(zombieVillager.getBlockPos()), SpawnReason.CONVERSION, new ZombieEntity.ZombieData(false, true));
                    zombieVillager.setVillagerData(villager.getVillagerData());
                    zombieVillager.setGossip(villager.getGossip().copy());
                    zombieVillager.setOfferData(villager.getOffers().copy());
                    zombieVillager.setExperience(villager.getExperience());
                    if (!this.isSilent()) {
                        world.syncWorldEvent(null, WorldEvents.ZOMBIE_INFECTS_VILLAGER, this.getBlockPos(), 0);
                    }
                }
        );
        return zombieVillagerEntity != null;
    }

    @Override
    public boolean onKilledOther(ServerWorld world, LivingEntity other, DamageSource damageSource) {
        boolean bl = super.onKilledOther(world, other, damageSource);
        if ((world.getDifficulty() == Difficulty.NORMAL || world.getDifficulty() == Difficulty.HARD) && other instanceof VillagerEntity villagerEntity) {
            if (world.getDifficulty() != Difficulty.HARD && this.random.nextBoolean()) {
                return bl;
            }

            if (this.infectVillager(world, villagerEntity)) {
                bl = false;
            }
        }

        return bl;
    }

    public boolean burnsInDaylight() {
        return true;
    }

    public static boolean canSpawn(EntityType<RevenantEntity> revenantEntity, ServerWorldAccess serverWorldAccess, SpawnReason spawnReason, BlockPos blockPos, Random random) {
        if (blockPos.getY() > -12) {
            return false;
        }
        return HostileEntity.canSpawnInDark(revenantEntity, serverWorldAccess, spawnReason, blockPos, random);
    }
}
