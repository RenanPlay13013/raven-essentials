package net.loyalnetwork.ravenessentials.mixin.world;

import net.loyalnetwork.ravenessentials.world.WorldEvents;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(AbstractSkeleton.class)
public abstract class AbstractSkeletonSunFireMixin {
    @Redirect(method = "aiStep", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;igniteForSeconds(F)V"))
    private void ravenEssentials$preventSunIgnition(net.minecraft.world.entity.LivingEntity entity, float seconds) {
        if (!WorldEvents.blocksSunFire()) entity.igniteForSeconds(seconds);
    }
}
