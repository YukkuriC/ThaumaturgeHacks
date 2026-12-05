package io.yukkuric.thaumaturge_hacks.mixin;

import com.leclowndu93150.thaumaturge.compat.jade.BlockDetailsComponentProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockDetailsComponentProvider.class)
public abstract class MixinBlockDetailsComponentProvider {
    /** 低于 Jade 通用物品栏的 1000，让源质信息排在物品格之前。 */
    private static final int HACK_PRIORITY = 900;

    @Inject(method = "getDefaultPriority", at = @At("HEAD"), cancellable = true)
    private void thaumaturge_hacks$lowerPriority(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(HACK_PRIORITY);
    }
}
