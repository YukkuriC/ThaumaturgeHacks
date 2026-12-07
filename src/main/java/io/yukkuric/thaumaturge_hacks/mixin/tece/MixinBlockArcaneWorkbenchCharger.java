package io.yukkuric.thaumaturge_hacks.mixin.tece;

import com.beiwu.thaumicenergistics_ce.block.BlockArcaneAssembler;
import com.leclowndu93150.thaumaturge.content.workbench.BlockArcaneWorkbenchCharger;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 让奥术工作台充能器也能放在奥术装配室上方。
 * 原版只认 {@code arcane_workbench_charger_hosts} 标签里的方块。
 */
@Mixin(BlockArcaneWorkbenchCharger.class)
public abstract class MixinBlockArcaneWorkbenchCharger {

    @Inject(method = "willSurvive", at = @At("HEAD"), cancellable = true)
    private void thaumaturge_hacks$allowAssemblerHost(
            LevelReader level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (level.getBlockState(pos.below()).getBlock() instanceof BlockArcaneAssembler) {
            cir.setReturnValue(true);
        }
    }
}
