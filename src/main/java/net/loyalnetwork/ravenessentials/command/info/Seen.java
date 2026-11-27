package net.loyalnetwork.ravenessentials.command.info;

import net.loyalnetwork.coffeelib.api.command.annotation.Arg;
import net.loyalnetwork.coffeelib.api.command.annotation.Command;
import net.loyalnetwork.coffeelib.api.command.annotation.Default;
import net.loyalnetwork.coffeelib.api.command.annotation.Suggest;
import net.loyalnetwork.coffeelib.api.di.annotation.Receive;
import net.loyalnetwork.coffeelib.api.scheduler.Scheduler;
import net.loyalnetwork.ravenessentials.core.RavenPermissions;
import net.loyalnetwork.ravenessentials.database.PlayerEntity;
import net.loyalnetwork.ravenessentials.database.PlayerRepository;
import net.loyalnetwork.ravenessentials.util.Messages;
import net.minecraft.commands.CommandSourceStack;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.CompletableFuture;

public class Seen {
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
            .withZone(ZoneId.systemDefault());
    private static final String NONE = "-";
    @Receive PlayerRepository players;
    @Receive Scheduler scheduler;

    @Command(value = "seen", permission = RavenPermissions.SEEN)
    CompletableFuture<Void> seen(CommandSourceStack source,
            @Arg("jogador") @Default(NONE) @Suggest(provider = "online") String name) {
        String target = name.equals(NONE) && source.getPlayer() != null
                ? source.getPlayer().getGameProfile().getName() : name;
        return scheduler.onMain(players.findByName(target)).thenAccept(found -> {
            PlayerEntity player = found.orElseThrow(() -> new net.loyalnetwork.coffeelib.api.command.exception.CommandException(
                    "Jogador nunca entrou no servidor: " + target));
            String last = player.getLastJoin() == null ? "nunca" : DATE.format(player.getLastJoin());
            String first = player.getFirstJoin() == null ? "nunca" : DATE.format(player.getFirstJoin());
            Messages.send(source, player.getName() + " — primeira entrada: " + first
                    + ", última entrada: " + last + ", sessões: " + player.getJoinCount());
        });
    }
}
