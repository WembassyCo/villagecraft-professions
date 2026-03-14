package com.wembassy.villagecraft.recipe;

import com.wembassy.villagecraft.profession.Profession;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Defines which professions can craft which items and at what level.
 * Creates interlocking dependencies where professions depend on items from other professions.
 */
public class RecipeLocks {
    
    private static final Map<String, RecipeRequirement> CRAFTING_REQUIREMENTS = new HashMap<>();
    
    static {
        registerProfessionCraftingRequirements();
    }
    
    private static void registerProfessionCraftingRequirements() {
        // ========== MINER BRANCH (Foundation) ==========
        // Blacksmith crafts tools for everyone
        register("minecraft:iron_pickaxe", Profession.BLACKSMITH, 1);
        register("minecraft:iron_axe", Profession.BLACKSMITH, 1);
        register("minecraft:iron_hoe", Profession.BLACKSMITH, 1);
        register("minecraft:iron_shears", Profession.BLACKSMITH, 1);
        register("minecraft:iron_sword", Profession.BLACKSMITH, 1);
        
        // ========== MASON (Builds structures) ==========
        // Mason crafts bricks - needed by many
        register("villagecraft:refined_bricks", Profession.MASON, 1);
        register("villagecraft:mason_station", Profession.MASON, 2);
        register("villagecraft:decorative_stone", Profession.MASON, 2);
        
        // ========== CARPENTER (Woodwork) ==========
        // Carpenter needs mason's decorative stone for advanced stations
        register("minecraft:chest", Profession.CARPENTER, 1);
        register("villagecraft:inn_bed", Profession.CARPENTER, 2);
        register("villagecraft:carpenter_station", Profession.CARPENTER, 3);
        
        // ========== BREWMASTER (Fermentation) ==========
        // Needs carpenter's barrels
        register("villagecraft:keg_of_mead", Profession.BREWMASTER, 1);
        register("villagecraft:brewmaster_keg", Profession.BREWMASTER, 2);
        register("villagecraft:fermentation_vat", Profession.BREWMASTER, 3);
        
        // ========== TEACHER/LIBRARIAN (Knowledge) ==========
        // Needs mason's stone for bookshelves
        register("villagecraft:codex_lexicanum", Profession.VETERAN_LIBRARIAN, 1);
        register("villagecraft:enchanter_scroll", Profession.ENCHANTER, 2);
        
        // ========== LEATHER WORKER (Armor) ==========
        // Needs iron from blacksmith for tools
        register("villagecraft:leather_armor_upgrade", Profession.LEATHER_WORKER, 1);
        register("villagecraft:druid_tunic", Profession.LEATHER_WORKER, 2);
        register("villagecraft:beekeeper_suit", Profession.LEATHER_WORKER, 2);
        
        // ========== BEE KEEPER (Agriculture) ==========
        // Needs carpenter for hives, mason for flower pots
        register("villagecraft:honey_extractor", Profession.BEE_KEEPER, 1);
        register("villagecraft:honey_essence", Profession.BEE_KEEPER, 2);
        
        // ========== ENGINEER (Advanced automation) ==========
        // Needs everything - blacksmith, mason, redstone
        register("villagecraft:mechanical_parts", Profession.ENGINEER, 1);
        register("villagecraft:automation_schematic", Profession.ENGINEER, 3);
        
        // ========== DIPLOMAT (Trade) ==========
        // Needs merchant goods, mason for fancy blocks
        register("villagecraft:diplomat_seal", Profession.DIPLOMAT, 1);
        register("villagecraft:embassy_banner", Profession.DIPLOMAT, 2);
        
        // ========== MAYOR (Leadership) ==========
        // Needs carpenter for furniture, mason for building, diplomat for docs
        register("villagecraft:zoning_guide", Profession.MAYOR, 1);
        register("villagecraft:civic_hall_block", Profession.MAYOR, 2);
        
        // ========== GUILDMASTER (Organization) ==========
        // Needs librarian knowledge, mayor's authority
        register("villagecraft:guild_crown", Profession.GUILDMASTER, 1);
        
        // ========== CAPTAIN (Military) ==========
        // Needs blacksmith weapons, knight training
        register("villagecraft:captain_badge", Profession.CAPTAIN_OF_THE_GUARD, 1);
        
        // ========== INTERLOCKING CHAIN EXAMPLES ==========
        // Mason needs Carpenter's wood frames
        register("villagecraft:mason_scaffold", Profession.CARPENTER, 2);
        
        // Carpenter needs Blacksmith's nails
        register("minecraft:iron_nugget", Profession.BLACKSMITH, 1); // Used for nails
        
        // Engineer needs Mason's stone bricks + Blacksmith's iron
        register("villagecraft:gear_assembly", Profession.ENGINEER, 1);
        
        // Brewmaster needs Bee Keeper's honey essence
        register("villagecraft:honey_mead_blend", Profession.BREWMASTER, 2);
        
        // Merchant needs Carpenter's chests
        // Already handled by chest recipe above
        
        // Teacher needs Mason's bookshelves
        register("villagecraft:lexicon_stand", Profession.MASON, 3);
        
        // Bard instruments need Carpenter AND Blacksmith
        register("villagecraft:lute", Profession.CARPENTER, 2); // Needs carpenter for body
        // But also needs blacksmith for metal parts (interlocking in recipe)
    }
    
    private static void register(String itemId, Profession profession, int level) {
        CRAFTING_REQUIREMENTS.put(itemId, new RecipeRequirement(profession, level));
    }
    
    public static boolean canCraft(Profession profession, int level, String itemId) {
        RecipeRequirement req = CRAFTING_REQUIREMENTS.get(itemId);
        if (req == null) return true; // No restriction by default
        return profession == req.profession && level >= req.level;
    }
    
    public static RecipeRequirement getRequirement(String itemId) {
        return CRAFTING_REQUIREMENTS.get(itemId);
    }
    
    public static Set<String> getAllLockedItems() {
        return new HashSet<>(CRAFTING_REQUIREMENTS.keySet());
    }
    
    public record RecipeRequirement(Profession profession, int level) {
        public boolean canCraft(Profession prof, int lvl) {
            return profession == prof && level <= lvl;
        }
    }
}
