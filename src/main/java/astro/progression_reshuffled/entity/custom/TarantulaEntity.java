package astro.progression_reshuffled.entity.custom;

import net.minecraft.block.BlockState;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.SkeletonEntity;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.entity.passive.ArmadilloEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class TarantulaEntity extends SpiderEntity {
    private static final Identifier ATTACKING_SPEED_MODIFIER_ID = Identifier.ofVanilla("attacking");
    private static final EntityAttributeModifier ATTACKING_SPEED_BOOST = new EntityAttributeModifier(
            ATTACKING_SPEED_MODIFIER_ID, 0.10F, EntityAttributeModifier.Operation.ADD_VALUE
    );

    public TarantulaEntity(EntityType<? extends SpiderEntity> entityType, World world) {
        super(entityType, world);
        this.experiencePoints = 25;
    }



    //Goals and Attributes
    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(3, new TarantulaPounceGoal(this, 0.4F));
        this.goalSelector.add(4, new TarantulaEntity.AttackGoal(this));
        this.goalSelector.add(5, new WanderAroundFarGoal(this, 0.8));
        this.goalSelector.add(6, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(6, new LookAroundGoal(this));
        this.targetSelector.add(1, new RevengeGoal(this));
        this.targetSelector.add(2, new TarantulaEntity.TargetGoal<>(this, PlayerEntity.class));
        this.targetSelector.add(3, new TarantulaEntity.TargetGoal<>(this, IronGolemEntity.class));
        this.targetSelector.add(3, new TarantulaEntity.TargetGoal<>(this, ArmadilloEntity.class));
    }

    static class AttackGoal extends MeleeAttackGoal {
        public AttackGoal(TarantulaEntity tarantula) {
            super(tarantula, 1.0, true);
        }

        @Override
        public boolean canStart() {
            return super.canStart() && !this.mob.hasPassengers();
        }
    }

    static class TargetGoal<T extends LivingEntity> extends ActiveTargetGoal<T> {
        public TargetGoal(TarantulaEntity tarantula, Class<T> targetEntityClass) {
            super(tarantula, targetEntityClass, true);
        }
    }

    @Override
    public void setTarget(@Nullable LivingEntity target) {
        super.setTarget(target);
        EntityAttributeInstance entityAttributeInstance = this.getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
        if (target == null) {
            entityAttributeInstance.removeModifier(ATTACKING_SPEED_MODIFIER_ID);
        } else {
            if (!entityAttributeInstance.hasModifier(ATTACKING_SPEED_MODIFIER_ID)) {
                entityAttributeInstance.addTemporaryModifier(ATTACKING_SPEED_BOOST);
            }
        }
    }

    public static DefaultAttributeContainer.Builder createTarantulaAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.MOVEMENT_SPEED, 0.225)
                .add(EntityAttributes.MAX_HEALTH, 24F)
                .add(EntityAttributes.FALL_DAMAGE_MULTIPLIER, 0.0F)
                .add(EntityAttributes.FOLLOW_RANGE, 25.0F)
                .add(EntityAttributes.STEP_HEIGHT, 1.1F)
                .add(EntityAttributes.ATTACK_DAMAGE, 4.0F)
                .add(EntityAttributes.SCALE, 1.33);
    }

    @Override
    public @Nullable EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
        entityData = super.initialize(world, difficulty, spawnReason, entityData);
        Random random = world.getRandom();
        if (random.nextInt(100) == 0) {
            SkeletonEntity skeletonEntity = EntityType.SKELETON.create(this.getEntityWorld(), SpawnReason.JOCKEY);
            if (skeletonEntity != null) {
                skeletonEntity.refreshPositionAndAngles(this.getX(), this.getY(), this.getZ(), this.getYaw(), 0.0F);
                skeletonEntity.initialize(world, difficulty, spawnReason, null);
                skeletonEntity.startRiding(this, false, false);
            }
        }
        return entityData;
    }



    //Sounds and Spawning
    @Override
    public float getSoundPitch() {
        return (this.random.nextFloat() - this.random.nextFloat()) * 0.15F + 0.5F;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.ENTITY_SPIDER_STEP, 0.25F, 0.5F);
    }

    @Override
    protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) {
        return super.getPassengerAttachmentPos(passenger, dimensions, scaleFactor).add(new Vec3d(0.0, -0.4, -0.2 * scaleFactor).rotateY(-this.getYaw() * (float) (Math.PI / 180.0))
        );
    }

    public static boolean canSpawn(EntityType<TarantulaEntity> tarantulaEntityEntityType, ServerWorldAccess serverWorldAccess, SpawnReason spawnReason, BlockPos blockPos, Random random) {
        if (blockPos.getY() > -12) {
            return false;
        }
        return HostileEntity.canSpawnInDark(tarantulaEntityEntityType, serverWorldAccess, spawnReason, blockPos, random);
    }
}
