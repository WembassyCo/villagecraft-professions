package com.wembassy.villagecraft.trades;

import com.wembassy.villagecraft.VillageCraftMod;
import com.wembassy.villagecraft.item.ModItems;
import com.wembassy.villagecraft.profession.Profession;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradeOffers;

import java.util.HashMap;
import java.util.Map;

/**
 * Defines custom trades for each profession.
 * Higher level villagers unlock better trades.
 */
public class ProfessionTrades {
    
    // Trade factories by profession
    private static final Map<Profession, Int2ObjectMap<TradeOffers.Factory[]>> TRADE_FACTORIES = new HashMap<>();
    
    public static void register() {
        VillageCraftMod.LOGGER.info("Registering profession trades");
        
        registerWorkerTrades();
        registerMerchantTrades();
        registerBlacksmithTrades();
        registerCarpenterTrades();
        registerMasonTrades();
        registerLibrarianTrades();
        registerFarmerTrades();
        registerHunterTrades();
        registerBardTrades();
        
        // Apply all trades
        for (Map.Entry<Profession, Int2ObjectMap<TradeOffers.Factory[]>> entry : TRADE_FACTORIES.entrySet()) {
            Profession profession = entry.getKey();
            // Note: In a real implementation, we'd register these with the villager profession system
            // For now, the trades are stored and can be applied
        }
    }
    
    private static void registerWorkerTrades() {
        // Level 1 Worker: Basic labor
        addTrade(Profession.WORKER, 1,
            new SimpleTrade(Items.IRON_NUGGET, 10, ModItems.BRASS_INGOT, 1, 2, 2),
            new SimpleTrade(Items.WHEAT, 20, Items.BREAD, 6, 4, 2)
        );
        
        // Level 2 Worker: Better deals
        addTrade(Profession.WORKER, 2,
            new SimpleTrade(Items.STONE, 32, ModItems.REFINED_CLAY, 4, 8, 5),
            new SimpleTrade(Items.OAK_LOG, 16, ModItems.LUMBER_CUTS, 8, 6, 5)
        );
        
        // Level 3 Worker: Ready to advance
        addTrade(Profession.WORKER, 3,
            new SimpleTrade(Items.IRON_INGOT, 4, ModItems.PROFESSION_TOKEN, 1, 2, 10),
            new SimpleTrade(Items.DIAMOND, 1, ModItems.ARCHITECT_COMPASS, 1, 1, 20)
        );
    }
    
    private static void registerMerchantTrades() {
        // Merchant specializes in emeralds and currency trades
        addTrade(Profession.MERCHANT, 1,
            new SimpleTrade(Items.WHEAT, 20, Items.EMERALD, 1, 16, 2),
            new SimpleTrade(Items.CARROT, 22, Items.EMERALD, 1, 16, 2)
        );
        
        addTrade(Profession.MERCHANT, 2,
            new SimpleTrade(Items.EMERALD, 5, ModItems.MERCHANT_SIGNET, 1, 4, 5),
            new SimpleTrade(Items.OAK_PLANKS, 10, Items.EMERALD, 1, 12, 3)
        );
        
        addTrade(Profession.TRADER, 3,
            new SimpleTrade(Items.EMERALD_BLOCK, 1, ModItems.TRADER_CHARTER, 1, 2, 15),
            new SimpleTrade(Items.EMERALD, 10, Items.EXPERIENCE_BOTTLE, 1, 4, 10)
        );
    }
    
    private static void registerBlacksmithTrades() {
        // Blacksmish crafts and sells tools
        addTrade(Profession.BLACKSMITH, 1,
            new SimpleTrade(Items.EMERALD, 4, Items.IRON_PICKAXE, 1, 4, 5),
            new SimpleTrade(Items.EMERALD, 3, Items.IRON_AXE, 1, 4, 5),
            new SimpleTrade(Items.EMERALD, 3, Items.IRON_SHOVEL, 1, 4, 5),
            new SimpleTrade(Items.IRON_INGOT, 4, Items.EMERALD, 1, 12, 2)
        );
        
        addTrade(Profession.BLACKSMITH, 2,
            new SimpleTrade(Items.EMERALD, 10, Items.IRON_SWORD, 1, 3, 8),
            new SimpleTrade(Items.EMERALD, 6, Items.SHIELD, 1, 3, 8),
            new SimpleTrade(Items.EMERALD, 8, ModItems.BRASS_KNUCKLES, 1, 2, 10)
        );
        
        addTrade(Profession.BLACKSMITH, 3,
            new SimpleTrade(Items.DIAMOND, 2, ModItems.ANVIL_HAMMER, 1, 1, 20),
            new SimpleTrade(Items.EMERALD, 15, Items.DIAMOND_SWORD, 1, 2, 15)
        );
        
        // Engineer sells redstone components
        addTrade(Profession.ENGINEER, 3,
            new SimpleTrade(Items.EMERALD, 8, Items.REDSTONE_BLOCK, 4, 6, 12),
            new SimpleTrade(Items.EMERALD_BLOCK, 2, ModItems.ENGINEER_HAT, 1, 1, 25)
        );
    }
    
    private static void registerCarpenterTrades() {
        // Carpenter sells wood items
        addTrade(Profession.CARPENTER, 1,
            new SimpleTrade(Items.EMERALD, 1, Items.OAK_PLANKS, 8, 16, 2),
            new SimpleTrade(Items.OAK_LOG, 8, Items.EMERALD, 1, 12, 2)
        );
        
        addTrade(Profession.CARPENTER, 2,
            new SimpleTrade(Items.EMERALD, 3, Items.CHEST, 1, 8, 5),
            new SimpleTrade(Items.EMERALD, 2, Items.LADDER, 12, 8, 4),
            new SimpleTrade(Items.EMERALD, 4, Items.CRAFTING_TABLE, 1, 4, 5)
        );
        
        addTrade(Profession.CARPENTER, 3,
            new SimpleTrade(Items.EMERALD, 10, ModItems.CARPENTER_TOOLS, 1, 2, 15),
            new SimpleTrade(Items.EMERALD, 8, ModItems.LUTE, 1, 2, 10)
        );
        
        addTrade(Profession.BUILDER, 3,
            new SimpleTrade(Items.EMERALD, 6, ModItems.BUILDERS_SQUARE, 1, 4, 8),
            new SimpleTrade(Items.EMERALD_BLOCK, 1, ModItems.GUEST_BED, 1, 2, 15)
        );
    }
    
    private static void registerMasonTrades() {
        // Mason sells stone and brick items
        addTrade(Profession.MASON, 1,
            new SimpleTrade(Items.EMERALD, 1, Items.BRICKS, 10, 16, 2),
            new SimpleTrade(Items.EMERALD, 1, Items.STONE, 16, 16, 2)
        );
        
        addTrade(Profession.MASON, 2,
            new SimpleTrade(Items.EMERALD, 3, Items.CHISELED_STONE_BRICKS, 16, 8, 5),
            new SimpleTrade(Items.EMERALD, 4, ModItems.MASON_BLUEPRINT, 1, 4, 8)
        );
        
        addTrade(Profession.MASON, 3,
            new SimpleTrade(Items.DIAMOND, 2, ModItems.REFINED_BRICKS, 32, 4, 12),
            new SimpleTrade(Items.EMERALD_BLOCK, 1, ModItems.MASON_STATION, 1, 2, 20)
        );
    }
    
    private static void registerLibrarianTrades() {
        // Teacher/Librarian sells knowledge items
        addTrade(Profession.TEACHER, 1,
            new SimpleTrade(Items.EMERALD, 5, Items.BOOK, 1, 8, 4),
            new SimpleTrade(Items.PAPER, 24, Items.EMERALD, 1, 12, 2)
        );
        
        addTrade(Profession.VETERAN_LIBRARIAN, 3,
            new SimpleTrade(Items.EMERALD, 20, ModItems.CODEX_LEXICANUM, 1, 2, 20),
            new SimpleTrade(Items.EMERALD, 15, Items.ENCHANTED_BOOK, 1, 2, 15)
        );
        
        addTrade(Profession.ENCHANTER, 3,
            new SimpleTrade(Items.EMERALD_BLOCK, 1, ModItems.CURSE_OF_BINDING_BOOK, 1, 1, 30)
        );
    }
    
    private static void registerFarmerTrades() {
        // Farmer sells food and crops
        addTrade(Profession.VETERAN_FARMER, 1,
            new SimpleTrade(Items.WHEAT_SEEDS, 20, Items.EMERALD, 1, 12, 2),
            new SimpleTrade(Items.EMERALD, 1, Items.BREAD, 4, 16, 2)
        );
        
        addTrade(Profession.VETERAN_FARMER, 2,
            new SimpleTrade(Items.PUMPKIN, 6, Items.EMERALD, 1, 8, 4),
            new SimpleTrade(Items.MELON_SLICE, 8, Items.EMERALD, 1, 8, 4)
        );
        
        addTrade(Profession.VETERAN_FARMER, 3,
            new SimpleTrade(Items.EMERALD, 8, ModItems.IRON_HOE_MASTERWORK, 1, 2, 10),
            new SimpleTrade(Items.HONEY_BOTTLE, 4, Items.EMERALD, 1, 6, 8)
        );
        
        addTrade(Profession.HERBALIST, 3,
            new SimpleTrade(Items.EMERALD, 6, ModItems.BOWL_OF_MUSHROOM_SOUP, 1, 4, 8),
            new SimpleTrade(Items.EMERALD, 8, Items.GLOWSTONE_DUST, 4, 6, 10)
        );
    }
    
    private static void registerHunterTrades() {
        // Hunter sells hunting gear and loot
        addTrade(Profession.TRAPPER, 1,
            new SimpleTrade(Items.LEATHER, 6, Items.EMERALD, 1, 12, 2),
            new SimpleTrade(Items.STRING, 20, Items.EMERALD, 1, 12, 2)
        );
        
        addTrade(Profession.TRAPPER, 2,
            new SimpleTrade(Items.RABBIT_HIDE, 4, Items.EMERALD, 1, 8, 4),
            new SimpleTrade(Items.EMERALD, 3, ModItems.IRON_CAGE, 1, 6, 5)
        );
        
        addTrade(Profession.HUNTER, 3,
            new SimpleTrade(Items.EMERALD, 12, ModItems.HUNTER_CROSSBOW, 1, 2, 15),
            new SimpleTrade(Items.FEATHER, 16, Items.EMERALD, 1, 8, 5)
        );
    }
    
    private static void registerBardTrades() {
        // Bard sells entertainment/gifts
        addTrade(Profession.BARD, 1,
            new SimpleTrade(Items.EMERALD, 2, Items.NOTE_BLOCK, 1, 8, 5)
        );
        
        addTrade(Profession.BARD, 2,
            new SimpleTrade(Items.EMERALD, 8, ModItems.LUTE, 1, 3, 10),
            new SimpleTrade(Items.EMERALD, 6, ModItems.DRUM, 1, 3, 8)
        );
        
        addTrade(Profession.BARD, 3,
            new SimpleTrade(Items.EMERALD, 12, ModItems.GUITAR, 1, 2, 15),
            new SimpleTrade(Items.EMERALD_BLOCK, 1, ModItems.MICROPHONE, 1, 1, 25)
        );
    }
    
    @SafeVarargs
    private static void addTrade(Profession profession, int level, TradeOffers.Factory... factories) {
        Int2ObjectMap<TradeOffers.Factory[]> levels = TRADE_FACTORIES.computeIfAbsent(profession, 
            k -> new Int2ObjectOpenHashMap<>());
        levels.put(level, factories);
    }
    
    public static TradeOffers.Factory[] getTrades(Profession profession, int level) {
        Int2ObjectMap<TradeOffers.Factory[]> levels = TRADE_FACTORIES.get(profession);
        if (levels == null) return new TradeOffers.Factory[0];
        return levels.getOrDefault(level, new TradeOffers.Factory[0]);
    }
    
    /**
     * Simple trade implementation
     */
    private static class SimpleTrade implements TradeOffers.Factory {
        private final net.minecraft.util.math.random.Random random = net.minecraft.util.math.random.Random.create();
        private final Object buyItem;
        private final int buyCount;
        private final Object sellItem;
        private final int sellCount;
        private final int maxUses;
        private final int experience;
        private final int priceMultiplier;
        
        SimpleTrade(Object buyItem, int buyCount, Object sellItem, int sellCount, 
                    int maxUses, int experience) {
            this.buyItem = buyItem;
            this.buyCount = buyCount;
            this.sellItem = sellItem;
            this.sellCount = sellCount;
            this.maxUses = maxUses;
            this.experience = experience;
            this.priceMultiplier = 10; // 0.1 price variation
        }
        
        @Override
        public TradeOffer create(net.minecraft.entity.Entity entity, net.minecraft.util.math.random.Random random) {
            ItemStack buy = buyItem instanceof net.minecraft.item.Item ? 
                new ItemStack((net.minecraft.item.Item) buyItem, buyCount) :
                new ItemStack(((net.minecraft.item.ItemConvertible) buyItem).asItem(), buyCount);
                
            ItemStack sell = sellItem instanceof net.minecraft.item.Item ? 
                new ItemStack((net.minecraft.item.Item) sellItem, sellCount) :
                new ItemStack(((net.minecraft.item.ItemConvertible) sellItem).asItem(), sellCount);
                
            return new TradeOffer(buy, sell, maxUses, experience, priceMultiplier);
        }
    }
}
