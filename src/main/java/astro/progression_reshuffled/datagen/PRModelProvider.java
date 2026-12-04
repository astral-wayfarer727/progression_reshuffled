package astro.progression_reshuffled.datagen;

import astro.progression_reshuffled.block.ModBlocks;
import astro.progression_reshuffled.item.ModItems;
import astro.progression_reshuffled.util.ModEquipmentAssets;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.*;
import net.minecraft.item.Items;
import net.minecraft.item.equipment.EquipmentAssetKeys;

import static net.minecraft.client.data.ItemModelGenerator.HELMET_TRIM_ID_PREFIX;

public class PRModelProvider extends FabricModelProvider {
    public PRModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ENDANIUM_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RUBY_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.STELLAR_RUBBLE);
        blockStateModelGenerator.registerCooker(ModBlocks.ADVANCED_FURNACE, TexturedModel.ORIENTABLE_WITH_BOTTOM);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.ENDANIUM_CHUNK, Models.GENERATED);
        itemModelGenerator.register(ModItems.ENDANIUM_INGOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.ENDANIUM_UPGRADE_SMITHING_TEMPLATE, Models.GENERATED);
        itemModelGenerator.register(ModItems.ENDANIUM_HORSE_ARMOR, Models.GENERATED);
        itemModelGenerator.register(ModItems.ENDANIUM_NAUTILUS_ARMOR, Models.GENERATED);

        itemModelGenerator.register(ModItems.FALCATE_FIN, Models.GENERATED);

        itemModelGenerator.register(ModItems.RUBY, Models.GENERATED);
        itemModelGenerator.register(ModItems.WILDFIRE_PLATING_SMITHING_TEMPLATE, Models.GENERATED);
        itemModelGenerator.registerArmor(ModItems.WILDFIRE_CROWN, ModEquipmentAssets.WILDFIRE_CROWN, HELMET_TRIM_ID_PREFIX, false);

        itemModelGenerator.register(ModItems.DEEPER_SPAWN_EGG, Models.GENERATED);
        itemModelGenerator.register(ModItems.TARANTULA_SPAWN_EGG, Models.GENERATED);
        itemModelGenerator.register(ModItems.WILDFIRE_SPAWN_EGG, Models.GENERATED);
        itemModelGenerator.register(ModItems.REVENANT_SPAWN_EGG, Models.GENERATED);
        itemModelGenerator.register(ModItems.ENDERSENT_SPAWN_EGG, Models.GENERATED);
    }
}
