package astro.progression_reshuffled.datagen;

import astro.progression_reshuffled.item.ModItems;
import astro.progression_reshuffled.tags.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class PRItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public PRItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        valueLookupBuilder(ItemTags.TRIM_MATERIALS)
                .add(ModItems.RUBY)
                .add(ModItems.ENDANIUM_INGOT);

        valueLookupBuilder(ModTags.Items.WILDFIRE_SHIELD_MATERIALS)
                .add(ModItems.WILDFIRE_PLATING_SMITHING_TEMPLATE)
                .add(Items.NETHERITE_INGOT)
                .add(Items.GOLD_INGOT);

        valueLookupBuilder(ConventionalItemTags.SHIELD_TOOLS)
                .add(ModItems.WILDFIRE_SHIELD);
        valueLookupBuilder(ItemTags.DURABILITY_ENCHANTABLE)
                .add(ModItems.WILDFIRE_SHIELD);
    }
}