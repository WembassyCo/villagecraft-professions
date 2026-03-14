package com.wembassy.villagecraft.profession;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.server.world.ServerWorld;

public class VillagerCraftEvents {
    
    public static final Event<ProfessionLevelUp> PROFESSION_LEVEL_UP = EventFactory.createArrayBacked(
        ProfessionLevelUp.class,
        callbacks -> (villager, data, newLevel) -> {
            for (ProfessionLevelUp callback : callbacks) {
                callback.onLevelUp(villager, data, newLevel);
            }
        }
    );
    
    public static final Event<VillagerAdvancement> PROFESSION_ADVANCE = EventFactory.createArrayBacked(
        VillagerAdvancement.class,
        callbacks -> (villager, oldProfession, newProfession) -> {
            for (VillagerAdvancement callback : callbacks) {
                callback.onAdvance(villager, oldProfession, newProfession);
            }
        }
    );
    
    @FunctionalInterface
    public interface ProfessionLevelUp {
        void onLevelUp(VillagerEntity villager, VillagerProfessionData data, int newLevel);
    }
    
    @FunctionalInterface
    public interface VillagerAdvancement {
        void onAdvance(VillagerEntity villager, Profession oldProfession, Profession newProfession);
    }
}
