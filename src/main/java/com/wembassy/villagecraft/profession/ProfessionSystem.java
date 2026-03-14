package com.wembassy.villagecraft.profession;

import com.wembassy.villagecraft.VillageCraftMod;
import com.wembassy.villagecraft.item.ModItems;
import com.wembassy.villagecraft.recipe.RecipeLocks;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;

public class ProfessionSystem {
    
    public static void register() {
        VillageCraftMod.LOGGER.info("Registering profession system");
        ProfessionAdvancementHandler.register();
    }
    
    public static void onVillagerLoad(VillagerEntity villager, ServerWorld world) {
        VillagerProfessionData data = getVillagerData(villager);
        if (data != null) {
            // Sync data if needed
        }
    }
    
    public static ActionResult tryAdvanceProfession(VillagerEntity villager, ItemStack item) {
        VillagerProfessionData data = getVillagerData(villager);
        if (data == null) return ActionResult.PASS;
        
        Profession currentProfession = data.getProfession();
        int currentLevel = data.getLevel();
        
        String itemId = item.getItem().toString();
        
        // Check all possible advancements from current profession
        for (Profession prof : Profession.values()) {
            if (prof.getParent() == currentProfession) {
                String requiredItem = prof.getRequiredItem();
                if (requiredItem != null && requiredItem.equals(itemId)) {
                    if (currentLevel >= prof.getRequiredLevel()) {
                        // Advance the villager
                        data.setProfession(prof);
                        data.setLevel(1); // Reset to level 1 of new profession
                        item.decrement(1);
                        return ActionResult.SUCCESS;
                    }
                }
            }
        }
        
        return ActionResult.PASS;
    }
    
    public static void addExperience(VillagerEntity villager, int amount) {
        VillagerProfessionData data = getVillagerData(villager);
        if (data != null) {
            int oldLevel = data.getLevel();
            data.addExperience(amount);
            int newLevel = data.getLevel();
            
            if (newLevel > oldLevel) {
                // Level up event - villager can receive advancements
                VillagerCraftEvents.PROFESSION_LEVEL_UP.invoker().onLevelUp(villager, data, newLevel);
            }
        }
    }
    
    private static VillagerProfessionData getVillagerData(VillagerEntity villager) {
        return ((VillagerDataAccessor)villager).villagecraft_getProfessionData();
    }
    
    public static Profession getVillagerProfession(VillagerEntity villager) {
        VillagerProfessionData data = getVillagerData(villager);
        return data != null ? data.getProfession() : Profession.UNEMPLOYED;
    }
    
    public static int getVillagerLevel(VillagerEntity villager) {
        VillagerProfessionData data = getVillagerData(villager);
        return data != null ? data.getLevel() : 0;
    }
    
    public static boolean canCraftProfessionItem(VillagerEntity villager, String itemId) {
        Profession prof = getVillagerProfession(villager);
        int level = getVillagerLevel(villager);
        
        // Check if this profession can craft this item
        return RecipeLocks.canCraft(prof, level, itemId);
    }
}
