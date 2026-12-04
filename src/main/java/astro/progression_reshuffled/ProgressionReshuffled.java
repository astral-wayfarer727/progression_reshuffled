package astro.progression_reshuffled;

import astro.progression_reshuffled.block.ModBlockEntities;
import astro.progression_reshuffled.block.ModBlocks;
import astro.progression_reshuffled.entity.ModEntities;
import astro.progression_reshuffled.entity.custom.*;
import astro.progression_reshuffled.item.ModItems;
import astro.progression_reshuffled.potion.PRPotions;
import astro.progression_reshuffled.util.PREntitySpawns;
import astro.progression_reshuffled.util.PRScreenHandlers;
import astro.progression_reshuffled.util.PRSound;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTables;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.potion.Potions;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProgressionReshuffled implements ModInitializer {
	public static final String MOD_ID = "progression_reshuffled";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerItems();
		ModBlocks.registerBlocks();
		ModBlockEntities.registerBlockEntities();
		ModEntities.registerModEntities();
		PRScreenHandlers.registerScreenHandlers();
		PRPotions.registerPotions();
		PRSound.registerSounds();
		PREntitySpawns.addSpawns();

		FabricDefaultAttributeRegistry.register(ModEntities.DEEPER, DeeperEntity.createDeeperAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.TARANTULA, TarantulaEntity.createTarantulaAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.WILDFIRE, WildfireEntity.createWildfireAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.REVENANT, RevenantEntity.createRevenantAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.ENDERSENT, EndersentEntity.createEndersentAttributes());

		FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
			builder.registerPotionRecipe(Potions.AWKWARD, ModItems.FALCATE_FIN, PRPotions.DOLPHINS_GRACE);
			builder.registerPotionRecipe(PRPotions.DOLPHINS_GRACE, Items.REDSTONE, PRPotions.LONG_DOLPHINS_GRACE);
		});

		LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
			if (LootTables.NETHER_BRIDGE_CHEST.equals(key) && source.isBuiltin()) {
				LootPool.Builder poolBuilder = LootPool.builder()
						.rolls(ConstantLootNumberProvider.create(1.0F))
						.with(ItemEntry.builder(ModItems.RUBY)
								.conditionally(RandomChanceLootCondition.builder(0.25F)).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0F, 3.0F)))
						);
				tableBuilder.pool(poolBuilder);
			}
		});

		LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
			if (LootTables.PIGLIN_BARTERING_GAMEPLAY.equals(key) && source.isBuiltin()) {
				LootPool.Builder poolBuilder = LootPool.builder()
						.rolls(ConstantLootNumberProvider.create(1.0F))
						.with(ItemEntry.builder(ModItems.RUBY)
								.conditionally(RandomChanceLootCondition.builder(0.0213F)).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0F, 3.0F)))
						);
				tableBuilder.pool(poolBuilder);
			}
		});
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
