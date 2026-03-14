package com.wembassy.villagecraft;

import com.wembassy.villagecraft.profession.ProfessionSystem;
import com.wembassy.villagecraft.item.ModItems;
import com.wembassy.villagecraft.block.ModBlocks;
import com.wembassy.villagecraft.recipe.ModRecipes;
import com.wembassy.villagecraft.trades.ProfessionTrades;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.entity.passive.VillagerEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VillageCraftMod implements ModInitializer {
    public static final String MOD_ID = "villagecraft";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing VillageCraft Professions");
        
        ModItems.register();
        ModBlocks.register();
        ModRecipes.register();
        ProfessionSystem.register();
        ProfessionTrades.register();
        
        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (entity instanceof VillagerEntity) {
                ProfessionSystem.onVillagerLoad((VillagerEntity) entity, world);
            }
        });
        
        LOGGER.info("VillageCraft Professions loaded");
    }
}
