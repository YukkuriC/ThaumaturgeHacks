package io.yukkuric.thaumaturge_hacks.datagen;

import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.data.worldgen.aspect.AspectBootstrap;
import io.yukkuric.thaumaturge_hacks.ThaumaturgeHacksMod;
import net.minecraft.core.RegistrySetBuilder;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Set;

@EventBusSubscriber(modid = ThaumaturgeHacksMod.MOD_ID)
public class ThaumaturgeHacksDataGen {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        event.createDatapackRegistryObjects(
                new RegistrySetBuilder().add(IAspect.REGISTRY_KEY, AspectBootstrap::bootstrap),
                Set.of());
        event.createProvider(ThaumaturgeHacksRecipeProvider::new);
    }
}
