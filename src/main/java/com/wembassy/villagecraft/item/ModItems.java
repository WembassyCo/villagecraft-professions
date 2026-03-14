package com.wembassy.villagecraft.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import com.wembassy.villagecraft.VillageCraftMod;

public class ModItems {
    
    // Creative Item Group
    public static final RegistryKey<ItemGroup> VILLAGECRAFT_GROUP = RegistryKey.of(
        RegistryKeys.ITEM_GROUP, 
        new Identifier(VillageCraftMod.MOD_ID, "villagecraft_group")
    );
    
    // ========== PROFESSION TOKENS ==========
    public static final Item PROFESSION_TOKEN = register("profession_token",
        new Item(new Item.Settings()));
    
    // ========== TRADESMAN PATH ==========
    public static final Item TRADESMAN_HELMET = register("tradesman_helmet",
        new Item(new Item.Settings()));
    public static final Item BRASS_KNUCKLES = register("brass_knuckles",
        new Item(new Item.Settings()));
    public static final Item POISONED_DAGGER = register("poisoned_dagger",
        new Item(new Item.Settings()));
    public static final Item IRON_SWORD_UPGRADE = register("iron_sword_upgrade",
        new Item(new Item.Settings()));
    public static final Item DIAMOND_SHIELD = register("diamond_shield",
        new Item(new Item.Settings()));
    public static final Item CAPTAIN_BADGE = register("captain_badge",
        new Item(new Item.Settings()));
    public static final Item MARKSMAN_BOW = register("marksman_bow",
        new Item(new Item.Settings()));
    public static final Item RANGER_CROSSBOW = register("ranger_crossbow",
        new Item(new Item.Settings()));
    public static final Item CLERIC_STAFF = register("cleric_staff",
        new Item(new Item.Settings()));
    public static final Item DRUID_TUNIC = register("druid_tunic",
        new Item(new Item.Settings()));
    public static final Item MAGE_WAND = register("mage_wand",
        new Item(new Item.Settings()));
    
    // ========== WORKER PATH ==========
    // Merchant Branch
    public static final Item MERCHANT_SIGNET = register("merchant_signet",
        new Item(new Item.Settings()));
    public static final Item TRADER_CHARTER = register("trader_charter",
        new Item(new Item.Settings()));
    public static final Item LLAMA_MAT = register("llama_mat",
        new Item(new Item.Settings()));
    public static final Item DIPLOMAT_SEAL = register("diplomat_seal",
        new Item(new Item.Settings()));
    public static final Item MANAGER_NOTEBOOK = register("manager_notebook",
        new Item(new Item.Settings()));
    public static final Item SUPPLY_MANIFEST = register("supply_manifest",
        new Item(new Item.Settings()));
    public static final Item ZONING_GUIDE = register("zoning_guide",
        new Item(new Item.Settings()));
    
    // ========== ARCHITECT BRANCH ==========
    public static final Item ARCHITECT_COMPASS = register("architect_compass",
        new Item(new Item.Settings()));
    public static final Item BUILDERS_SQUARE = register("builders_square",
        new Item(new Item.Settings()));
    
    // ========== BARD BRANCH ==========
    public static final Item LUTE = register("lute",
        new Item(new Item.Settings()));
    public static final Item DRUM = register("drum",
        new Item(new Item.Settings()));
    public static final Item MICROPHONE = register("microphone",
        new Item(new Item.Settings()));
    public static final Item GUITAR = register("guitar",
        new Item(new Item.Settings()));
    
    // ========== BARKEEP BRANCH ==========
    public static final Item KEG_OF_MEAD = register("keg_of_mead",
        new Item(new Item.Settings()));
    public static final Item GUEST_BED = register("guest_bed",
        new Item(new Item.Settings()));
    public static final PropertyDeedItem PROPERTY_DEED = registerBlockItem("property_deed",
        new PropertyDeedItem(new Item.Settings()));
    
    // ========== TEACHER BRANCH ==========
    public static final Item GOLDEN_APPLE_INSTRUCTOR = register("golden_apple_instructor",
        new Item(new Item.Settings()));
    public static final Item CODEX_LEXICANUM = register("codex_lexicanum",
        new Item(new Item.Settings()));
    public static final Item GUILD_CROWN = register("guild_crown",
        new Item(new Item.Settings()));
    public static final Item CURSE_OF_BINDING_BOOK = register("curse_of_binding_book",
        new Item(new Item.Settings()));
    
    // ========== NURSE BRANCH ==========
    public static final Item THERMOMETER = register("thermometer",
        new Item(new Item.Settings()));
    public static final Item STETHOSCOPE = register("stethoscope",
        new Item(new Item.Settings()));
    public static final Item BLACK_CAPE = register("black_cape",
        new Item(new Item.Settings()));
    public static final Item TOME_OF_UNDYING = register("tome_of_undying",
        new Item(new Item.Settings()));
    
    // ========== FARMER BRANCH ==========
    public static final Item IRON_HOE_MASTERWORK = register("iron_hoe_masterwork",
        new Item(new Item.Settings()));
    public static final Item BOWL_OF_MUSHROOM_SOUP = register("bowl_of_mushroom_soup",
        new Item(new Item.Settings()));
    public static final Item BEEKEEPER_SUIT = register("beekeeper_suit",
        new Item(new Item.Settings()));
    
    // ========== LUMBERJACK BRANCH ==========
    public static final Item IRON_AXE_MASTERWORK = register("iron_axe_masterwork",
        new Item(new Item.Settings()));
    public static final Item TREE_SAPLING_BAG = register("tree_sapling_bag",
        new Item(new Item.Settings()));
    public static final Item CARPENTER_TOOLS = register("carpenter_tools",
        new Item(new Item.Settings()));
    
    // ========== MINER BRANCH ==========
    public static final Item IRON_PICK_MASTERWORK = register("iron_pick_masterwork",
        new Item(new Item.Settings()));
    public static final Item HEART_OF_THE_MOUNTAIN = register("heart_of_the_mountain",
        new Item(new Item.Settings()));
    public static final Item ANVIL_HAMMER = register("anvil_hammer",
        new Item(new Item.Settings()));
    public static final Item ENGINEER_HAT = register("engineer_hat",
        new Item(new Item.Settings()));
    public static final Item REDSTONE_HELMET = register("redstone_helmet",
        new Item(new Item.Settings()));
    
    // ========== SHEPHERD BRANCH ==========
    public static final Item IRON_SHEARS_MASTERWORK = register("iron_shears_masterwork",
        new Item(new Item.Settings()));
    public static final Item BUTCHER_KNIFE = register("butcher_knife",
        new Item(new Item.Settings()));
    public static final Item TANNERS_BUCKET = register("tanners_bucket",
        new Item(new Item.Settings()));
    
    // ========== TRAPPER BRANCH ==========
    public static final Item IRON_CAGE = register("iron_cage",
        new Item(new Item.Settings()));
    public static final Item HUNTER_CROSSBOW = register("hunter_crossbow",
        new Item(new Item.Settings()));
    
    // ========== POTTER BRANCH ==========
    public static final Item CLAY_BLOCK_MASTERWORK = register("clay_block_masterwork",
        new Item(new Item.Settings()));
    public static final Item MASON_BLUEPRINT = register("mason_blueprint",
        new Item(new Item.Settings()));
    
    // ========== COOK BRANCH ==========
    public static final Item KITCHEN_POT = register("kitchen_pot",
        new Item(new Item.Settings()));
    public static final Item BREWMASTER_KEG = register("brewmaster_keg",
        new Item(new Item.Settings()));
    
    // ========== MATERIALS/RESOURCES ==========
    public static final Item BRASS_INGOT = register("brass_ingot",
        new Item(new Item.Settings()));
    public static final Item COPPER_WIRE = register("copper_wire",
        new Item(new Item.Settings()));
    public static final Item PARCHMENT = register("parchment",
        new Item(new Item.Settings()));
    public static final Item SEALING_WAX = register("sealing_wax",
        new Item(new Item.Settings()));
    public static final Item MUSIC_SHEET = register("music_sheet",
        new Item(new Item.Settings()));
    public static final Item HONEY_ESSENCE = register("honey_essence",
        new Item(new Item.Settings()));
    public static final Item LUMBER_CUTS = register("lumber_cuts",
        new Item(new Item.Settings()));
    public static final Item REFINED_CLAY = register("refined_clay",
        new Item(new Item.Settings()));
    public static final Item MEAD_YEAST = register("mead_yeast",
        new Item(new Item.Settings()));
    public static final Item HERBAL_BLEND = register("herbal_blend",
        new Item(new Item.Settings()));
    
    // Items used in recipes but not yet defined
    public static final Item TRADER_CHARTER = register("trader_charter",
        new Item(new Item.Settings()));
    public static final Item MANAGER_NOTEBOOK = register("manager_notebook",
        new Item(new Item.Settings()));
    public static final Item SUPPLY_MANIFEST = register("supply_manifest",
        new Item(new Item.Settings()));
    public static final Item ZONING_GUIDE = register("zoning_guide",
        new Item(new Item.Settings()));
    public static final Item BUILDERS_SQUARE = register("builders_square",
        new Item(new Item.Settings()));
    public static final Item DRUID_TUNIC = register("druid_tunic",
        new Item(new Item.Settings()));
    public static final Item MAGE_WAND = register("mage_wand",
        new Item(new Item.Settings()));
    public static final Item MARKSMAN_BOW = register("marksman_bow",
        new Item(new Item.Settings()));
    public static final Item RANGER_CROSSBOW = register("ranger_crossbow",
        new Item(new Item.Settings()));
    public static final Item CLERIC_STAFF = register("cleric_staff",
        new Item(new Item.Settings()));
    public static final Item POISONED_DAGGER = register("poisoned_dagger",
        new Item(new Item.Settings()));
    public static final Item MICROPHONE = register("microphone",
        new Item(new Item.Settings()));
    public static final Item GUITAR = register("guitar",
        new Item(new Item.Settings()));
    public static final Item STETHOSCOPE = register("stethoscope",
        new Item(new Item.Settings()));
    public static final Item BOWL_OF_MUSHROOM_SOUP = register("bowl_of_mushroom_soup",
        new Item(new Item.Settings()));
    public static final Item BEEKEEPER_SUIT = register("beekeeper_suit",
        new Item(new Item.Settings()));
    public static final Item MASON_BLUEPRINT = register("mason_blueprint",
        new Item(new Item.Settings()));
    public static final Item BREWMASTER_KEG = register("brewmaster_keg",
        new Item(new Item.Settings()));
    public static final Item IRON_SHEARS_MASTERWORK = register("iron_shears_masterwork",
        new Item(new Item.Settings()));
    public static final Item BUTCHER_KNIFE = register("butcher_knife",
        new Item(new Item.Settings()));
    public static final Item TANNERS_BUCKET = register("tanners_bucket",
        new Item(new Item.Settings()));
    public static final Item HUNTER_CROSSBOW = register("hunter_crossbow",
        new Item(new Item.Settings()));
    
    private static Item register(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(VillageCraftMod.MOD_ID, name), item);
    }
    
    private static <T extends Item> T registerBlockItem(String name, T item) {
        return Registry.register(Registries.ITEM, new Identifier(VillageCraftMod.MOD_ID, name), item);
    }
    
    public static void register() {
        VillageCraftMod.LOGGER.info("Registering VillageCraft items");
        
        // Register Creative Item Group
        Registry.register(Registries.ITEM_GROUP, VILLAGECRAFT_GROUP, FabricItemGroup.builder()
            .icon(() -> new ItemStack(PROFESSION_TOKEN))
            .displayName(Text.translatable("itemGroup.villagecraft"))
            .build());
    }
}
