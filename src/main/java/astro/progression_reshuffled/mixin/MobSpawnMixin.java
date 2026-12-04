package astro.progression_reshuffled.mixin;

import astro.progression_reshuffled.entity.ModEntities;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.BlazeEntity;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.dimension.DimensionTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.awt.*;

import static net.minecraft.world.biome.BiomeKeys.THE_END;

@Mixin(MobEntity.class)
public class MobSpawnMixin {
    @Inject(
            method = "initialize(Lnet/minecraft/world/ServerWorldAccess;Lnet/minecraft/world/LocalDifficulty;Lnet/minecraft/entity/SpawnReason;Lnet/minecraft/entity/EntityData;)Lnet/minecraft/entity/EntityData;",
            at = @At("TAIL")
    )
    // Replace 2% of Blazes that naturally spawn with a Wildfire
    private void replaceBlazeOnSpawn(
            ServerWorldAccess world,
            LocalDifficulty difficulty,
            SpawnReason spawnReason,
            EntityData entityData,
            CallbackInfoReturnable<EntityData> cir
    ) {
        MobEntity blaze = (MobEntity) (Object) this;
        if (blaze instanceof BlazeEntity && (spawnReason == SpawnReason.NATURAL || spawnReason == SpawnReason.CHUNK_GENERATION)) {

            if (blaze.getRandom().nextFloat() < 0.02f) {

                ServerWorld serverWorld = world.toServerWorld();
                MobEntity wildfire = ModEntities.WILDFIRE.create(serverWorld, SpawnReason.NATURAL);

                if (wildfire != null) {
                    wildfire.refreshPositionAndAngles(
                            blaze.getX(),
                            blaze.getY(),
                            blaze.getZ(),
                            blaze.getYaw(),
                            blaze.getPitch()
                    );
                    wildfire.setHeadYaw(blaze.getHeadYaw());
                    wildfire.initialize(world, difficulty, spawnReason, entityData);
                    world.spawnEntity(wildfire);
                }
            }
        }
    }

    @Inject(
            method = "initialize(Lnet/minecraft/world/ServerWorldAccess;Lnet/minecraft/world/LocalDifficulty;Lnet/minecraft/entity/SpawnReason;Lnet/minecraft/entity/EntityData;)Lnet/minecraft/entity/EntityData;",
            at = @At("TAIL")
    )
    // Replace 1% of Endermen that naturally spawn in The End (but outside the central island) with Endersent (can also spawn rarely in the Overworld)
    private void replaceEndermanOnSpawn(
            ServerWorldAccess world,
            LocalDifficulty difficulty,
            SpawnReason spawnReason,
            EntityData entityData,
            CallbackInfoReturnable<EntityData> cir
    ) {
        MobEntity enderman = (MobEntity) (Object) this;
        ServerWorld serverWorld = world.toServerWorld();
        RegistryEntry<Biome> biome = world.getBiome(enderman.getBlockPos());
        if (enderman instanceof EndermanEntity && (spawnReason == SpawnReason.NATURAL || spawnReason == SpawnReason.CHUNK_GENERATION) && serverWorld.getRegistryKey() == ServerWorld.END && !(biome.matchesKey(BiomeKeys.THE_END))) {

            if (enderman.getRandom().nextFloat() < 0.01f) {

                MobEntity endersent = ModEntities.ENDERSENT.create(serverWorld, SpawnReason.NATURAL);

                if (endersent != null) {
                    endersent.refreshPositionAndAngles(
                            enderman.getX(),
                            enderman.getY(),
                            enderman.getZ(),
                            enderman.getYaw(),
                            enderman.getPitch()
                    );
                    endersent.setHeadYaw(enderman.getHeadYaw());
                    endersent.initialize(world, difficulty, spawnReason, entityData);
                    world.spawnEntity(endersent);
                }
            }
        }
    }
}