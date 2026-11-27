package net.loyalnetwork.ravenessentials.mixin.world;

import net.loyalnetwork.ravenessentials.world.WorldEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.util.RandomSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LiquidBlock.class)
public abstract class LiquidBlockMixin {
    @Inject(method = "randomTick", at = @At("HEAD"), cancellable = true)
    private void ravenEssentials$preventWaterFreeze(BlockState state, ServerLevel level, BlockPos pos,
                                                     RandomSource random, CallbackInfo callback) {
        if (WorldEvents.blocksWaterFreeze() && state.getFluidState().getType().isSame(Fluids.WATER)) {
            callback.cancel();
        }
    }
}
