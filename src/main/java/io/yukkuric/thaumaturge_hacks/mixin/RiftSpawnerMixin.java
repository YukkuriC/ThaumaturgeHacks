package io.yukkuric.thaumaturge_hacks.mixin;

import com.leclowndu93150.thaumaturge.content.entity.EntityFluxRift;
import com.llamalad7.mixinextras.sugar.Local;
import io.yukkuric.thaumaturge_hacks.attachment.RiftRodAttachments;
import io.yukkuric.thaumaturge_hacks.block.RiftRodBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Set;

@Mixin(targets = "com.leclowndu93150.thaumaturge.content.entity.RiftSpawner")
public class RiftSpawnerMixin {
    @Inject(method = "spawnNear", at = @At(value = "INVOKE", target = "Lcom/leclowndu93150/thaumaturge/content/entity/EntityFluxRift;moveTo(DDDFF)V", shift = At.Shift.AFTER))
    private static void thaumaturge_hacks$redirectToRiftRod(ServerLevel level, BlockPos origin, CallbackInfo ci, @Local EntityFluxRift rift) {
        LevelChunk chunk = level.getChunkAt(rift.blockPosition());
        Set<BlockPos> positions = chunk.getData(RiftRodAttachments.RIFT_ROD_POS).positions();
        if (positions.isEmpty()) return;

        if (positions.removeIf(pos -> !(level.getBlockState(pos).getBlock() instanceof RiftRodBlock))) {
            chunk.setUnsaved(true);
        }
        if (positions.isEmpty()) return;

        List<BlockPos> candidates = List.copyOf(positions);
        BlockPos target = candidates.get(rift.getRandom().nextInt(candidates.size()));
        Direction facing = level.getBlockState(target).getValue(DirectionalBlock.FACING);
        double distance = 1.0 + rift.getRandom().nextFloat() * 2.0;
        Vec3 spawnPos = new Vec3(target.getX() + 0.5, target.getY() + 0.5, target.getZ() + 0.5)
                .add(facing.getStepX() * distance, facing.getStepY() * distance, facing.getStepZ() * distance);
        rift.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, rift.getYRot(), rift.getXRot());
    }
}
