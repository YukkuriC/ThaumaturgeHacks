package io.yukkuric.thaumaturge_hacks.mixin;

import com.leclowndu93150.thaumaturge.content.essentia.advancedfurnace.BlockEntityAdvancedAlchemicalFurnace;
import io.yukkuric.thaumaturge_hacks.capability.FurnaceHackLogic;
import io.yukkuric.thaumaturge_hacks.capability.SuperFurnaceItemHandler;
import io.yukkuric.thaumaturge_hacks.mixin_interface.ISuperAdvancedAlchemicalFurnace;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.energy.EnergyStorage;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockEntityAdvancedAlchemicalFurnace.class)
public abstract class MixinAdvancedAlchemicalFurnace implements ISuperAdvancedAlchemicalFurnace {
    private static final String CONTAINER_KEY = "ThaumaturgeHacksContainer";
    private static final String ENERGY_KEY = "ThaumaturgeHacksEnergy";

    // shadowed fields
    @Shadow
    private ItemStack input;
    @Shadow
    private int cooldown;
    @Shadow
    private int heat;
    @Shadow
    private int perditio;
    @Shadow
    private int aqua;

    // my storage
    private ItemStackHandler __itemStackHandler;
    private EnergyStorage __energyStorage;

    // hooks
    @Inject(method = "serverTick", at = @At("HEAD"))
    private static void onExtraTick(Level level, BlockPos pos, BlockState state, BlockEntityAdvancedAlchemicalFurnace furnace, CallbackInfo ci) {
        FurnaceHackLogic.tick(furnace);
    }

    @Inject(method = "saveAdditional", at = @At("HEAD"))
    private void onExtraSave(CompoundTag output, HolderLookup.Provider registries, CallbackInfo ci) {
        output.put(CONTAINER_KEY, getContainer().serializeNBT(registries));
        output.putInt(ENERGY_KEY, getEnergyStorage().getEnergyStored());
    }

    @Inject(method = "loadAdditional", at = @At("HEAD"))
    private void onExtraLoad(CompoundTag input, HolderLookup.Provider registries, CallbackInfo ci) {
        if (input.contains(CONTAINER_KEY)) {
            getContainer().deserializeNBT(registries, input.getCompound(CONTAINER_KEY));
        }
        if (input.contains(ENERGY_KEY)) {
            getEnergyStorage().receiveEnergy(input.getInt(ENERGY_KEY), false);
        }
    }

    // interface methods
    @Override
    public ItemStackHandler getContainer() {
        if (__itemStackHandler == null) {
            __itemStackHandler = new SuperFurnaceItemHandler();
        }
        return __itemStackHandler;
    }

    @Override
    public EnergyStorage getEnergyStorage() {
        if (__energyStorage == null) {
            __energyStorage = new EnergyStorage(FurnaceHackLogic.ENERGY_CAPACITY);
        }
        return __energyStorage;
    }

    @Override
    public boolean hasPendingInput() {
        if (!input.isEmpty()) {
            return true;
        }
        ItemStackHandler container = getContainer();
        for (int slot = 0; slot < container.getSlots(); slot++) {
            if (!container.getStackInSlot(slot).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int addIgnis(int amount) {
        int added = Math.min(amount, BlockEntityAdvancedAlchemicalFurnace.MAX_POWER - heat);
        if (added <= 0) {
            return 0;
        }
        heat += added;
        return added;
    }

    @Override
    public int addPerditio(int amount) {
        int added = Math.min(amount, BlockEntityAdvancedAlchemicalFurnace.MAX_POWER - perditio);
        if (added <= 0) {
            return 0;
        }
        perditio += added;
        return added;
    }

    @Override
    public int addAqua(int amount) {
        int added = Math.min(amount, BlockEntityAdvancedAlchemicalFurnace.MAX_POWER - aqua);
        if (added <= 0) {
            return 0;
        }
        aqua += added;
        return added;
    }

    @Override
    public int reduceCooldown(int amount) {
        int reduced = Math.min(amount, cooldown);
        if (reduced <= 0) {
            return 0;
        }
        cooldown -= reduced;
        return reduced;
    }
}
