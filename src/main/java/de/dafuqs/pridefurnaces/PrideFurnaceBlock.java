package de.dafuqs.pridefurnaces;

import net.minecraft.core.*;
import net.minecraft.stats.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.*;

public class PrideFurnaceBlock extends FurnaceBlock {
    
    public PrideFurnaceBlock(Properties settings) {
        super(settings);
    }
    
    public @NonNull BlockEntity newBlockEntity(@NonNull BlockPos pos, @NonNull BlockState state) {
        return new PrideFurnaceBlockEntity(pos, state);
    }
    
    protected void openContainer(Level world, @NonNull BlockPos pos, @NonNull Player player) {
        BlockEntity blockEntity = world.getBlockEntity(pos);
        if (blockEntity instanceof PrideFurnaceBlockEntity prideFurnaceBlockEntity) {
            player.openMenu(prideFurnaceBlockEntity);
            player.awardStat(Stats.INTERACT_WITH_FURNACE); // yeah, why not. It's a furnace after all
        }
    }
    
    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(@NonNull Level world, @NonNull BlockState state, @NonNull BlockEntityType<T> type) {
        return createFurnaceTicker(world, type, PrideFurnaces.PRIDE_FURNACE_BLOCK_ENTITY_TYPE.get());
    }
    
}
