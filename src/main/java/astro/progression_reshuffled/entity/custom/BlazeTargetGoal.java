package astro.progression_reshuffled.entity.custom;

import astro.progression_reshuffled.item.ModItems;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

public class BlazeTargetGoal extends ActiveTargetGoal<PlayerEntity> {
    public BlazeTargetGoal(MobEntity mob, boolean checkVisibility) {
        super(mob, PlayerEntity.class, checkVisibility);
    }

    @Override
    public boolean canStart() {
        if (!super.canStart()) {
            return false;
        }
        if (this.targetEntity instanceof PlayerEntity player) {
            ItemStack helmet = player.getEquippedStack(EquipmentSlot.HEAD);
            if (helmet.isOf(ModItems.WILDFIRE_CROWN)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean shouldContinue() {
        if (this.targetEntity instanceof PlayerEntity player) {
            ItemStack helmet = player.getEquippedStack(EquipmentSlot.HEAD);
            if (helmet.isOf(ModItems.WILDFIRE_CROWN)) {
                return false;
            }
        }
        return super.shouldContinue();
    }
}
