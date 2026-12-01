package io.yukkuric.thaumaturge_hacks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import io.yukkuric.thaumaturge_hacks.block.RiftRodBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "com.leclowndu93150.thaumaturge.content.entity.RiftSegmentSweep")
public class RiftSegmentSweepMixin {
    @WrapOperation(method = "eraseBlockAlong", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;destroyBlock(Lnet/minecraft/core/BlockPos;Z)Z"))
    private static boolean thaumaturge_hacks$spareRiftRod(ServerLevel level, BlockPos pos, boolean drop, Operation<Boolean> original, @Local BlockState state) {
        if (state.getBlock() instanceof RiftRodBlock) return false;
        return original.call(level, pos, drop);
    }
}
