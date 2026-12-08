package io.yukkuric.thaumaturge_hacks.mixin;

import com.leclowndu93150.thaumaturge.content.warp.ItemSanitySoap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/**
 * 理智肥皂的搓洗时间缩短到原来的 1/10。
 * 1/10 之后如果只改时长，收尾判定永远等不到：原版在自然结束前手动触发
 * {@code releaseUsingItem()}，自然结束本身走 {@code finishUsingItem}，
 * 不会调用 {@code releaseUsing}。因此收尾阈值同步调整到还剩 1 tick 时触发。
 */
@Mixin(ItemSanitySoap.class)
public abstract class MixinItemSanitySoap {

    @ModifyConstant(method = "getUseDuration", constant = @Constant(intValue = 100))
    private int thaumaturge_hacks$shortenUseDuration(int original) {
        return original / 10;
    }

    @ModifyConstant(method = "onUseTick", constant = @Constant(intValue = 95))
    private int thaumaturge_hacks$shortenFinishCheck(int original) {
        return 8;
    }

    @ModifyConstant(method = "releaseUsing", constant = @Constant(intValue = 95))
    private int thaumaturge_hacks$shortenFinishRelease(int original) {
        return 8;
    }
}
