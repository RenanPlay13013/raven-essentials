package net.loyalnetwork.ravenessentials.command.chat;

import net.loyalnetwork.coffeelib.api.command.annotation.Arg;
import net.loyalnetwork.coffeelib.api.command.annotation.Command;
import net.loyalnetwork.coffeelib.api.command.annotation.Greedy;
import net.loyalnetwork.coffeelib.api.command.exception.CommandException;
import net.loyalnetwork.coffeelib.neoforge.CoffeeLib;
import net.loyalnetwork.ravenessentials.RavenEssentials;
import net.loyalnetwork.ravenessentials.core.RavenPermissions;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;

/** Envia uma mensagem global com cor padrão e suporte a uma mensagem neutra iniciada por !. */
public class BroadcastCommand {
    @Command(value = "broadcast", permission = RavenPermissions.BROADCAST)
    void broadcast(CommandSourceStack source, @Arg("message") @Greedy String message) {
        if (message == null || message.isBlank()) {
            throw new CommandException("A mensagem não pode estar vazia.");
        }

        boolean neutral = message.startsWith("!");
        String content = neutral ? message.substring(1).stripLeading() : message;
        if (content.isBlank()) {
            throw new CommandException("A mensagem não pode estar vazia.");
        }

        String formatted = neutral
                ? content
                : hasFormatting(content)
                ? "<green>Broadcast: </green>" + content
                : "<green>Broadcast: " + content + "</green>";
        Component parsed = CoffeeLib.text(RavenEssentials.MODID).parse(formatted);
        source.getServer().getPlayerList().broadcastSystemMessage(parsed, false);
    }

    private static boolean hasFormatting(String message) {
        return message.indexOf('<') >= 0
                || message.indexOf('§') >= 0
                || message.matches(".*&[0-9a-fk-orA-FK-OR].*");
    }
}
