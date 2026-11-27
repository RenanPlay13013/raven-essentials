package net.loyalnetwork.ravenessentials.command.info;

import net.loyalnetwork.coffeelib.api.command.annotation.Arg;
import net.loyalnetwork.coffeelib.api.command.annotation.Command;
import net.loyalnetwork.coffeelib.api.command.annotation.Default;
import net.loyalnetwork.coffeelib.api.di.annotation.Receive;
import net.loyalnetwork.coffeelib.api.scheduler.Scheduler;
import net.loyalnetwork.ravenessentials.core.RavenPermissions;
import net.loyalnetwork.ravenessentials.database.PlayerRepository;
import net.loyalnetwork.ravenessentials.util.Messages;
import net.minecraft.commands.CommandSourceStack;
import java.util.concurrent.CompletableFuture;

public class Statistics {
    private static final String NONE = "-";
    @Receive PlayerRepository players;
    @Receive Scheduler scheduler;

    @Command(value = "statistics", permission = RavenPermissions.STATS)
    CompletableFuture<Void> stats(CommandSourceStack source, @Arg("jogador") @Default(NONE) String name) {
        String target = name.equals(NONE) && source.getPlayer() != null
                ? source.getPlayer().getGameProfile().getName() : name;
        return scheduler.onMain(players.findByName(target)).thenAccept(found -> {
            var player = found.orElseThrow(() -> new net.loyalnetwork.coffeelib.api.command.exception.CommandException(
                    "Jogador nunca entrou no servidor: " + target));
            long seconds = player.getPlayTime();
            long days = seconds / 86400;
            long hours = (seconds % 86400) / 3600;
            long minutes = (seconds % 3600) / 60;
            Messages.send(source, "Estatísticas de " + player.getName() + ": sessões " + player.getJoinCount()
                    + ", tempo jogado " + days + "d " + hours + "h " + minutes + "min.");
        });
    }
}
