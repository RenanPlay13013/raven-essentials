package net.loyalnetwork.ravenessentials.command.admin;

import net.loyalnetwork.coffeelib.api.command.annotation.Arg;
import net.loyalnetwork.coffeelib.api.command.annotation.Command;
import net.loyalnetwork.coffeelib.api.command.annotation.Greedy;
import net.loyalnetwork.ravenessentials.core.RavenPermissions;
import net.loyalnetwork.ravenessentials.util.Messages;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;

public class Sudo {
    @Command(value = "sudo", permission = RavenPermissions.SUDO)
    void sudo(CommandSourceStack source, @Arg("player") ServerPlayer target, @Arg("command") @Greedy String command) {
        String normalized = command.startsWith("/") ? command.substring(1) : command;
        source.getServer().getCommands().performPrefixedCommand(
                target.createCommandSourceStack(), normalized);
        Messages.send(source, "Comando executado para " + target.getGameProfile().getName() + ".");
    }
}
