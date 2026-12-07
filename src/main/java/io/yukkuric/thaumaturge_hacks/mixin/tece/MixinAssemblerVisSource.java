package io.yukkuric.thaumaturge_hacks.mixin.tece;

import com.beiwu.thaumicenergistics_ce.blockentity.assembler.BlockEntityArcaneAssembler;
import com.leclowndu93150.thaumaturge.api.aura.AuraHelper;
import com.leclowndu93150.thaumaturge.content.aura.AuraVisDrain;
import com.leclowndu93150.thaumaturge.content.workbench.BlockArcaneWorkbenchCharger;
import com.leclowndu93150.thaumaturge.content.world.LoadedChunks;
import com.leclowndu93150.thaumaturge.content.world.space.LevelSpaces;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 改动奥术装配室的原始 vis 暂存：上方有充能器时按原版奥术工作台的口径，
 * 从所在区块与周围 8 个区块抽取，并把暂存上限提高到 9 倍。
 * <p>
 * 有属性六柱的容量保持原样，只有 {@code auraReserve} 这一份无属性储备放大。
 */
@Mixin(targets = "com.beiwu.thaumicenergistics_ce.blockentity.assembler.AssemblerVisSource")
public abstract class MixinAssemblerVisSource {

    /** 未经充能时的原始 vis 暂存上限，取自上游的 IDLE_TARGET。 */
    private static final int BASE_RESERVE_CAP = 300;
    private static final float BASE_RESERVE_CAP_F = 300.0F;
    private static final int CHARGED_MULTIPLIER = 9;

    @Shadow
    @Final
    private BlockEntityArcaneAssembler owner;

    /**
     * 替换 {@code AssemblerAura.drain}：未充能时保持原来的单区块抽取；
     * 充能时照抄原版奥术工作台 + 充能器的 3x3 区块均摊抽取。
     */
    @Redirect(
            method = "replenishVis",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/beiwu/thaumicenergistics_ce/blockentity/assembler/AssemblerAura;"
                            + "drain(Lcom/beiwu/thaumicenergistics_ce/blockentity/assembler/"
                            + "BlockEntityArcaneAssembler;F)F"))
    private static float thaumaturge_hacks$drainAura(BlockEntityArcaneAssembler owner, float amount) {
        Level level = owner.getLevel();
        if (level == null || amount <= 0) {
            return 0;
        }
        if (!thaumaturge_hacks$isCharged(owner)) {
            return AuraHelper.drainVis(level, owner.getBlockPos(), amount, false);
        }
        BlockPos home = LevelSpaces.worldBlock(level, owner.getBlockPos());
        ChunkPos center = new ChunkPos(home);
        List<BlockPos> anchors = new ArrayList<>(9);
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                BlockPos anchor = new ChunkPos(center.x + x, center.z + z)
                        .getMiddleBlockPosition(home.getY());
                if (LoadedChunks.contains(level, anchor)) {
                    anchors.add(anchor);
                }
            }
        }
        return (float) AuraVisDrain.acrossAnchors(amount, anchors,
                (anchor, request) -> AuraHelper.drainVis(level, anchor, request, false));
    }

    /** 合成中补 {@code auraReserve} 的目标量：充能时 300 -> 2700。 */
    @ModifyConstant(method = "replenishVis", constant = @Constant(intValue = BASE_RESERVE_CAP))
    private int thaumaturge_hacks$chargedReserveTarget(int original) {
        return thaumaturge_hacks$reserveCap(original);
    }

    /**
     * 读档时的暂存上限：充能时允许保留 9 倍的储备。
     * 这里的 300 被 javac 拓宽成 float（{@code Math.clamp(float, float, float)}），
     * 所以匹配的是 float 常量而不是 int 常量。
     */
    @ModifyConstant(method = "readNbt", constant = @Constant(floatValue = BASE_RESERVE_CAP_F))
    private float thaumaturge_hacks$chargedReserveCap(float original) {
        return thaumaturge_hacks$reserveCap(original);
    }

    private int thaumaturge_hacks$reserveCap(int original) {
        return thaumaturge_hacks$isCharged(owner) ? original * CHARGED_MULTIPLIER : original;
    }

    private float thaumaturge_hacks$reserveCap(float original) {
        return thaumaturge_hacks$isCharged(owner) ? original * CHARGED_MULTIPLIER : original;
    }

    /** 与原版奥术工作台同一套检测：看方块实体上方那一格是不是充能器。 */
    private static boolean thaumaturge_hacks$isCharged(BlockEntityArcaneAssembler owner) {
        Level level = owner.getLevel();
        if (level == null) {
            return false;
        }
        return level.getBlockState(owner.getBlockPos().above()).getBlock()
                instanceof BlockArcaneWorkbenchCharger;
    }
}
