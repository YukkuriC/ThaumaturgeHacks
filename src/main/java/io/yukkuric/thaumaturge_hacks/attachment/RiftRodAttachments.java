package io.yukkuric.thaumaturge_hacks.attachment;

import io.yukkuric.thaumaturge_hacks.ThaumaturgeHacksMod;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.*;

public class RiftRodAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, ThaumaturgeHacksMod.MOD_ID);

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<RiftRodChunkData>> RIFT_ROD_POS =
            ATTACHMENT_TYPES.register("rift_rod_pos", () -> AttachmentType.builder(RiftRodChunkData::new)
                    .serialize(RiftRodChunkData.CODEC.codec())
                    .build());

    public static void register(IEventBus bus) {
        ATTACHMENT_TYPES.register(bus);
    }
}
