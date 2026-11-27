package net.loyalnetwork.ravenessentials.mixin.world;

import net.loyalnetwork.ravenessentials.world.WorldEvents;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AnvilBlock.class)
public abstract class AnvilBlockMixin {
    @Inject(method = "damage", at = @At("HEAD"), cancellable = true)
    private static void ravenEssentials$preventDamage(BlockState state, CallbackInfoReturnable<BlockState> callback) {
        if (WorldEvents.hasInfiniteAnvils()) callback.setReturnValue(state);
    }
}
