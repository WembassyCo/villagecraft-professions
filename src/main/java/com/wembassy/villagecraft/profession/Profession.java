package com.wembassy.villagecraft.profession;

import net.minecraft.util.StringIdentifiable;
import org.jetbrains.annotations.Nullable;

public enum Profession implements StringIdentifiable {
    // Base
    UNEMPLOYED("unemployed", null, 0),
    
    // Tradesman Path
    TRADESMAN("tradesman", UNEMPLOYED, 1, ItemKeys.TRADESMAN_HELMET),
    BRAWLER("brawler", TRADESMAN, 1, ItemKeys.BRASS_KNUCKLES),
    FOOTMAN("footman", BRAWLER, 3, ItemKeys.IRON_SWORD_UPGRADE),
    KNIGHT("knight", FOOTMAN, 3, ItemKeys.DIAMOND_SHIELD),
    CAPTAIN_OF_THE_GUARD("captain_of_the_guard", KNIGHT, 3, ItemKeys.CAPTAIN_BADGE),
    ROGUE("rogue", BRAWLER, 3, ItemKeys.POISONED_DAGGER),
    MARKSMAN("marksman", BRAWLER, 3, ItemKeys.MARKSMAN_BOW),
    RANGER("ranger", MARKSMAN, 3, ItemKeys.RANGER_CROSSBOW),
    CLERIC("cleric", BRAWLER, 3, ItemKeys.CLERIC_STAFF),
    DRUID("druid", BRAWLER, 3, ItemKeys.DRUID_TUNIC),
    MAGE("mage", BRAWLER, 3, ItemKeys.MAGE_WAND),
    
    // Worker Path
    WORKER("worker", UNEMPLOYED, 1, ItemKeys.PROFESSION_TOKEN),
    
    // Merchant Branch
    MERCHANT("merchant", WORKER, 3, ItemKeys.MERCHANT_SIGNET),
    TRADER("trader", MERCHANT, 3, ItemKeys.TRADER_CHARTER),
    CARAVANER("caravaner", MERCHANT, 3, ItemKeys.LLAMA_MAT),
    DIPLOMAT("diplomat", CARAVANER, 3, ItemKeys.DIPLOMAT_SEAL),
    MANAGER("manager", MERCHANT, 3, ItemKeys.MANAGER_NOTEBOOK),
    OUTPOST_LIAISON("outpost_liaison", MANAGER, 3, ItemKeys.SUPPLY_MANIFEST),
    MAYOR("mayor", OUTPOST_LIAISON, 3, ItemKeys.ZONING_GUIDE),
    
    // Architect Branch
    ARCHITECT("architect", WORKER, 3, ItemKeys.ARCHITECT_COMPASS),
    BUILDER("builder", ARCHITECT, 3, ItemKeys.BUILDERS_SQUARE),
    
    // Bard Branch
    BARD("bard", WORKER, 3, ItemKeys.LUTE),
    DRUMMER("drummer", BARD, 3, ItemKeys.DRUM),
    SINGER("singer", BARD, 3, ItemKeys.MICROPHONE),
    GUITARIST("guitarist", BARD, 3, ItemKeys.GUITAR),
    
    // Barkeep Branch
    BARKEEP("barkeep", WORKER, 3, ItemKeys.KEG_OF_MEAD),
    INNKEEP("innkeep", BARKEEP, 3, ItemKeys.GUEST_BED),
    LANDLORD("landlord", INNKEEP, 3, ItemKeys.PROPERTY_DEED),
    
    // Teacher Branch
    TEACHER("teacher", WORKER, 3, ItemKeys.GOLDEN_APPLE_INSTRUCTOR),
    VETERAN_LIBRARIAN("veteran_librarian", TEACHER, 3, ItemKeys.CODEX_LEXICANUM),
    GUILDMASTER("guildmaster", VETERAN_LIBRARIAN, 3, ItemKeys.GUILD_CROWN),
    ENCHANTER("enchanter", VETERAN_LIBRARIAN, 3, ItemKeys.CURSE_OF_BINDING_BOOK),
    
    // Nurse Branch
    NURSE("nurse", WORKER, 3, ItemKeys.THERMOMETER),
    DOCTOR("doctor", NURSE, 3, ItemKeys.STETHOSCOPE),
    UNDERTAKER("undertaker", NURSE, 3, ItemKeys.BLACK_CAPE),
    WARLOCK("warlock", UNDERTAKER, 3, ItemKeys.TOME_OF_UNDYING),
    
    // Farmer Branch
    VETERAN_FARMER("veteran_farmer", WORKER, 3, ItemKeys.IRON_HOE_MASTERWORK),
    HERBALIST("herbalist", VETERAN_FARMER, 3, ItemKeys.BOWL_OF_MUSHROOM_SOUP),
    BEE_KEEPER("bee_keeper", VETERAN_FARMER, 3, ItemKeys.BEEKEEPER_SUIT),
    
    // Lumberjack Branch
    LUMBERJACK("lumberjack", WORKER, 3, ItemKeys.IRON_AXE_MASTERWORK),
    FORESTER("forester", LUMBERJACK, 3, ItemKeys.TREE_SAPLING_BAG),
    CARPENTER("carpenter", LUMBERJACK, 3, ItemKeys.CARPENTER_TOOLS),
    
    // Miner Branch
    MINER("miner", WORKER, 3, ItemKeys.IRON_PICK_MASTERWORK),
    GEOMANCER("geomancer", MINER, 3, ItemKeys.HEART_OF_THE_MOUNTAIN),
    BLACKSMITH("blacksmith", MINER, 3, ItemKeys.ANVIL_HAMMER),
    ENGINEER("engineer", BLACKSMITH, 3, ItemKeys.ENGINEER_HAT),
    REDSTONE_ENGINEER("redstone_engineer", BLACKSMITH, 3, ItemKeys.REDSTONE_HELMET),
    
    // Shepherd Branch
    SHEPHERD_ADVANCED("shepherd_advanced", WORKER, 3, ItemKeys.IRON_SHEARS_MASTERWORK),
    BUTCHER("butcher", SHEPHERD_ADVANCED, 3, ItemKeys.BUTCHER_KNIFE),
    LEATHER_WORKER("leather_worker", SHEPHERD_ADVANCED, 3, ItemKeys.TANNERS_BUCKET),
    
    // Trapper Branch
    TRAPPER("trapper", WORKER, 3, ItemKeys.IRON_CAGE),
    HUNTER("hunter", TRAPPER, 3, ItemKeys.HUNTER_CROSSBOW),
    
    // Potter Branch
    POTTER("potter", WORKER, 3, ItemKeys.CLAY_BLOCK_MASTERWORK),
    MASON("mason", POTTER, 3, ItemKeys.MASON_BLUEPRINT),
    
    // Cook Branch
    COOK("cook", WORKER, 3, ItemKeys.KITCHEN_POT),
    BREWMASTER("brewmaster", COOK, 3, ItemKeys.BREWMASTER_KEG);
    
    private final String name;
    private final Profession parent;
    private final int requiredLevel;
    private final String requiredItem;
    
    Profession(String name, @Nullable Profession parent, int requiredLevel) {
        this(name, parent, requiredLevel, null);
    }
    
    Profession(String name, @Nullable Profession parent, int requiredLevel, @Nullable String requiredItem) {
        this.name = name;
        this.parent = parent;
        this.requiredLevel = requiredLevel;
        this.requiredItem = requiredItem;
    }
    
    @Override
    public String asString() {
        return name;
    }
    
    public String getTranslationKey() {
        return "profession.villagecraft." + name;
    }
    
    @Nullable
    public Profession getParent() {
        return parent;
    }
    
    public int getRequiredLevel() {
        return requiredLevel;
    }
    
    @Nullable
    public String getRequiredItem() {
        return requiredItem;
    }
    
    public boolean canAdvanceTo(Profession target, int currentLevel) {
        if (target.parent != this) return false;
        return currentLevel >= target.requiredLevel;
    }
    
    public static class ItemKeys {
        public static final String TRADESMAN_HELMET = "villagecraft:tradesman_helmet";
        public static final String BRASS_KNUCKLES = "villagecraft:brass_knuckles";
        public static final String IRON_SWORD_UPGRADE = "villagecraft:iron_sword_upgrade";
        public static final String DIAMOND_SHIELD = "villagecraft:diamond_shield";
        public static final String CAPTAIN_BADGE = "villagecraft:captain_badge";
        public static final String POISONED_DAGGER = "villagecraft:poisoned_dagger";
        public static final String MARKSMAN_BOW = "villagecraft:marksman_bow";
        public static final String RANGER_CROSSBOW = "villagecraft:ranger_crossbow";
        public static final String CLERIC_STAFF = "villagecraft:cleric_staff";
        public static final String DRUID_TUNIC = "villagecraft:druid_tunic";
        public static final String MAGE_WAND = "villagecraft:mage_wand";
        public static final String PROFESSION_TOKEN = "villagecraft:profession_token";
        public static final String MERCHANT_SIGNET = "villagecraft:merchant_signet";
        public static final String TRADER_CHARTER = "villagecraft:trader_charter";
        public static final String LLAMA_MAT = "villagecraft:llama_mat";
        public static final String DIPLOMAT_SEAL = "villagecraft:diplomat_seal";
        public static final String MANAGER_NOTEBOOK = "villagecraft:manager_notebook";
        public static final String SUPPLY_MANIFEST = "villagecraft:supply_manifest";
        public static final String ZONING_GUIDE = "villagecraft:zoning_guide";
        public static final String ARCHITECT_COMPASS = "villagecraft:architect_compass";
        public static final String BUILDERS_SQUARE = "villagecraft:builders_square";
        public static final String LUTE = "villagecraft:lute";
        public static final String DRUM = "villagecraft:drum";
        public static final String MICROPHONE = "villagecraft:microphone";
        public static final String GUITAR = "villagecraft:guitar";
        public static final String KEG_OF_MEAD = "villagecraft:keg_of_mead";
        public static final String GUEST_BED = "villagecraft:guest_bed";
        public static final String PROPERTY_DEED = "villagecraft:property_deed";
        public static final String GOLDEN_APPLE_INSTRUCTOR = "villagecraft:golden_apple_instructor";
        public static final String CODEX_LEXICANUM = "villagecraft:codex_lexicanum";
        public static final String GUILD_CROWN = "villagecraft:guild_crown";
        public static final String CURSE_OF_BINDING_BOOK = "villagecraft:curse_of_binding_book";
        public static final String THERMOMETER = "villagecraft:thermometer";
        public static final String STETHOSCOPE = "villagecraft:stethoscope";
        public static final String BLACK_CAPE = "villagecraft:black_cape";
        public static final String TOME_OF_UNDYING = "villagecraft:tome_of_undying";
        public static final String IRON_HOE_MASTERWORK = "villagecraft:iron_hoe_masterwork";
        public static final String BOWL_OF_MUSHROOM_SOUP = "villagecraft:bowl_of_mushroom_soup";
        public static final String BEEKEEPER_SUIT = "villagecraft:beekeeper_suit";
        public static final String IRON_AXE_MASTERWORK = "villagecraft:iron_axe_masterwork";
        public static final String TREE_SAPLING_BAG = "villagecraft:tree_sapling_bag";
        public static final String CARPENTER_TOOLS = "villagecraft:carpenter_tools";
        public static final String IRON_PICK_MASTERWORK = "villagecraft:iron_pick_masterwork";
        public static final String HEART_OF_THE_MOUNTAIN = "villagecraft:heart_of_the_mountain";
        public static final String ANVIL_HAMMER = "villagecraft:anvil_hammer";
        public static final String ENGINEER_HAT = "villagecraft:engineer_hat";
        public static final String REDSTONE_HELMET = "villagecraft:redstone_helmet";
        public static final String IRON_SHEARS_MASTERWORK = "villagecraft:iron_shears_masterwork";
        public static final String BUTCHER_KNIFE = "villagecraft:butcher_knife";
        public static final String TANNERS_BUCKET = "villagecraft:tanners_bucket";
        public static final String IRON_CAGE = "villagecraft:iron_cage";
        public static final String HUNTER_CROSSBOW = "villagecraft:hunter_crossbow";
        public static final String CLAY_BLOCK_MASTERWORK = "villagecraft:clay_block_masterwork";
        public static final String MASON_BLUEPRINT = "villagecraft:mason_blueprint";
        public static final String KITCHEN_POT = "villagecraft:kitchen_pot";
        public static final String BREWMASTER_KEG = "villagecraft:brewmaster_keg";
    }
}
