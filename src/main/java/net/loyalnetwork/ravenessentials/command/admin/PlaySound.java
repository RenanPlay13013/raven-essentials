package net.loyalnetwork.ravenessentials.command.admin;

import net.loyalnetwork.coffeelib.api.command.annotation.Arg;
import net.loyalnetwork.coffeelib.api.command.annotation.Command;
import net.loyalnetwork.coffeelib.api.command.annotation.Registry;
import net.loyalnetwork.coffeelib.api.command.exception.CommandException;
import net.loyalnetwork.ravenessentials.core.RavenPermissions;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;

public class PlaySound {
    @Command(value = "playsound", permission = RavenPermissions.PLAY_SOUND)
    void play(@Arg("som") @Registry("sound_event") Holder<SoundEvent> sound,
              @Arg("jogador") String player) {
        var server = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
        if (server == null) throw new CommandException("O servidor ainda não está disponível.");
        if (player.equalsIgnoreCase("all") || player.equalsIgnoreCase("todos")) {
            for (ServerPlayer target : server.getPlayerList().getPlayers()) {
                target.playNotifySound(sound.value(), SoundSource.MASTER, 1.0F, 1.0F);
            }
            return;
        }
        ServerPlayer target = server.getPlayerList().getPlayerByName(player);
        if (target == null) throw new CommandException("Jogador não encontrado: " + player);
        target.playNotifySound(sound.value(), SoundSource.MASTER, 1.0F, 1.0F);
    }
}
