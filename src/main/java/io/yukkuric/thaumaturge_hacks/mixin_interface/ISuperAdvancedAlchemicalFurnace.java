package io.yukkuric.thaumaturge_hacks.mixin_interface;

import net.neoforged.neoforge.energy.EnergyStorage;
import net.neoforged.neoforge.items.ItemStackHandler;

public interface ISuperAdvancedAlchemicalFurnace {
    ItemStackHandler getContainer();
    EnergyStorage getEnergyStorage();
    boolean hasPendingInput();
    int addIgnis(int amount);
    int addPerditio(int amount);
    int addAqua(int amount);
    int reduceCooldown(int amount);
}
