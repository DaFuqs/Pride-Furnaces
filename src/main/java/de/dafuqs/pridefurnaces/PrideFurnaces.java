package de.dafuqs.pridefurnaces;

import com.mojang.logging.*;
import net.minecraft.core.registries.*;
import net.minecraft.resources.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import net.neoforged.bus.api.*;
import net.neoforged.fml.common.*;
import net.neoforged.neoforge.event.*;
import net.neoforged.neoforge.registries.*;
import org.slf4j.*;

import java.util.*;
import java.util.function.*;

@Mod(PrideFurnaces.MOD_ID)
public class PrideFurnaces {
	
	public static final String MOD_ID = "pridefurnaces";
	public static final Logger LOGGER = LogUtils.getLogger();
	
	public static final List<String> STUFF_TO_BE_PROUD_OF = List.of("ace", "agender", "aro", "bi", "gay", "genderqueer", "lesbian", "nonbinary", "pan", "trans");
	
	public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MOD_ID);
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
	public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MOD_ID);
	
	public static final Supplier<BlockEntityType<PrideFurnaceBlockEntity>> PRIDE_FURNACE_BLOCK_ENTITY_TYPE;
	
	static {
		for (String theThing : STUFF_TO_BE_PROUD_OF) {
			registerPrideFurnaceBlockAndItem(theThing);
		}
		PRIDE_FURNACE_BLOCK_ENTITY_TYPE = BLOCK_ENTITY_TYPES.register(
				"pride_furnace", () -> new BlockEntityType<>(PrideFurnaceBlockEntity::new, false, getBlocks())
		);
	}
	
	public PrideFurnaces(IEventBus modBus) {
		LOGGER.info("Registering blocks and items...");
		
		BLOCKS.register(modBus);
		ITEMS.register(modBus);
		BLOCK_ENTITY_TYPES.register(modBus);
		
		modBus.addListener(PrideFurnaces::buildCreativeModeTabContents);
		
		LOGGER.info("Startup finished!");
	}
	
	private static Block[] getBlocks() {
		Block[] blocks = new Block[BLOCKS.getEntries().size()];
		int i = 0;
		for (DeferredHolder<Block, ? extends Block> b : BLOCKS.getEntries()) {
			blocks[i] = b.get();
			i++;
		}
		
		return blocks;
	}
	
	private static DeferredBlock<? extends Block> registerPrideFurnaceBlockAndItem(String theThing) {
		String name = theThing + "_furnace";
		
		DeferredBlock<? extends Block> b = BLOCKS.register(name,
				identifier -> new PrideFurnaceBlock(
						BlockBehaviour.Properties.ofFullCopy(Blocks.FURNACE).setId(ResourceKey.create(Registries.BLOCK, identifier)))
		);
		ITEMS.register(name,
				identifier -> new BlockItem(
						b.get(),
						new Item.Properties()
								.setId(ResourceKey.create(Registries.ITEM, identifier))
								.useBlockDescriptionPrefix())
		);
		
		return b;
	}
	
	@SubscribeEvent
	public static void buildCreativeModeTabContents(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
			for (DeferredHolder<Item, ? extends Item> item : ITEMS.getEntries()) {
				event.accept(item.get());
			}
		}
	}
	
}
