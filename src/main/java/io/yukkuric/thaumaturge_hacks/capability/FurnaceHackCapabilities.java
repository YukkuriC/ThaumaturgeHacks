package io.yukkuric.thaumaturge_hacks.capability;

import com.leclowndu93150.thaumaturge.content.essentia.advancedfurnace.BlockEntityAdvancedAlchemicalFurnace;
import com.leclowndu93150.thaumaturge.registry.TTBlockEntities;
import com.leclowndu93150.thaumaturge.registry.TTBlocks;
import io.yukkuric.thaumaturge_hacks.mixin_interface.ISuperAdvancedAlchemicalFurnace;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.items.IItemHandler;

public final class FurnaceHackCapabilities {
    private static final Block[] STRUCTURE_PARTS = {
            TTBlocks.ADVANCED_ALCHEMICAL_FURNACE_NOZZLE.get(),
            TTBlocks.ADVANCED_ALCHEMICAL_FURNACE_CONSTRUCT_PLACEHOLDER.get(),
            TTBlocks.ADVANCED_ALCHEMICAL_FURNACE_ADVANCED_CONSTRUCT_PLACEHOLDER.get(),
            TTBlocks.ADVANCED_ALCHEMICAL_FURNACE_ALEMBIC_PLACEHOLDER.get()
    };
    private static final Block[] ITEM_HANDLER_PARTS = {
            TTBlocks.ADVANCED_ALCHEMICAL_FURNACE_CONSTRUCT_PLACEHOLDER.get(),
            TTBlocks.ADVANCED_ALCHEMICAL_FURNACE_ADVANCED_CONSTRUCT_PLACEHOLDER.get(),
            TTBlocks.ADVANCED_ALCHEMICAL_FURNACE_ALEMBIC_PLACEHOLDER.get()
    };

    private FurnaceHackCapabilities() {
    }

    public static void register(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                TTBlockEntities.ADVANCED_ALCHEMICAL_FURNACE.get(),
                (blockEntity, side) -> ((ISuperAdvancedAlchemicalFurnace) (Object) blockEntity).getContainer());
        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                TTBlockEntities.ADVANCED_ALCHEMICAL_FURNACE.get(),
                (blockEntity, side) -> ((ISuperAdvancedAlchemicalFurnace) (Object) blockEntity).getEnergyStorage());

        event.registerBlock(
                Capabilities.ItemHandler.BLOCK,
                (level, pos, state, blockEntity, side) -> itemHandlerAt(level, pos),
                ITEM_HANDLER_PARTS);
        event.registerBlock(
                Capabilities.EnergyStorage.BLOCK,
                (level, pos, state, blockEntity, side) -> energyStorageAt(level, pos),
                STRUCTURE_PARTS);
    }

    private static IItemHandler itemHandlerAt(BlockGetter level, BlockPos part) {
        BlockEntityAdvancedAlchemicalFurnace core = coreAt(level, part);
        return core == null ? null : ((ISuperAdvancedAlchemicalFurnace) (Object) core).getContainer();
    }

    private static IEnergyStorage energyStorageAt(BlockGetter level, BlockPos part) {
        BlockEntityAdvancedAlchemicalFurnace core = coreAt(level, part);
        return core == null ? null : ((ISuperAdvancedAlchemicalFurnace) (Object) core).getEnergyStorage();
    }

    private static BlockEntityAdvancedAlchemicalFurnace coreAt(BlockGetter level, BlockPos part) {
        for (int dy = 0; dy >= -1; dy--) {
            for (int dx = -1; dx <= 1; dx++) {
                for (int dz = -1; dz <= 1; dz++) {
                    BlockEntity blockEntity = level.getBlockEntity(part.offset(dx, dy, dz));
                    if (blockEntity instanceof BlockEntityAdvancedAlchemicalFurnace core) {
                        return core;
                    }
                }
            }
        }
        return null;
    }
}
