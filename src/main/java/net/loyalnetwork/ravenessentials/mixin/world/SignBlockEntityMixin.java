package net.loyalnetwork.ravenessentials.mixin.world;

import net.loyalnetwork.ravenessentials.world.WorldEvents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.network.FilteredText;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(SignBlockEntity.class)
public abstract class SignBlockEntityMixin {
    @Inject(method = "updateSignText", at = @At("HEAD"), cancellable = true)
    private void ravenEssentials$blockWords(Player player, boolean frontText, List<FilteredText> lines,
                                             CallbackInfo callback) {
        if (WorldEvents.blocksSignWords(lines.stream().map(FilteredText::raw).toList())) {
            callback.cancel();
        }
    }

    @Redirect(method = "setMessages", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/network/chat/Component;literal(Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent"))
    private static net.minecraft.network.chat.MutableComponent ravenEssentials$formatWithCoffeeLib(String text) {
        return WorldEvents.formatSignText(text);
    }
}
