package io.yukkuric.thaumaturge_hacks.mixin.tece;

import com.beiwu.thaumicenergistics_ce.blockentity.assembler.BlockEntityArcaneAssembler;
import com.beiwu.thaumicenergistics_ce.recipe.arcane.ThEArcanePattern;
import com.leclowndu93150.thaumaturge.content.workbench.BlockArcaneWorkbenchCharger;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 上方有充能器时跳过装配室“单次合成最多 300 vis”的拒收检查。
 * 实际付款仍由 {@code AssemblerVisSource} 的暂存池与六柱结算。
 */
@Mixin(targets = "com.beiwu.thaumicenergistics_ce.blockentity.assembler.AssemblerCraftJob")
public abstract class MixinAssemblerCraftJob {

    @Shadow
    @Final
    private BlockEntityArcaneAssembler owner;

    @Inject(method = "canEverPay", at = @At("HEAD"), cancellable = true)
    private void thaumaturge_hacks$skipVisLimit(ThEArcanePattern pattern, CallbackInfoReturnable<Boolean> cir) {
        Level level = owner.getLevel();
        if (level != null
                && level.getBlockState(owner.getBlockPos().above()).getBlock()
                instanceof BlockArcaneWorkbenchCharger) {
            cir.setReturnValue(true);
        }
    }
}
