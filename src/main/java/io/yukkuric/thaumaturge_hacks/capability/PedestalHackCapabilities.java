package io.yukkuric.thaumaturge_hacks.capability;

import com.leclowndu93150.thaumaturge.content.infusion.BlockEntityPedestal;
import com.leclowndu93150.thaumaturge.registry.TTBlockEntities;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.items.IItemHandler;

public final class PedestalHackCapabilities {
    private PedestalHackCapabilities() {
    }

    public static void register(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                TTBlockEntities.PEDESTAL.get(),
                (blockEntity, side) -> new PedestalItemHandler(blockEntity));
    }

    private record PedestalItemHandler(BlockEntityPedestal pedestal) implements IItemHandler {
        @Override
        public int getSlots() {
            return 1;
        }

        @Override
        public ItemStack getStackInSlot(int slot) {
            return pedestal.getItem();
        }

        @Override
        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            if (stack.isEmpty() || !pedestal.getItem().isEmpty()) {
                return stack;
            }
            if (!simulate) {
                pedestal.setItem(stack.copyWithCount(1));
            }
            return stack.getCount() == 1 ? ItemStack.EMPTY : stack.copyWithCount(stack.getCount() - 1);
        }

        @Override
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            ItemStack current = pedestal.getItem();
            if (amount <= 0 || current.isEmpty()) {
                return ItemStack.EMPTY;
            }
            if (!simulate) {
                pedestal.setItem(ItemStack.EMPTY);
            }
            return current.copyWithCount(1);
        }

        @Override
        public int getSlotLimit(int slot) {
            return 1;
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return !stack.isEmpty();
        }
    }
}
