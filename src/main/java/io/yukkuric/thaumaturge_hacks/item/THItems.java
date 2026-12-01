package io.yukkuric.thaumaturge_hacks.item;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import static io.yukkuric.thaumaturge_hacks.ThaumaturgeHacksMod.MOD_ID;

public class THItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
