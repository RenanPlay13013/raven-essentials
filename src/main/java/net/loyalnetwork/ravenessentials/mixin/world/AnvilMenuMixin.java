package net.loyalnetwork.ravenessentials.mixin.world;

import net.loyalnetwork.ravenessentials.world.WorldEvents;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.inventory.AnvilMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin {
    @Redirect(method = {"createResult", "setItemName"}, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/network/chat/Component;literal(Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent"))
    private static MutableComponent ravenEssentials$formatWithCoffeeLib(String text) {
        return WorldEvents.formatAnvilText(text);
    }
}
