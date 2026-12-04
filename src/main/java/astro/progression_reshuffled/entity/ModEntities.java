package astro.progression_reshuffled.entity;
import astro.progression_reshuffled.ProgressionReshuffled;
import astro.progression_reshuffled.entity.custom.*;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;


public class ModEntities {

    public static final EntityType<DeeperEntity> DEEPER = Registry.register(Registries.ENTITY_TYPE, Identifier.of(ProgressionReshuffled.MOD_ID, "deeper"),
            EntityType.Builder.create(DeeperEntity::new, SpawnGroup.MONSTER).dimensions(0.8F, 1.925F).eyeHeight(1.6F).build(RegistryKey.of(RegistryKeys.ENTITY_TYPE,
                    Identifier.of(ProgressionReshuffled.MOD_ID, "deeper"))));

    public static final EntityType<TarantulaEntity> TARANTULA = Registry.register(Registries.ENTITY_TYPE, Identifier.of(ProgressionReshuffled.MOD_ID, "tarantula"),
            EntityType.Builder.create(TarantulaEntity::new, SpawnGroup.MONSTER).dimensions(1.95F, 1.2F).eyeHeight(0.8F).build(RegistryKey.of(RegistryKeys.ENTITY_TYPE,
                    Identifier.of(ProgressionReshuffled.MOD_ID, "tarantula"))));

    public static final EntityType<WildfireEntity> WILDFIRE = Registry.register(Registries.ENTITY_TYPE, Identifier.of(ProgressionReshuffled.MOD_ID, "wildfire"),
            EntityType.Builder.create(WildfireEntity::new, SpawnGroup.MONSTER).dimensions(0.95F, 2.9F).eyeHeight(2.65F).build(RegistryKey.of(RegistryKeys.ENTITY_TYPE,
                    Identifier.of(ProgressionReshuffled.MOD_ID, "wildfire"))));

    public static final EntityType<RevenantEntity> REVENANT = Registry.register(Registries.ENTITY_TYPE, Identifier.of(ProgressionReshuffled.MOD_ID, "revenant"),
            EntityType.Builder.create(RevenantEntity::new, SpawnGroup.MONSTER).dimensions(0.75F, 2.45F).eyeHeight(1.95F).build(RegistryKey.of(RegistryKeys.ENTITY_TYPE,
                    Identifier.of(ProgressionReshuffled.MOD_ID, "revenant"))));

    public static final EntityType<EndersentEntity> ENDERSENT = Registry.register(Registries.ENTITY_TYPE, Identifier.of(ProgressionReshuffled.MOD_ID, "endersent"),
            EntityType.Builder.create(EndersentEntity::new, SpawnGroup.MONSTER).dimensions(1.25F, 5.65F).eyeHeight(5.5F).build(RegistryKey.of(RegistryKeys.ENTITY_TYPE,
                    Identifier.of(ProgressionReshuffled.MOD_ID, "endersent"))));

    public static void registerModEntities() {
        ProgressionReshuffled.LOGGER.info("Registering Mod Entities for " + ProgressionReshuffled.MOD_ID);
    }
}
