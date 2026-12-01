package io.yukkuric.thaumaturge_hacks;

import com.mojang.logging.LogUtils;
import io.yukkuric.thaumaturge_hacks.block.THBlocks;
import io.yukkuric.thaumaturge_hacks.item.THItems;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(ThaumaturgeHacksMod.MOD_ID)
public class ThaumaturgeHacksMod {
    public static final String MOD_ID = "thaumaturge_hacks";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static ResourceLocation modLoc(String path) {
        return ResourceLocation.tryBuild(MOD_ID, path);
    }

    public ThaumaturgeHacksMod(IEventBus modEventBus, ModContainer modContainer) {
        THItems.register(modEventBus);
        THBlocks.register(modEventBus);
    }
}
