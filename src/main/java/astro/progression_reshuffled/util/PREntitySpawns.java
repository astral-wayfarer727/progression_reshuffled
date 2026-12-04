package astro.progression_reshuffled.util;

import astro.progression_reshuffled.entity.ModEntities;
import astro.progression_reshuffled.entity.custom.DeeperEntity;
import astro.progression_reshuffled.entity.custom.EndersentEntity;
import astro.progression_reshuffled.entity.custom.RevenantEntity;
import astro.progression_reshuffled.entity.custom.TarantulaEntity;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.world.Heightmap;

public class PREntitySpawns {
    public static void addSpawns()  {
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(),
                SpawnGroup.MONSTER, ModEntities.DEEPER, 15, 1, 2);

        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(),
                SpawnGroup.MONSTER, ModEntities.TARANTULA, 15, 1, 2);

        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(),
                SpawnGroup.MONSTER, ModEntities.REVENANT, 15, 1, 2);

        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(),
                SpawnGroup.MONSTER, ModEntities.ENDERSENT, 1, 1, 1);

        SpawnRestriction.register(ModEntities.DEEPER, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, DeeperEntity::canSpawn);
        SpawnRestriction.register(ModEntities.TARANTULA, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, TarantulaEntity::canSpawn);
        SpawnRestriction.register(ModEntities.REVENANT, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, RevenantEntity::canSpawn);
        SpawnRestriction.register(ModEntities.ENDERSENT, SpawnLocationTypes.ON_GROUND, Heightmap.Type.WORLD_SURFACE_WG, EndersentEntity::canSpawn);
    }
}
