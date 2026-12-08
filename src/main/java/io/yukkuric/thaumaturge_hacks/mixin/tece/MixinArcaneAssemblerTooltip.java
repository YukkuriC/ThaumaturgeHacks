package io.yukkuric.thaumaturge_hacks.mixin.tece;

import com.beiwu.thaumicenergistics_ce.blockentity.assembler.BlockEntityArcaneAssembler;
import com.beiwu.thaumicenergistics_ce.integration.jade.ArcaneAssemblerProvider;
import com.leclowndu93150.thaumaturge.content.workbench.BlockArcaneWorkbenchCharger;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

/**
 * 上方有充能器时，Jade 显示的缓存 vis 与上限同步按充能倍率放大，
 * 与 {@link MixinAssemblerVisSource} 抬高后的暂存目标一致。
 */
@Mixin(targets = "com.beiwu.thaumicenergistics_ce.client.jade.ArcaneAssemblerTooltip")
public abstract class MixinArcaneAssemblerTooltip {

    private static final int CHARGED_MULTIPLIER = 9;

    /** 缓存值取自 {@code BufferedVis} 标签。 */
    @Redirect(
            method = "appendTooltip(Lsnownee/jade/api/ITooltip;"
                    + "Lsnownee/jade/api/BlockAccessor;"
                    + "Lsnownee/jade/api/config/IPluginConfig;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/nbt/CompoundTag;getInt(Ljava/lang/String;)I"))
    private static int thaumaturge_hacks$scaleChargedVis(
            CompoundTag tag, String key, ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        int value = tag.getInt(key);
        if (key.equals(ArcaneAssemblerProvider.TAG_VIS) && thaumaturge_hacks$isCharged(accessor)) {
            return value * CHARGED_MULTIPLIER;
        }
        return value;
    }

    /** 上限是写死的静态值，同样按充能状态放大。 */
    @Redirect(
            method = "appendTooltip(Lsnownee/jade/api/ITooltip;"
                    + "Lsnownee/jade/api/BlockAccessor;"
                    + "Lsnownee/jade/api/config/IPluginConfig;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/beiwu/thaumicenergistics_ce/blockentity/assembler/"
                            + "BlockEntityArcaneAssembler;visBufferTarget()I"))
    private static int thaumaturge_hacks$scaleChargedVisCap(
            ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        int cap = BlockEntityArcaneAssembler.visBufferTarget();
        return thaumaturge_hacks$isCharged(accessor) ? cap * CHARGED_MULTIPLIER : cap;
    }

    /** 与 {@link MixinAssemblerVisSource} 同一套检测：看方块实体上方那一格是不是充能器。 */
    private static boolean thaumaturge_hacks$isCharged(BlockAccessor accessor) {
        Level level = accessor.getLevel();
        if (level == null) {
            return false;
        }
        return level.getBlockState(accessor.getPosition().above()).getBlock()
                instanceof BlockArcaneWorkbenchCharger;
    }
}
