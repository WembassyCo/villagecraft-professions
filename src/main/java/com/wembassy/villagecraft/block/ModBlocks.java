package com.wembassy.villagecraft.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import com.wembassy.villagecraft.VillageCraftMod;

public class ModBlocks {
    // Mason blocks
    public static final Block REFINED_BRICKS = registerWithItem("refined_bricks",
        new Block(AbstractBlock.Settings.create()
            .sounds(BlockSoundGroup.STONE)
            .hardness(2.0f)
            .resistance(6.0f)));
    
    // Building blocks
    public static final Block DECORATIVE_STONE = registerWithItem("decorative_stone",
        new Block(AbstractBlock.Settings.create()
            .sounds(BlockSoundGroup.STONE)
            .hardness(1.5f)));
    
    // Masonry station
    public static final Block MASON_STATION = registerWithItem("mason_station",
        new Block(AbstractBlock.Settings.create()
            .sounds(BlockSoundGroup.STONE)
            .hardness(2.5f)));
    
    // Carpenter station
    public static final Block CARPENTER_STATION = registerWithItem("carpenter_station",
        new Block(AbstractBlock.Settings.create()
            .sounds(BlockSoundGroup.WOOD)
            .hardness(2.0f)));
    
    // Brewing blocks
    public static final Block FERMENTATION_VAT = registerWithItem("fermentation_vat",
        new Block(AbstractBlock.Settings.create()
            .sounds(BlockSoundGroup.WOOD)
            .hardness(1.5f)));
    
    // Inn blocks
    public static final Block INN_BED = registerWithItem("inn_bed",
        new Block(AbstractBlock.Settings.create()
            .sounds(BlockSoundGroup.WOOD)
            .hardness(1.0f)));
    
    private static Block registerWithItem(String name, Block block) {
        Block registered = Registry.register(Registries.BLOCK, new Identifier(VillageCraftMod.MOD_ID, name), block);
        Registry.register(Registries.ITEM, new Identifier(VillageCraftMod.MOD_ID, name), 
            new BlockItem(registered, new Item.Settings()));
        return registered;
    }
    
    private static Block register(String name, Block block) {
        return Registry.register(Registries.BLOCK, new Identifier(VillageCraftMod.MOD_ID, name), block);
    }
    
    public static void register() {
        VillageCraftMod.LOGGER.info("Registering VillageCraft blocks");
    }
}
