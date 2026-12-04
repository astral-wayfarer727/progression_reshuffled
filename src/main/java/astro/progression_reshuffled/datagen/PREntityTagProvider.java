package astro.progression_reshuffled.datagen;

import astro.progression_reshuffled.entity.ModEntities;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.EntityTypeTags;

import java.util.concurrent.CompletableFuture;

public class PREntityTagProvider extends FabricTagProvider.EntityTypeTagProvider {
    public PREntityTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        valueLookupBuilder(EntityTypeTags.FALL_DAMAGE_IMMUNE)
                .add(ModEntities.WILDFIRE);
        valueLookupBuilder(EntityTypeTags.FREEZE_HURTS_EXTRA_TYPES)
                .add(ModEntities.WILDFIRE);
        valueLookupBuilder(EntityTypeTags.ARTHROPOD)
                .add(ModEntities.TARANTULA);


        valueLookupBuilder(EntityTypeTags.BURN_IN_DAYLIGHT)
                .add(ModEntities.REVENANT);
        valueLookupBuilder(EntityTypeTags.IGNORES_POISON_AND_REGEN)
                .add(ModEntities.REVENANT);
        valueLookupBuilder(EntityTypeTags.INVERTED_HEALING_AND_HARM)
                .add(ModEntities.REVENANT);
        valueLookupBuilder(EntityTypeTags.ZOMBIES)
                .add(ModEntities.REVENANT);
    }
}