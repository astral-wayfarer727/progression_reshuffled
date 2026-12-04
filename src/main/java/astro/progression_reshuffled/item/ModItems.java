package astro.progression_reshuffled.item;

import astro.progression_reshuffled.ProgressionReshuffled;
import astro.progression_reshuffled.entity.ModEntities;
import astro.progression_reshuffled.tags.ModTags;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.component.type.BlocksAttacksComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.*;
import net.minecraft.item.equipment.ArmorMaterials;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.item.equipment.trim.ArmorTrimMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class ModItems {

    public static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(ProgressionReshuffled.MOD_ID, name));
        Item item = itemFactory.apply(settings.registryKey(itemKey));
        Registry.register(Registries.ITEM, itemKey, item);
        return item;
    }

    public static Item ENDANIUM_UPGRADE_SMITHING_TEMPLATE = register("endanium_upgrade_smithing_template", ModTemplateItem::createEndaniumUpgrade, new Item.Settings().rarity(Rarity.UNCOMMON));

    public static Item ENDANIUM_INGOT = register("endanium_ingot", Item::new, new Item.Settings().trimMaterial(ArmorTrimMaterials.AMETHYST)); //Amethyst Material Temporary
    public static Item ENDANIUM_CHUNK = register("endanium_chunk", Item::new, new Item.Settings());

    public static Item ENDANIUM_BOOTS = register("endanium_boots", Item::new, new Item.Settings().armor(ModArmorMaterials.ENDANIUM, EquipmentType.BOOTS));
    public static Item ENDANIUM_LEGGINGS = register("endanium_leggings", Item::new, new Item.Settings().armor(ModArmorMaterials.ENDANIUM, EquipmentType.LEGGINGS));
    public static Item ENDANIUM_CHESTPLATE = register("endanium_chestplate", Item::new, new Item.Settings().armor(ModArmorMaterials.ENDANIUM, EquipmentType.CHESTPLATE));
    public static Item ENDANIUM_HELMET = register("endanium_helmet", Item::new, new Item.Settings().armor(ModArmorMaterials.ENDANIUM, EquipmentType.HELMET));

    public static Item ENDANIUM_HORSE_ARMOR = register("endanium_horse_armor", Item::new, new Item.Settings().horseArmor(ModArmorMaterials.ENDANIUM));
    public static Item ENDANIUM_NAUTILUS_ARMOR = register("endanium_nautilus_armor", Item::new, new Item.Settings().nautilusArmor(ModArmorMaterials.ENDANIUM));

    public static Item ENDANIUM_SWORD = register("endanium_sword", Item::new, new Item.Settings().sword(ModToolMaterials.ENDANIUM, 3.0F, -2.4F));
    public static Item ENDANIUM_PICKAXE = register("endanium_pickaxe", Item::new, new Item.Settings().pickaxe(ModToolMaterials.ENDANIUM, 1.0F, -2.8F));
    public static Item ENDANIUM_SHOVEL = register("endanium_shovel", settings -> new ShovelItem(ModToolMaterials.ENDANIUM, 1.5F, -3.0F, settings), new Item.Settings());
    public static Item ENDANIUM_AXE = register("endanium_axe", settings -> new AxeItem(ModToolMaterials.ENDANIUM, 5.0F, -3.0F, settings), new Item.Settings());
    public static Item ENDANIUM_HOE = register("endanium_hoe", settings -> new HoeItem(ModToolMaterials.ENDANIUM, -4.0F, 0.0F, settings), new Item.Settings());
    public static Item ENDANIUM_SPEAR = register("endanium_spear", Item::new, new Item.Settings().spear(ModToolMaterials.ENDANIUM, 1.15F, 1.2F, 0.4F, 2.5F, 7.0F, 5.5F, 5.1F, 8.75F, 4.6F));

    public static Item DORMANT_ENCHANTED_BOOK = register("dormant_enchanted_book", Item::new, new Item.Settings().rarity(Rarity.RARE));

    //Mob Related
    public static Item FALCATE_FIN = register("falcate_fin", Item::new, new Item.Settings());
    public static Item RUBY = register("ruby", Item::new, new Item.Settings().trimMaterial(ArmorTrimMaterials.REDSTONE)); //Redstone Material Temporary
    public static Item WILDFIRE_CROWN = register("wildfire_crown", WildfireCrownItem::new, new Item.Settings().armor(ModArmorMaterials.WILDFIRE_CROWN, EquipmentType.HELMET));
    public static Item WILDFIRE_PLATING_SMITHING_TEMPLATE = register("wildfire_plating_smithing_template", ModTemplateItem::createWildfireUpgrade,
            new Item.Settings().rarity(Rarity.UNCOMMON));

    public static Item WILDFIRE_SHIELD = register("wildfire_shield",
            WildfireShieldItem::new, new Item.Settings().fireproof().maxDamage(840).repairable(ModTags.Items.WILDFIRE_SHIELD_MATERIALS).equippableUnswappable(EquipmentSlot.OFFHAND)
                    .component(
                            DataComponentTypes.BLOCKS_ATTACKS,
                            new BlocksAttacksComponent(
                                    0.1F,
                                    0.8F,
                                    List.of(new BlocksAttacksComponent.DamageReduction(100.0F, Optional.empty(), 0.0F, 1.0F)),
                                    new BlocksAttacksComponent.ItemDamage(2.0F, 1.0F, 1.0F),
                                    Optional.of(DamageTypeTags.BYPASSES_SHIELD),
                                    Optional.of(SoundEvents.ITEM_SHIELD_BLOCK),
                                    Optional.of(SoundEvents.ITEM_SHIELD_BREAK)
                            )
                    )
                    .component(DataComponentTypes.BREAK_SOUND, SoundEvents.ITEM_SHIELD_BREAK)
    );

    public static Item DEEPER_SPAWN_EGG = register("deeper_spawn_egg", SpawnEggItem::new, new Item.Settings().spawnEgg(ModEntities.DEEPER));
    public static Item TARANTULA_SPAWN_EGG = register("tarantula_spawn_egg", SpawnEggItem::new, new Item.Settings().spawnEgg(ModEntities.TARANTULA));
    public static Item WILDFIRE_SPAWN_EGG = register("wildfire_spawn_egg", SpawnEggItem::new, new Item.Settings().spawnEgg(ModEntities.WILDFIRE));
    public static Item REVENANT_SPAWN_EGG = register("revenant_spawn_egg", SpawnEggItem::new, new Item.Settings().spawnEgg(ModEntities.REVENANT));
    public static Item ENDERSENT_SPAWN_EGG = register("endersent_spawn_egg", SpawnEggItem::new, new Item.Settings().spawnEgg(ModEntities.ENDERSENT));

    public static void registerItems() {
        ProgressionReshuffled.LOGGER.info("Registering items for " + ProgressionReshuffled.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.addAfter(Items.NETHERITE_SWORD, ModItems.ENDANIUM_SWORD);
            entries.addAfter(Items.NETHERITE_AXE, ModItems.ENDANIUM_AXE);
            entries.addAfter(Items.NETHERITE_SPEAR, ModItems.ENDANIUM_SPEAR);

            entries.addAfter(Items.NETHERITE_BOOTS, ModItems.ENDANIUM_HELMET);
            entries.addAfter(ModItems.ENDANIUM_HELMET, ModItems.ENDANIUM_CHESTPLATE);
            entries.addAfter(ModItems.ENDANIUM_CHESTPLATE, ModItems.ENDANIUM_LEGGINGS);
            entries.addAfter(ModItems.ENDANIUM_LEGGINGS, ModItems.ENDANIUM_BOOTS);
            entries.addAfter(Items.NETHERITE_HORSE_ARMOR, ModItems.ENDANIUM_HORSE_ARMOR);
            entries.addAfter(Items.NETHERITE_NAUTILUS_ARMOR, ModItems.ENDANIUM_NAUTILUS_ARMOR);

            entries.addAfter(Items.SHIELD, ModItems.WILDFIRE_SHIELD);
            entries.addAfter(Items.TURTLE_HELMET, ModItems.WILDFIRE_CROWN);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.addAfter(Items.NETHERITE_HOE, ModItems.ENDANIUM_SHOVEL);
            entries.addAfter(ModItems.ENDANIUM_SHOVEL, ModItems.ENDANIUM_PICKAXE);
            entries.addAfter(ModItems.ENDANIUM_PICKAXE, ModItems.ENDANIUM_AXE);
            entries.addAfter(ModItems.ENDANIUM_AXE, ModItems.ENDANIUM_HOE);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.addAfter(Items.EMERALD, ModItems.RUBY);
            entries.addAfter(Items.NETHERITE_INGOT, ModItems.ENDANIUM_CHUNK);
            entries.addAfter(ModItems.ENDANIUM_CHUNK, ModItems.ENDANIUM_INGOT);
            entries.addAfter(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE, ModItems.ENDANIUM_UPGRADE_SMITHING_TEMPLATE);
            entries.addAfter(ModItems.ENDANIUM_UPGRADE_SMITHING_TEMPLATE, ModItems.WILDFIRE_PLATING_SMITHING_TEMPLATE);

            entries.addAfter(Items.OMINOUS_TRIAL_KEY, ModItems.DORMANT_ENCHANTED_BOOK);

            entries.addAfter(Items.PUFFERFISH, ModItems.FALCATE_FIN);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(entries -> {
            entries.addAfter(Items.CREEPER_SPAWN_EGG, ModItems.DEEPER_SPAWN_EGG);
            entries.addAfter(Items.SPIDER_SPAWN_EGG, ModItems.TARANTULA_SPAWN_EGG);
            entries.addAfter(Items.BLAZE_SPAWN_EGG, ModItems.WILDFIRE_SPAWN_EGG);
            entries.addAfter(Items.ZOMBIE_SPAWN_EGG, ModItems.REVENANT_SPAWN_EGG);
            entries.addAfter(Items.ENDERMAN_SPAWN_EGG, ModItems.ENDERSENT_SPAWN_EGG);
        });
    }
}
