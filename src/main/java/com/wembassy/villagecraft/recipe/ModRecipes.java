package com.wembassy.villagecraft.recipe;

import com.wembassy.villagecraft.VillageCraftMod;

/**
 * Recipe registration class.
 * Recipes are loaded automatically from data/villagecraft/recipes/ JSON files.
 * This class handles runtime recipe registration if needed.
 */
public class ModRecipes {
    
    public static void register() {
        VillageCraftMod.LOGGER.info("Registering VillageCraft recipes (JSON-based)");
        // Recipes are automatically loaded from data/villagecraft/recipes/
        // No runtime registration needed for standard crafting recipes
    }
}
