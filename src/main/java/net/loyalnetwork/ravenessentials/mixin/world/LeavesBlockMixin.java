package net.loyalnetwork.ravenessentials.mixin.world;

import net.loyalnetwork.ravenessentials.world.WorldEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LeavesBlock.class)
public abstract class LeavesBlockMixin {
    @Inject(method = "randomTick", at = @At("HEAD"), cancellable = true)
    private void ravenEssentials$preventLeafDecay(BlockState state, ServerLevel level, BlockPos pos,
                                                   RandomSource random, CallbackInfo callback) {
        if (WorldEvents.blocksLeafDecay()) callback.cancel();
    }
}
