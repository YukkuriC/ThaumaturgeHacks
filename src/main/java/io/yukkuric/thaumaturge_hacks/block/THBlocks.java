package io.yukkuric.thaumaturge_hacks.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static io.yukkuric.thaumaturge_hacks.ThaumaturgeHacksMod.MOD_ID;

public class THBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MOD_ID);
    public static final DeferredRegister.Items BLOCK_ITEMS = DeferredRegister.createItems(MOD_ID);

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
        BLOCK_ITEMS.register(bus);
    }

    private static <B extends Block> DeferredBlock<B> build(String name, Supplier<B> block) {
        var ret = BLOCKS.register(name, block);
        BLOCK_ITEMS.registerSimpleBlockItem(name, ret);
        return ret;
    }

    private static BlockBehaviour.Properties rodProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.TERRACOTTA_PURPLE)
                .forceSolidOn()
                .requiresCorrectToolForDrops()
                .strength(3.0F, 6.0F)
                .explosionResistance(Float.MAX_VALUE)
                .sound(SoundType.COPPER)
                .noOcclusion();
    }

    public static final DeferredBlock<RiftRodBlock> RIFT_ROD_THAUMIUM = build("rift_rod_thaumium", () -> new RiftRodBlock(rodProperties(), 2));
    public static final DeferredBlock<RiftRodBlock> RIFT_ROD_VOID = build("rift_rod_void", () -> new RiftRodBlock(rodProperties(), 3));
}
