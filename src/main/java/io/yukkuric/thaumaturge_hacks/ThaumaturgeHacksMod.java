package io.yukkuric.thaumaturge_hacks;

import com.leclowndu93150.thaumaturge.registry.TTCreativeTabs;
import com.mojang.logging.LogUtils;
import io.yukkuric.thaumaturge_hacks.attachment.RiftRodAttachments;
import io.yukkuric.thaumaturge_hacks.block.THBlocks;
import io.yukkuric.thaumaturge_hacks.capability.FurnaceHackCapabilities;
import io.yukkuric.thaumaturge_hacks.capability.PedestalHackCapabilities;
import io.yukkuric.thaumaturge_hacks.item.THItems;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;

@Mod(ThaumaturgeHacksMod.MOD_ID)
public class ThaumaturgeHacksMod {
    public static final String MOD_ID = "thaumaturge_hacks";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static ResourceLocation modLoc(String path) {
        return ResourceLocation.tryBuild(MOD_ID, path);
    }

    public ThaumaturgeHacksMod(IEventBus modEventBus, ModContainer modContainer) {
        RiftRodAttachments.register(modEventBus);
        THItems.register(modEventBus);
        THBlocks.register(modEventBus);
        modEventBus.addListener(FurnaceHackCapabilities::register);
        modEventBus.addListener(PedestalHackCapabilities::register);
        modEventBus.addListener(ThaumaturgeHacksMod::addCreativeTabItems);
    }

    private static void addCreativeTabItems(BuildCreativeModeTabContentsEvent event) {
        if (!event.getTabKey().equals(TTCreativeTabs.THAUMATURGE.getKey())) return;
        THItems.ITEMS.getEntries().forEach(item -> event.accept(item.get()));
        THBlocks.BLOCK_ITEMS.getEntries().forEach(item -> event.accept(item.get()));
    }
}
