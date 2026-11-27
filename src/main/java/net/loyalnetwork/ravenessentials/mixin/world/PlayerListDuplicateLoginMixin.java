package net.loyalnetwork.ravenessentials.mixin.world;

import net.minecraft.network.Connection;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.players.PlayerList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerList.class)
public abstract class PlayerListDuplicateLoginMixin {
    @Inject(method = "placeNewPlayer", at = @At("HEAD"))
    private void ravenEssentials$disconnectDuplicate(
            Connection connection, ServerPlayer player, CommonListenerCookie cookie, CallbackInfo callback) {
        ((PlayerList) (Object) this).disconnectAllPlayersWithProfile(player.getGameProfile());
    }
}
