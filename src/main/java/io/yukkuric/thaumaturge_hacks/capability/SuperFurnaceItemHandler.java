package io.yukkuric.thaumaturge_hacks.capability;

import com.leclowndu93150.thaumaturge.api.aspect.AspectIndexAccess;
import com.leclowndu93150.thaumaturge.content.essentia.advancedfurnace.BlockEntityAdvancedAlchemicalFurnace;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;

public class SuperFurnaceItemHandler extends ItemStackHandler {
    public SuperFurnaceItemHandler() {
        super(FurnaceHackLogic.CONTAINER_SIZE);
    }

    @Override
    public boolean isItemValid(int slot, ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        int points = AspectIndexAccess.of(stack).totalAmount();
        return points > 0
                && points <= BlockEntityAdvancedAlchemicalFurnace.MAX_ESSENTIA
                && points * BlockEntityAdvancedAlchemicalFurnace.HEAT_PER_ASPECT
                <= BlockEntityAdvancedAlchemicalFurnace.MAX_POWER;
    }
}
