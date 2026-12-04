package astro.progression_reshuffled.mixin;

import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.CaveSpiderEntity;
import net.minecraft.entity.passive.AbstractNautilusEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractNautilusEntity.class)
public class NautilusBuffMixin {
    // Slight Speed Buff and actual health
    @Inject(
            method = "createNautilusAttributes",
            at = @At("TAIL")
    )
    private static void nautilusAttributeBuff(CallbackInfoReturnable<DefaultAttributeContainer.Builder> cir) {
        cir.getReturnValue()
                .add(EntityAttributes.MAX_HEALTH, 20F)
                .add(EntityAttributes.MOVEMENT_SPEED, 1.2F)
        ;
    }
}
