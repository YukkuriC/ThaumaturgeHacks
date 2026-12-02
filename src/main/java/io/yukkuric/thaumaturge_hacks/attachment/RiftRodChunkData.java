package io.yukkuric.thaumaturge_hacks.attachment;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;

import java.util.*;

public final class RiftRodChunkData {
    public static final MapCodec<RiftRodChunkData> CODEC = BlockPos.CODEC
            .listOf()
            .optionalFieldOf("positions", List.of())
            .xmap(RiftRodChunkData::new, data -> List.copyOf(data.positions));

    private final Set<BlockPos> positions = new HashSet<>();

    public RiftRodChunkData() {
    }

    private RiftRodChunkData(List<BlockPos> positions) {
        this.positions.addAll(positions);
    }

    public Set<BlockPos> positions() {
        return positions;
    }
}
