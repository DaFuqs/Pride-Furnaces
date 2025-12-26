package de.dafuqs.pridefurnaces;

import net.minecraft.core.*;
import net.minecraft.network.chat.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import org.jspecify.annotations.*;

public class PrideFurnaceBlockEntity extends AbstractFurnaceBlockEntity {
    
    private static final Component DEFAULT_NAME = Component.translatable("container.furnace");
    
    public PrideFurnaceBlockEntity(BlockPos pos, BlockState state) {
        super(PrideFurnaces.PRIDE_FURNACE_BLOCK_ENTITY_TYPE.get(), pos, state, RecipeType.SMELTING);
    }
    
    @Override
    protected @NonNull Component getDefaultName() {
        if (level != null) {
            return level.getBlockState(worldPosition).getBlock().getName();
        }
        return DEFAULT_NAME; // fallback
    }
    
    @Override
    protected @NonNull AbstractContainerMenu createMenu(int syncId, @NonNull Inventory playerInventory) {
        return new FurnaceMenu(syncId, playerInventory, this, this.dataAccess);
    }
    
}