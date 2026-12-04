package astro.progression_reshuffled.mixin;

import astro.progression_reshuffled.entity.custom.BlazeFollowLeaderGoal;
import astro.progression_reshuffled.entity.custom.BlazeTargetGoal;
import astro.progression_reshuffled.entity.custom.WildfireEntity;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.BlazeEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlazeEntity.class)
public class BlazeEntityMixin extends HostileEntity {
    public BlazeEntityMixin(EntityType<? extends BlazeEntity> entityType, World world) {
        super(entityType, world);
    }

    //Ok honestly this is less about balance and more about the fact that the Blazes absolutely absurd range drives me crazy any time I visit a Nether Fortress, still kept it
    //higher than standard Hostile Mobs but not the insane value of 48 it used to be
    @Inject(
            method = "createBlazeAttributes",
            at = @At("TAIL")
    )
    private static void blazeRangeNerf(CallbackInfoReturnable<DefaultAttributeContainer.Builder> cir) {
        cir.getReturnValue()
                .add(EntityAttributes.FOLLOW_RANGE, 26.0);
    }

    //Makes Blazes follow Wildfires and ignore Players wearing the Wildfire Crown
    @Inject(method = "initGoals", at = @At("TAIL"))
    private void modifyGoals(CallbackInfo ci) {
        this.goalSelector.add(4, new BlazeFollowLeaderGoal((BlazeEntity) (Object) this, WildfireEntity.class, 1.0D, 12.0F, 5.0F));
        this.goalSelector.add(8, new LookAtEntityGoal(this, BlazeEntity.class, 8.0F, 0.01F));
        this.goalSelector.add(8, new LookAtEntityGoal(this, WildfireEntity.class, 8.0F));
        this.targetSelector.clear(goal -> goal instanceof ActiveTargetGoal<?>);
        this.targetSelector.add(2, new BlazeTargetGoal(this, true));
    }
}
