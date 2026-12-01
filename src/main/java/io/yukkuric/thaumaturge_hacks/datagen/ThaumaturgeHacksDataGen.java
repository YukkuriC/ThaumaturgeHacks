package io.yukkuric.thaumaturge_hacks.datagen;

import io.yukkuric.thaumaturge_hacks.ThaumaturgeHacksMod;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = ThaumaturgeHacksMod.MOD_ID)
public class ThaumaturgeHacksDataGen {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
    }
}
