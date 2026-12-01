package io.yukkuric.thaumaturge_hacks.client;

import io.yukkuric.thaumaturge_hacks.ThaumaturgeHacksMod;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = ThaumaturgeHacksMod.MOD_ID, value = Dist.CLIENT)
public class THClient {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
    }
}
