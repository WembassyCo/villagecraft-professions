package com.wembassy.villagecraft.recipe;

import com.wembassy.villagecraft.VillageCraftMod;
import com.wembassy.villagecraft.item.ModItems;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.item.Items;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.RecipeType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.function.Consumer;

public class ModRecipes {
    
    public static void register() {
        VillageCraftMod.LOGGER.info("Registering VillageCraft recipes");
    }
    
    /**
     * Generates all recipes with interlocking profession dependencies.
     * Called during data generation.
     */
    public static void generateRecipes(Consumer<RecipeJsonProvider> exporter) {
        // Base materials
        ShapelessRecipeBuilder.create(ModItems.BRASS_INGOT, 2)
            .input(Items.COPPER_INGOT, 2)
            .input(Items.GOLD_NUGGET, 1)
            .criterion("has_copper", RecipeProvider.conditionsFromItem(Items.COPPER_INGOT))
            .offerTo(exporter, "brass_ingot_from_copper");
            
        ShapelessRecipeBuilder.create(ModItems.PARCHMENT, 4)
            .input(Items.PAPER, 3)
            .input(Items.LEATHER, 1)
            .criterion("has_paper", RecipeProvider.conditionsFromItem(Items.PAPER))
            .offerTo(exporter, "parchment_crafting");
            
        ShapelessRecipeBuilder.create(ModItems.SEALING_WAX, 2)
            .input(Items.HONEYCOMB, 1)
            .input(Items.RED_DYE, 1)
            .criterion("has_honeycomb", RecipeProvider.conditionsFromItem(Items.HONEYCOMB))
            .offerTo(exporter, "sealing_wax_crafting");
            
        // ========== PROFESSION TOKEN ==========
        ShapedRecipeBuilder.create(ModItems.PROFESSION_TOKEN)
            .pattern("IEI")
            .pattern("EPE")
            .pattern("IEI")
            .input('I', Items.IRON_INGOT)
            .input('E', Items.EMERALD)
            .input('P', Items.PAPER)
            .criterion("has_emerald", RecipeProvider.conditionsFromItem(Items.EMERALD))
            .offerTo(exporter, "profession_token");
            
        // ========== TRADESMAN PATH ==========
        // Tradesman Helmet - Base of combat tree
        ShapedRecipeBuilder.create(ModItems.TRADESMAN_HELMET)
            .pattern("L L")
            .pattern("LEL")
            .pattern("LLL")
            .input('L', Items.LEATHER)
            .input('E', Items.EMERALD)
            .criterion("has_leather", RecipeProvider.conditionsFromItem(Items.LEATHER))
            .offerTo(exporter, "tradesman_helmet");
            
        // Brass Knuckles - Needs blacksmith (brass)
        ShapedRecipeBuilder.create(ModItems.BRASS_KNUCKLES)
            .pattern(" B ")
            .pattern("BBB")
            .pattern("B B")
            .input('B', ModItems.BRASS_INGOT)
            .criterion("has_brass", RecipeProvider.conditionsFromItem(ModItems.BRASS_INGOT))
            .offerTo(exporter, "brass_knuckles");
            
        // Footman upgrade - Needs blacksmith
        ShapedRecipeBuilder.create(ModItems.IRON_SWORD_UPGRADE)
            .pattern(" NI")
            .pattern("INI")
            .pattern("L  ")
            .input('I', Items.IRON_INGOT)
            .input('N', Items.IRON_NUGGET)
            .input('L', Items.LEATHER)
            .criterion("has_iron", RecipeProvider.conditionsFromItem(Items.IRON_INGOT))
            .offerTo(exporter, "iron_sword_upgrade");
            
        // Diamond Shield - Needs blacksmith + miner
        ShapedRecipeBuilder.create(ModItems.DIAMOND_SHIELD)
            .pattern("DOD")
            .pattern("DID")
            .pattern(" D ")
            .input('D', Items.DIAMOND)
            .input('O', Items.OAK_PLANKS)
            .input('I', Items.IRON_INGOT)
            .criterion("has_diamond", RecipeProvider.conditionsFromItem(Items.DIAMOND))
            .offerTo(exporter, "diamond_shield");
            
        // Captain Badge - Needs mason (bricks) + blacksmith (gold)
        ShapedRecipeBuilder.create(ModItems.CAPTAIN_BADGE)
            .pattern(" G ")
            .pattern("GBG")
            .pattern(" S ")
            .input('G', Items.GOLD_INGOT)
            .input('B', Items.BRICKS)
            .input('S', ModItems.SEALING_WAX)
            .criterion("has_bricks", RecipeProvider.conditionsFromItem(Items.BRICKS))
            .offerTo(exporter, "captain_badge");
            
        // Poisoned Dagger - Needs blacksmith + bee keeper (honey/poison)
        ShapedRecipeBuilder.create(ModItems.POISONED_DAGGER)
            .pattern("  I")
            .pattern(" H ")
            .pattern("O  ")
            .input('I', Items.IRON_INGOT)
            .input('H', Items.HONEY_BOTTLE) // Poison source stand-in
            .input('O', Items.OAK_PLANKS)
            .criterion("has_iron", RecipeProvider.conditionsFromItem(Items.IRON_INGOT))
            .offerTo(exporter, "poisoned_dagger");
            
        // Marksman Bow - Needs carpenter (wood) + blacksmith (iron)
        ShapedRecipeBuilder.create(ModItems.MARKSMAN_BOW)
            .pattern(" IS")
            .pattern("OS ")
            .pattern(" IS")
            .input('I', Items.IRON_INGOT)
            .input('S', Items.STRING)
            .input('O', Items.OAK_PLANKS)
            .criterion("has_string", RecipeProvider.conditionsFromItem(Items.STRING))
            .offerTo(exporter, "marksman_bow");
            
        // Ranger Crossbow - Needs blacksmith + mechanism
        ShapedRecipeBuilder.create(ModItems.RANGER_CROSSBOW)
            .pattern("IIS")
            .pattern("OIO")
            .pattern(" I ")
            .input('I', Items.IRON_INGOT)
            .input('O', Items.OAK_PLANKS)
            .input('S', Items.STRING)
            .criterion("has_iron", RecipeProvider.conditionsFromItem(Items.IRON_INGOT))
            .offerTo(exporter, "ranger_crossbow");
            
        // ========== MERCHANT PATH (Economic) ==========
        // Merchant Signet - Needs blacksmith (iron) + basic crafting
        ShapedRecipeBuilder.create(ModItems.MERCHANT_SIGNET)
            .pattern(" GE")
            .pattern("GEG")
            .pattern(" EG")
            .input('G', Items.GOLD_INGOT)
            .input('E', Items.EMERALD)
            .criterion("has_emerald", RecipeProvider.conditionsFromItem(Items.EMERALD))
            .offerTo(exporter, "merchant_signet");
            
        // Trader Charter - Needs librarian (paper)
        ShapelessRecipeBuilder.create(ModItems.TRADER_CHARTER)
            .input(ModItems.MERCHANT_SIGNET)
            .input(ModItems.PARCHMENT, 2)
            .input(Items.EMERALD, 3)
            .criterion("has_signet", RecipeProvider.conditionsFromItem(ModItems.MERCHANT_SIGNET))
            .offerTo(exporter, "trader_charter");
            
        // Caravaner Llama Mat - Needs carpenter (carpets), shepherd (wool)
        ShapedRecipeBuilder.create(ModItems.LLAMA_MAT)
            .pattern("WWW")
            .pattern("WSW")
            .pattern("WWW")
            .input('W', Items.WHITE_WOOL)
            .input('S', Items.STRING)
            .criterion("has_wool", RecipeProvider.conditionsFromItem(Items.WHITE_WOOL))
            .offerTo(exporter, "llama_mat");
            
        // Diplomat Seal - Needs mason (stone), merchant (emerald), blacksmith (gold)
        ShapedRecipeBuilder.create(ModItems.DIPLOMAT_SEAL)
            .pattern(" GD")
            .pattern("GEG")
            .pattern("DG ")
            .input('G', Items.GOLD_BLOCK)
            .input('E', Items.EMERALD_BLOCK)
            .input('D', Items.DIAMOND)
            .criterion("has_emerald_block", RecipeProvider.conditionsFromItem(Items.EMERALD_BLOCK))
            .offerTo(exporter, "diplomat_seal");
            
        // Manager Notebook - Needs carpenter (book), librarian paper
        ShapedRecipeBuilder.create(ModItems.MANAGER_NOTEBOOK)
            .pattern("P P")
            .pattern("PBP")
            .pattern("P P")
            .input('P', ModItems.PARCHMENT)
            .input('B', Items.WRITABLE_BOOK)
            .criterion("has_book", RecipeProvider.conditionsFromItem(Items.WRITABLE_BOOK))
            .offerTo(exporter, "manager_notebook");
            
        // Supply Manifest - Complex chain
        ShapelessRecipeBuilder.create(ModItems.SUPPLY_MANIFEST)
            .input(ModItems.MANAGER_NOTEBOOK)
            .input(ModItems.SEALING_WAX, 2)
            .input(Items.CHEST)
            .criterion("has_notebook", RecipeProvider.conditionsFromItem(ModItems.MANAGER_NOTEBOOK))
            .offerTo(exporter, "supply_manifest");
            
        // Zoning Guide - Needs mason (stone), mayor authority
        ShapedRecipeBuilder.create(ModItems.ZONING_GUIDE)
            .pattern("BBB")
            .pattern("DPD")
            .pattern("GGG")
            .input('B', Items.BRICKS)
            .input('D', Items.DIAMOND)
            .input('P', ModItems.PARCHMENT)
            .input('G', Items.GOLD_INGOT)
            .criterion("has_parchment", RecipeProvider.conditionsFromItem(ModItems.PARCHMENT))
            .offerTo(exporter, "zoning_guide");
            
        // ========== ARCHITECT PATH (Construction) ==========
        // Architect Compass - Needs mason (stone) + blacksmith (iron)
        ShapedRecipeBuilder.create(ModItems.ARCHITECT_COMPASS)
            .pattern(" I ")
            .pattern("IRI")
            .pattern(" S ")
            .input('I', Items.IRON_INGOT)
            .input('R', Items.REDSTONE)
            .input('S', Items.STONE)
            .criterion("has_redstone", RecipeProvider.conditionsFromItem(Items.REDSTONE))
            .offerTo(exporter, "architect_compass");
            
        // Builders Square - Carpenter + Mason
        ShapedRecipeBuilder.create(ModItems.BUILDERS_SQUARE)
            .pattern("ICI")
            .pattern("LPL")
            .pattern("ICI")
            .input('I', Items.IRON_INGOT)
            .input('C', Items.COPPER_INGOT)
            .input('L', Items.LIGHTNING_ROD)
            .input('P', ModItems.PARCHMENT)
            .criterion("has_copper", RecipeProvider.conditionsFromItem(Items.COPPER_INGOT))
            .offerTo(exporter, "builders_square");
            
        // ========== BARD PATH (Entertainment) ==========
        // Lute - Carpenter primary + Blacksmith for metal parts
        ShapedRecipeBuilder.create(ModItems.LUTE)
            .pattern("  S")
            .pattern("O O")
            .pattern("OOO")
            .input('S', Items.STICK)
            .input('O', Items.OAK_PLANKS)
            .criterion("has_planks", RecipeProvider.conditionsFromItem(Items.OAK_PLANKS))
            .offerTo(exporter, "lute");
            
        // Drum - Carpenter + leatherworker
        ShapedRecipeBuilder.create(ModItems.DRUM)
            .pattern("LLL")
            .pattern("SOS")
            .pattern("LLL")
            .input('L', Items.LEATHER)
            .input('S', Items.STICK)
            .input('O', Items.OAK_PLANKS)
            .criterion("has_leather", RecipeProvider.conditionsFromItem(Items.LEATHER))
            .offerTo(exporter, "drum");
            
        // Guitar - Advanced carpenter + blacksmith
        ShapedRecipeBuilder.create(ModItems.GUITAR)
            .pattern("  S")
            .pattern("OG ")
            .pattern("OOF")
            .input('S', Items.STICK)
            .input('O', Items.OAK_PLANKS)
            .input('G', Items.GOLD_NUGGET)
            .input('F', Items.FEATHER)
            .criterion("has_gold_nugget", RecipeProvider.conditionsFromItem(Items.GOLD_NUGGET))
            .offerTo(exporter, "guitar");
            
        // Microphone - Engineer + Bard
        ShapedRecipeBuilder.create(ModItems.MICROPHONE)
            .pattern(" I ")
            .pattern("ISI")
            .pattern(" R ")
            .input('I', Items.IRON_INGOT)
            .input('S', Items.STRING)
            .input('R', Items.REDSTONE)
            .criterion("has_redstone", RecipeProvider.conditionsFromItem(Items.REDSTONE))
            .offerTo(exporter, "microphone");
            
        // ========== BARKEEP PATH (Hospitality) ==========
        // Keg of Mead - Brewmaster + Carpenter
        ShapedRecipeBuilder.create(ModItems.KEG_OF_MEAD)
            .pattern("IOI")
            .pattern("OMO")
            .pattern("IOI")
            .input('I', Items.IRON_INGOT)
            .input('O', Items.OAK_PLANKS)
            .input('M', Items.HONEY_BOTTLE)
            .criterion("has_honey", RecipeProvider.conditionsFromItem(Items.HONEY_BOTTLE))
            .offerTo(exporter, "keg_of_mead");
            
        // Guest Bed - Carpenter primary
        ShapedRecipeBuilder.create(ModItems.GUEST_BED)
            .pattern("WWW")
            .pattern("PPP")
            .pattern("OOO")
            .input('W', Items.WHITE_WOOL)
            .input('P', Items.OAK_PLANKS)
            .input('O', Items.OAK_LOG)
            .criterion("has_wool", RecipeProvider.conditionsFromItem(Items.WHITE_WOOL))
            .offerTo(exporter, "guest_bed");
            
        // Property Deed - Mayor/Landlord level - needs mason + gold
        ShapedRecipeBuilder.create(ModItems.PROPERTY_DEED)
            .pattern(" G ")
            .pattern("PPP")
            .pattern("DDD")
            .input('G', Items.GOLD_BLOCK)
            .input('P', ModItems.PARCHMENT)
            .input('D', Items.DIAMOND)
            .criterion("has_gold_block", RecipeProvider.conditionsFromItem(Items.GOLD_BLOCK))
            .offerTo(exporter, "property_deed");
            
        // ========== TEACHER/LIBRARIAN PATH ==========
        // Golden Apple Instructor - Farmer gold + teacher knowledge
        ShapedRecipeBuilder.create(ModItems.GOLDEN_APPLE_INSTRUCTOR)
            .pattern("GGG")
            .pattern("GAG")
            .pattern("GGG")
            .input('G', Items.GOLD_INGOT)
            .input('A', Items.APPLE)
            .criterion("has_apple", RecipeProvider.conditionsFromItem(Items.APPLE))
            .offerTo(exporter, "golden_apple_instructor");
            
        // Codex Lexicanum - Librarian + Mason (stone tablets)
        ShapedRecipeBuilder.create(ModItems.CODEX_LEXICANUM)
            .pattern("LDP")
            .pattern("SES")
            .pattern("SDP")
            .input('L', Items.LAPIS_LAZULI)
            .input('D', Items.DIAMOND)
            .input('P', ModItems.PARCHMENT)
            .input('S', Items.STONE)
            .input('E', Items.EMERALD)
            .criterion("has_diamond", RecipeProvider.conditionsFromItem(Items.DIAMOND))
            .offerTo(exporter, "codex_lexicanum");
            
        // Guild Crown - Blacksmith (gold) + Librarian (knowledge)
        ShapedRecipeBuilder.create(ModItems.GUILD_CROWN)
            .pattern("GGG")
            .pattern("GDG")
            .pattern("L L")
            .input('G', Items.GOLD_INGOT)
            .input('D', Items.DIAMOND)
            .input('L', Items.LAPIS_LAZULI)
            .criterion("has_lapis", RecipeProvider.conditionsFromItem(Items.LAPIS_LAZULI))
            .offerTo(exporter, "guild_crown");
            
        // ========== NURSE/MEDICAL PATH ==========
        // Thermometer - Engineer + Nurse
        ShapedRecipeBuilder.create(ModItems.THERMOMETER)
            .pattern("  G")
            .pattern(" GR")
            .pattern("GI ")
            .input('G', Items.GLASS_BOTTLE)
            .input('R', Items.REDSTONE)
            .input('I', Items.IRON_INGOT)
            .criterion("has_glass", RecipeProvider.conditionsFromItem(Items.GLASS_BOTTLE))
            .offerTo(exporter, "thermometer");
            
        // Stethoscope - Leather worker + iron
        ShapedRecipeBuilder.create(ModItems.STETHOSCOPE)
            .pattern("LLL")
            .pattern("LGL")
            .pattern(" I ")
            .input('L', Items.LEATHER)
            .input('G', Items.GOLD_INGOT)
            .input('I', Items.IRON_INGOT)
            .criterion("has_gold", RecipeProvider.conditionsFromItem(Items.GOLD_INGOT))
            .offerTo(exporter, "stethoscope");
            
        // Black Cape - Leather worker primary
        ShapedRecipeBuilder.create(ModItems.BLACK_CAPE)
            .pattern("LIL")
            .pattern("LLL")
            .pattern("LLL")
            .input('L', Items.BLACK_WOOL)
            .input('I', Items.IRON_INGOT)
            .criterion("has_black_wool", RecipeProvider.conditionsFromItem(Items.BLACK_WOOL))
            .offerTo(exporter, "black_cape");
            
        // Tome of Undying - Librarian + Undertaker (dark knowledge)
        ShapedRecipeBuilder.create(ModItems.TOME_OF_UNDYING)
            .pattern("LOL")
            .pattern("GDG")
            .pattern("LOL")
            .input('L', Items.LAPIS_LAZULI)
            .input('O', Items.OBSIDIAN)
            .input('G', Items.GHAST_TEAR)
            .input('D', Items.DIAMOND)
            .criterion("has_ghast_tear", RecipeProvider.conditionsFromItem(Items.GHAST_TEAR))
            .offerTo(exporter, "tome_of_undying");
            
        // ========== FARMER/AGRICULTURE PATH ==========
        // Masterwork Iron Hoe - Blacksmith + Farmer
        ShapedRecipeBuilder.create(ModItems.IRON_HOE_MASTERWORK)
            .pattern(" DD")
            .pattern(" SD")
            .pattern("O  ")
            .input('D', Items.DIAMOND)
            .input('S', Items.STICK)
            .input('O', Items.OAK_PLANKS)
            .criterion("has_diamond", RecipeProvider.conditionsFromItem(Items.DIAMOND))
            .offerTo(exporter, "iron_hoe_masterwork");
            
        // Herbalist Mushroom Soup - Farmer + knowledge
        ShapelessRecipeBuilder.create(ModItems.BOWL_OF_MUSHROOM_SOUP)
            .input(Items.BOWL)
            .input(Items.BROWN_MUSHROOM, 2)
            .input(Items.RED_MUSHROOM, 2)
            .input(Items.GLOWSTONE_DUST)
            .criterion("has_mushroom", RecipeProvider.conditionsFromItem(Items.BROWN_MUSHROOM))
            .offerTo(exporter, "bowl_of_mushroom_soup");
            
        // Bee Keeper Suit - Leather worker + Farmer
        ShapedRecipeBuilder.create(ModItems.BEEKEEPER_SUIT)
            .pattern("W W")
            .pattern("WLW")
            .pattern("WXW")
            .input('W', Items.WHITE_WOOL)
            .input('L', Items.LEATHER_CHESTPLATE)
            .input('X', Items.STRING)
            .criterion("has_leather", RecipeProvider.conditionsFromItem(Items.LEATHER_CHESTPLATE))
            .offerTo(exporter, "beekeeper_suit");
            
        // ========== LUMBERJACK/WOODWORK PATH ==========
        // Masterwork Iron Axe - Blacksmith
        ShapedRecipeBuilder.create(ModItems.IRON_AXE_MASTERWORK)
            .pattern(" DD")
            .pattern(" SD")
            .pattern(" O ")
            .input('D', Items.DIAMOND)
            .input('S', Items.STICK)
            .input('O', Items.OAK_PLANKS)
            .criterion("has_diamond", RecipeProvider.conditionsFromItem(Items.DIAMOND))
            .offerTo(exporter, "iron_axe_masterwork");
            
        // Tree Sapling Bag - Carpenter + Forester
        ShapedRecipeBuilder.create(ModItems.TREE_SAPLING_BAG)
            .pattern("LLL")
            .pattern("OSO")
            .pattern("LLL")
            .input('L', Items.LEATHER)
            .input('O', Items.OAK_SAPLING)
            .input('S', Items.SPRUCE_SAPLING)
            .criterion("has_saplings", RecipeProvider.conditionsFromItem(Items.OAK_SAPLING))
            .offerTo(exporter, "tree_sapling_bag");
            
        // Carpenter Tools - Blacksmith + Carpenter
        ShapedRecipeBuilder.create(ModItems.CARPENTER_TOOLS)
            .pattern("IAI")
            .pattern("ISI")
            .pattern(" O ")
            .input('I', Items.IRON_INGOT)
            .input('A', Items.GOLDEN_AXE)
            .input('S', Items.SHEARS)
            .input('O', Items.OAK_PLANKS)
            .criterion("has_shears", RecipeProvider.conditionsFromItem(Items.SHEARS))
            .offerTo(exporter, "carpenter_tools");
            
        // ========== MINER/METALWORK PATH ==========
        // Masterwork Iron Pick - Blacksmith
        ShapedRecipeBuilder.create(ModItems.IRON_PICK_MASTERWORK)
            .pattern("DDD")
            .pattern(" S ")
            .pattern(" O ")
            .input('D', Items.DIAMOND)
            .input('S', Items.STICK)
            .input('O', Items.OAK_PLANKS)
            .criterion("has_diamond", RecipeProvider.conditionsFromItem(Items.DIAMOND))
            .offerTo(exporter, "iron_pick_masterwork");
            
        // Heart of the Mountain - Miner rare drop based
        ShapedRecipeBuilder.create(ModItems.HEART_OF_THE_MOUNTAIN)
            .pattern("DDD")
            .pattern("DED")
            .pattern("DDD")
            .input('D', Items.DIAMOND)
            .input('E', Items.EMERALD_BLOCK)
            .criterion("has_emerald_block", RecipeProvider.conditionsFromItem(Items.EMERALD_BLOCK))
            .offerTo(exporter, "heart_of_the_mountain");
            
        // Anvil Hammer - Advanced blacksmith
        ShapedRecipeBuilder.create(ModItems.ANVIL_HAMMER)
            .pattern("IDI")
            .pattern("OSO")
            .pattern(" O ")
            .input('I', Items.IRON_BLOCK)
            .input('D', Items.DIAMOND)
            .input('O', Items.OAK_PLANKS)
            .input('S', Items.STICK)
            .criterion("has_iron_block", RecipeProvider.conditionsFromItem(Items.IRON_BLOCK))
            .offerTo(exporter, "anvil_hammer");
            
        // Engineer Hat - Blacksmith + Engineer
        ShapedRecipeBuilder.create(ModItems.ENGINEER_HAT)
            .pattern("LLL")
            .pattern("LRL")
            .pattern("L L")
            .input('L', Items.LEATHER)
            .input('R', Items.REDSTONE)
            .criterion("has_redstone", RecipeProvider.conditionsFromItem(Items.REDSTONE))
            .offerTo(exporter, "engineer_hat");
            
        // Redstone Helmet - Engineer advanced
        ShapedRecipeBuilder.create(ModItems.REDSTONE_HELMET)
            .pattern("RRR")
            .pattern("RGR")
            .pattern("   ")
            .input('R', Items.REDSTONE_BLOCK)
            .input('G', Items.GOLD_INGOT)
            .criterion("has_redstone_block", RecipeProvider.conditionsFromItem(Items.REDSTONE_BLOCK))
            .offerTo(exporter, "redstone_helmet");
            
        // ========== SHEPHERD/PASTORAL PATH ==========
        // Masterwork Shears - Blacksmith
        ShapedRecipeBuilder.create(ModItems.IRON_SHEARS_MASTERWORK)
            .pattern(" I ")
            .pattern("IDI")
            .pattern(" I ")
            .input('I', Items.IRON_INGOT)
            .input('D', Items.DIAMOND)
            .criterion("has_diamond", RecipeProvider.conditionsFromItem(Items.DIAMOND))
            .offerTo(exporter, "iron_shears_masterwork");
            
        // Butcher Knife - Blacksmith + Butcher
        ShapedRecipeBuilder.create(ModItems.BUTCHER_KNIFE)
            .pattern("  I")
            .pattern(" II")
            .pattern("O  ")
            .input('I', Items.IRON_INGOT)
            .input('O', Items.OAK_PLANKS)
            .criterion("has_iron", RecipeProvider.conditionsFromItem(Items.IRON_INGOT))
            .offerTo(exporter, "butcher_knife");
            
        // Tanners Bucket - Leather worker
        ShapedRecipeBuilder.create(ModItems.TANNERS_BUCKET)
            .pattern("LLL")
            .pattern("L L")
            .pattern("L L")
            .input('L', Items.LEATHER)
            .criterion("has_leather", RecipeProvider.conditionsFromItem(Items.LEATHER))
            .offerTo(exporter, "tanners_bucket");
            
        // ========== TRAPPER/HUNTER PATH ==========
        // Iron Cage - Blacksmith
        ShapedRecipeBuilder.create(ModItems.IRON_CAGE)
            .pattern("III")
            .pattern("I I")
            .pattern("III")
            .input('I', Items.IRON_BARS)
            .criterion("has_iron_bars", RecipeProvider.conditionsFromItem(Items.IRON_BARS))
            .offerTo(exporter, "iron_cage");
            
        // Hunter Crossbow - Blacksmith advanced
        ShapedRecipeBuilder.create(ModItems.HUNTER_CROSSBOW)
            .pattern("IDI")
            .pattern("OOO")
            .pattern(" S ")
            .input('I', Items.IRON_INGOT)
            .input('D', Items.DIAMOND)
            .input('O', Items.OAK_PLANKS)
            .input('S', Items.STRING)
            .criterion("has_string", RecipeProvider.conditionsFromItem(Items.STRING))
            .offerTo(exporter, "hunter_crossbow");
            
        // ========== POTTER/MASON PATH ==========
        // Masterwork Clay - Potter
        ShapelessRecipeBuilder.create(ModItems.CLAY_BLOCK_MASTERWORK)
            .input(Items.CLAY_BALL, 4)
            .input(Items.COAL)
            .criterion("has_clay", RecipeProvider.conditionsFromItem(Items.CLAY_BALL))
            .offerTo(exporter, "clay_block_masterwork");
            
        // Mason Blueprint - Mason specialization
        ShapedRecipeBuilder.create(ModItems.MASON_BLUEPRINT)
            .pattern("BBB")
            .pattern("P P")
            .pattern("   ")
            .input('B', Items.BRICKS)
            .input('P', ModItems.PARCHMENT)
            .criterion("has_parchment", RecipeProvider.conditionsFromItem(ModItems.PARCHMENT))
            .offerTo(exporter, "mason_blueprint");
            
        // ========== COOK/BREWMASTER PATH ==========
        // Kitchen Pot - Blacksmith
        ShapedRecipeBuilder.create(ModItems.KITCHEN_POT)
            .pattern("I I")
            .pattern("III")
            .pattern("   ")
            .input('I', Items.IRON_INGOT)
            .criterion("has_iron", RecipeProvider.conditionsFromItem(Items.IRON_INGOT))
            .offerTo(exporter, "kitchen_pot");
            
        // Brewmaster Keg - Carpenter + Iron
        ShapedRecipeBuilder.create(ModItems.BREWMASTER_KEG)
            .pattern("IOI")
            .pattern("O O")
            .pattern("IOI")
            .input('I', Items.IRON_INGOT)
            .input('O', Items.OAK_PLANKS)
            .criterion("has_planks", RecipeProvider.conditionsFromItem(Items.OAK_PLANKS))
            .offerTo(exporter, "brewmaster_keg");
            
        // ========== INTERLOCKING DEPENDENCIES ==========
        // These recipes require crafting chains across multiple professions
        
        // Mason needs Carpenter's scaffold
        ShapedRecipeBuilder.create(ModItems.MASON_SCAFFOLD, "scaffolding") // Need to add this item
            .pattern("S S")
            .pattern("SB ")
            .pattern("S S")
            .input('S', Items.STICK)
            .input('B', Items.BAMBOO)
            .criterion("has_bamboo", RecipeProvider.conditionsFromItem(Items.BAMBOO))
            .offerTo(exporter, "mason_scaffold");
    }
}
