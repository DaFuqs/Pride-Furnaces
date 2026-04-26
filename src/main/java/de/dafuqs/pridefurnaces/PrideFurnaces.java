package de.dafuqs.pridefurnaces;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.List;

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

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(entries -> {
            for(Block block : prideFurnaceBlocks) {
                entries.accept(block);
            }
        });
        
        LOGGER.info("Startup finished!");
    }

}
