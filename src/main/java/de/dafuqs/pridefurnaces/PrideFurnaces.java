package de.dafuqs.pridefurnaces;

import com.mojang.logging.*;
import net.fabricmc.api.*;
import net.fabricmc.fabric.api.itemgroup.v1.*;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.resources.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import org.slf4j.*;

import java.util.*;

public class PrideFurnaces implements ModInitializer {

    public static final String MOD_ID = "pridefurnaces";
    public static final Logger LOGGER = LogUtils.getLogger();
    
    public static final List<String> STUFF_TO_BE_PROUD_OF = List.of("ace", "agender", "aro", "bi", "gay", "genderqueer", "lesbian", "nonbinary", "pan", "trans");
    
    public static final List<Block> prideFurnaceBlocks = new ArrayList<>();
    public static BlockEntityType<? extends AbstractFurnaceBlockEntity> PRIDE_FURNACE_BLOCK_ENTITY_TYPE;
    
    private static void registerBlock(Identifier id, Block block) {
        Registry.register(BuiltInRegistries.BLOCK, id, block);
    }
    
    private static void registerItem(Identifier id, Item item) {
        Registry.register(BuiltInRegistries.ITEM, id, item);
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Registering blocks and items...");
    
        for(String pride : STUFF_TO_BE_PROUD_OF) {
            Identifier blockID = Identifier.fromNamespaceAndPath(MOD_ID, pride + "_furnace");
            Block block = new PrideFurnaceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FURNACE).setId(ResourceKey.create(Registries.BLOCK, blockID)));
            registerBlock(blockID, block);
            registerItem(blockID, new BlockItem(block, new net.minecraft.world.item.Item.Properties().setId(ResourceKey.create(Registries.ITEM, blockID)).useBlockDescriptionPrefix()));
            prideFurnaceBlocks.add(block);
        }
        
        Block[] blocks = prideFurnaceBlocks.toArray(new Block[0]);
        
        PRIDE_FURNACE_BLOCK_ENTITY_TYPE = FabricBlockEntityTypeBuilder.create(PrideFurnaceBlockEntity::new, blocks).build();
        Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, "pride_furnace"), PRIDE_FURNACE_BLOCK_ENTITY_TYPE);
        
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(entries -> {
            for(Block block : prideFurnaceBlocks) {
                entries.accept(block);
            }
        });
        
        LOGGER.info("Startup finished!");
    }

}
