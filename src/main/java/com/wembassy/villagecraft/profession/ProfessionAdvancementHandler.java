package com.wembassy.villagecraft.profession;

import com.wembassy.villagecraft.VillageCraftMod;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class ProfessionAdvancementHandler {
    
    public static void register() {
        VillageCraftMod.LOGGER.info("Registering profession advancement handler");
        
        UseEntityCallback.EVENT.register((PlayerEntity player, World world, Hand hand, Entity entity, @Nullable EntityHitResult hitResult) -> {
            if (!(entity instanceof VillagerEntity)) {
                return ActionResult.PASS;
            }
            
            VillagerEntity villager = (VillagerEntity) entity;
            ItemStack itemStack = player.getStackInHand(hand);
            
            // Try to advance profession
            ActionResult result = ProfessionSystem.tryAdvanceProfession(villager, itemStack);
            
            if (result.isAccepted()) {
                // Play sound effect
                world.playSound(null, villager.getX(), villager.getY(), villager.getZ(),
                    SoundEvents.ENTITY_PLAYER_LEVELUP, SoundCategory.NEUTRAL, 1.0f, 1.0f);
                
                Profession newProf = ProfessionSystem.getVillagerProfession(villager);
                player.sendMessage(Text.translatable("villagecraft.profession.advanced", 
                    newProf.getTranslationKey()), true);
                
                return ActionResult.SUCCESS;
            }
            
            return ActionResult.PASS;
        });
        
        // Register level up rewards
        VillagerCraftEvents.PROFESSION_LEVEL_UP.register((villager, data, newLevel) -> {
            giveLevelUpRewards(villager, data.getProfession(), newLevel);
        });
    }
    
    private static void giveLevelUpRewards(VillagerEntity villager, Profession profession, int level) {
        // Reward logic based on profession and level
        // This could drop items, grant experience, etc.
    }
}
