package astro.progression_reshuffled.datagen;

import astro.progression_reshuffled.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class PRLootTableProvider extends FabricBlockLootTableProvider {
    public PRLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.ADVANCED_FURNACE, this::nameableContainerDrops);
        addDrop(ModBlocks.RUBY_BLOCK);
    }
}
