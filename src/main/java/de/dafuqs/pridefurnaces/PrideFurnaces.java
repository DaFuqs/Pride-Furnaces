package de.dafuqs.pridefurnaces;

import com.mojang.logging.*;
import net.fabricmc.api.*;
import net.fabricmc.fabric.api.itemgroup.v1.*;
import net.minecraft.block.*;
import net.minecraft.block.entity.*;
import net.minecraft.item.*;
import net.minecraft.registry.*;
import net.minecraft.util.*;
import org.slf4j.*;

import java.util.*;

public class PrideFurnaces implements ModInitializer {

    public static final String MOD_ID = "pridefurnaces";
	protected static final Logger LOGGER = LogUtils.getLogger();
    
    public static final List<String> STUFF_TO_BE_PROUD_OF = List.of("ace", "agender", "aro", "bi", "gay", "genderqueer", "lesbian", "nonbinary", "pan", "trans");
    
    public static final List<Block> prideFurnaceBlocks = new ArrayList<>();
    public static BlockEntityType<? extends AbstractFurnaceBlockEntity> PRIDE_FURNACE_BLOCK_ENTITY_TYPE;
    
    private static void registerBlock(String name, Block block) {
        Registry.register(Registries.BLOCK, Identifier.of(MOD_ID, name), block);
    }

    private static void registerItem(String name, Item item) {
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name), item);
    }

    @Override
    public void onInitialize() {
        log("Registering blocks and items...");
    
        for(String pride : STUFF_TO_BE_PROUD_OF) {
            String blockID = pride + "_furnace";
            Block block = new PrideFurnaceBlock(AbstractBlock.Settings.copy(Blocks.FURNACE));
            registerBlock(blockID, block);
            registerItem(blockID, new BlockItem(block, new Item.Settings()));
            prideFurnaceBlocks.add(block);
        }
        
        Block[] blocks = prideFurnaceBlocks.toArray(new Block[0]);
        PRIDE_FURNACE_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.create(PrideFurnaceBlockEntity::new, blocks).build();
        Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(MOD_ID, "pride_furnace"), PRIDE_FURNACE_BLOCK_ENTITY_TYPE);
        
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {
            for(Block block : prideFurnaceBlocks) {
                entries.add(block);
            }
        });
        
        log("Startup finished!");
    }

    public static void log(String message) {
        LOGGER.info("[PrideFurnaces] " + message);
    }

}
