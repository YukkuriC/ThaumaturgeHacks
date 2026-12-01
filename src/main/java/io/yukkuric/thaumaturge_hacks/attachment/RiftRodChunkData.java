package io.yukkuric.thaumaturge_hacks.attachment;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.neoforged.neoforge.common.util.INBTSerializable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class RiftRodChunkData implements INBTSerializable<CompoundTag> {
    private static final String POSITIONS_KEY = "positions";
    private static final Codec<Set<BlockPos>> POSITIONS_CODEC = BlockPos.CODEC.listOf().xmap(HashSet::new, ArrayList::new);

    private final Set<BlockPos> positions = new HashSet<>();

    public Set<BlockPos> positions() {
        return positions;
    }

    @Override
    public CompoundTag serializeNBT(HolderLookup.Provider provider) {
        if (positions.isEmpty()) return null;
        var tag = new CompoundTag();
        tag.put(POSITIONS_KEY, POSITIONS_CODEC.encodeStart(NbtOps.INSTANCE, positions).getOrThrow());
        return tag;
    }

    @Override
    public void deserializeNBT(HolderLookup.Provider provider, CompoundTag tag) {
        positions.clear();
        positions.addAll(POSITIONS_CODEC.parse(NbtOps.INSTANCE, tag.getList(POSITIONS_KEY, Tag.TAG_LIST)).getOrThrow());
    }
}
