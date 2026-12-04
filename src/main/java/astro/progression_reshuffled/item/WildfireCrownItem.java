package astro.progression_reshuffled.item;

import astro.progression_reshuffled.entity.ModEntities;
import astro.progression_reshuffled.entity.custom.WildfireEntity;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.BlazeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

import java.util.List;
import java.util.function.Consumer;

public class WildfireCrownItem extends Item {
    public WildfireCrownItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        return ActionResult.FAIL;
    }

    //Crowning a Blaze into a Wildfire
    @Override
    public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand) {
        if (entity instanceof BlazeEntity && !user.getEntityWorld().isClient()) {
            ServerWorld world = (ServerWorld) user.getEntityWorld();

            WildfireEntity wildfire = ModEntities.WILDFIRE.spawn(world, entity.getBlockPos(), SpawnReason.CONVERSION);
            if (wildfire != null) {
                wildfire.refreshPositionAndAngles(entity.getX(), entity.getY(), entity.getZ(), entity.getYaw(), entity.getPitch());
                if (entity.hasCustomName()) {
                    wildfire.setCustomName(entity.getCustomName());
                    wildfire.setCustomNameVisible(entity.isCustomNameVisible());
                }
                entity.discard();
                user.swingHand(hand, true);

                if (!user.getAbilities().creativeMode) {
                    stack.decrement(1);
                }

                world.spawnParticles(
                        ParticleTypes.LAVA,
                        entity.getX(),
                        entity.getBodyY(0.5),
                        entity.getZ(),
                        20,
                        0.25,
                        0.25,
                        0.25,
                        0.05)
                ;
                world.spawnParticles(
                        ParticleTypes.TRIAL_SPAWNER_DETECTION,
                        entity.getX(),
                        entity.getBodyY(1.0),
                        entity.getZ(),
                        30,
                        0.5,
                        0.5,
                        0.5,
                        0.0
                );
                world.playSound(
                        null,
                        entity.getX(), entity.getY(), entity.getZ(),
                        SoundEvents.ITEM_TOTEM_USE,
                        SoundCategory.PLAYERS,
                        1.0F, 1.0F
                );

                return ActionResult.SUCCESS;
            }
        }
        return ActionResult.PASS;
    }
}
