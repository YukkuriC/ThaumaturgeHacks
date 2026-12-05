package io.yukkuric.thaumaturge_hacks.capability;

import com.leclowndu93150.thaumaturge.content.essentia.advancedfurnace.BlockEntityAdvancedAlchemicalFurnace;
import io.yukkuric.thaumaturge_hacks.mixin_interface.ISuperAdvancedAlchemicalFurnace;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.energy.EnergyStorage;
import net.neoforged.neoforge.items.ItemStackHandler;

import java.util.function.IntUnaryOperator;

public final class FurnaceHackLogic {
    public static final int CONTAINER_SIZE = 9;
    public static final int ENERGY_CAPACITY = 10_000_000;
    /** 10K FE = 1 centivis，即 1M FE = 1 vis = 100 centivis。 */
    public static final int FE_PER_CENTIVIS = 10_000;
    public static final int MAX_CENTIVIS_PER_ASPECT_PER_TICK = 100;
    /** 100K FE 抵消 1 tick 冷却。 */
    public static final int FE_PER_COOLDOWN = 100_000;
    public static final int MAX_COOLDOWN_REDUCTION = 20;

    private FurnaceHackLogic() {
    }

    public static void tick(BlockEntityAdvancedAlchemicalFurnace furnace) {
        ISuperAdvancedAlchemicalFurnace hack = (ISuperAdvancedAlchemicalFurnace) (Object) furnace;
        boolean changed = moveInput(furnace, hack.getContainer());
        changed |= convertEnergy(hack);
        if (changed) {
            furnace.setChanged();
        }
    }

    private static boolean moveInput(BlockEntityAdvancedAlchemicalFurnace furnace, ItemStackHandler container) {
        if (!furnace.isAssembled() || !furnace.input().isEmpty()) {
            return false;
        }
        for (int slot = 0; slot < container.getSlots(); slot++) {
            ItemStack stack = container.getStackInSlot(slot);
            if (stack.isEmpty()) {
                continue;
            }
            if (furnace.insertInput(stack)) {
                container.extractItem(slot, 1, false);
                return true;
            }
            return false;
        }
        return false;
    }

    private static boolean convertEnergy(ISuperAdvancedAlchemicalFurnace hack) {
        EnergyStorage energy = hack.getEnergyStorage();
        int storedBefore = energy.getEnergyStored();
        if (storedBefore <= 0) {
            return false;
        }
        convertAspect(energy, hack::addIgnis);
        convertAspect(energy, hack::addPerditio);
        convertAspect(energy, hack::addAqua);
        if (hack.hasPendingInput()) {
            int affordable = energy.getEnergyStored() / FE_PER_COOLDOWN;
            int request = Math.min(MAX_COOLDOWN_REDUCTION, affordable);
            if (request > 0) {
                int reduced = hack.reduceCooldown(request);
                if (reduced > 0) {
                    energy.extractEnergy(reduced * FE_PER_COOLDOWN, false);
                }
            }
        }
        return energy.getEnergyStored() != storedBefore;
    }

    private static void convertAspect(EnergyStorage energy, IntUnaryOperator add) {
        int available = energy.getEnergyStored() / FE_PER_CENTIVIS;
        int request = Math.min(MAX_CENTIVIS_PER_ASPECT_PER_TICK, available);
        if (request <= 0) {
            return;
        }
        int added = add.applyAsInt(request);
        if (added > 0) {
            energy.extractEnergy(added * FE_PER_CENTIVIS, false);
        }
    }
}
