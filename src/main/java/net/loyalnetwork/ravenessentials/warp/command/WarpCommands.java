package net.loyalnetwork.ravenessentials.warp.command;

import net.loyalnetwork.coffeelib.api.command.annotation.Arg;
import net.loyalnetwork.coffeelib.api.command.annotation.Command;
import net.loyalnetwork.coffeelib.api.command.exception.CommandException;
import net.loyalnetwork.coffeelib.api.di.annotation.Receive;
import net.loyalnetwork.ravenessentials.core.RavenPermissions;
import net.loyalnetwork.ravenessentials.util.Messages;
import net.loyalnetwork.ravenessentials.warp.application.WarpService;
import net.loyalnetwork.ravenessentials.warp.infrastructure.WarpEntity;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import java.util.concurrent.CompletableFuture;

public class WarpCommands {
    @Receive WarpService warps;

    @Command(value = "setwarp", permission = RavenPermissions.SETWARP)
    CompletableFuture<Void> setWarp(ServerPlayer player, @Arg("warp") String name) {
        validate(name);
        return warps.set(player, name).thenRun(() -> Messages.send(player, "Warp " + name + " definida."));
    }

    @Command(value = "warp", permission = RavenPermissions.WARP)
    CompletableFuture<Void> warp(ServerPlayer player, @Arg("warp") String name) {
        return warps.find(name).thenAccept(found -> {
            WarpEntity warp = found.orElseThrow(() -> new CommandException("Warp não encontrada: " + name));
            if (!warps.travel(player, warp.location())) {
                throw new CommandException("O mundo da warp não existe mais.");
            }
            Messages.send(player, "Teleportado para a warp " + warp.name() + ".");
        });
    }

    @Command(value = "warps", permission = RavenPermissions.WARPS)
    CompletableFuture<Void> list(CommandSourceStack source) {
        return warps.all().thenAccept(rows -> {
            if (rows.isEmpty()) {
                Messages.send(source, "Não há warps cadastradas.");
                return;
            }
            Messages.send(source, "Warps: " + rows.stream().map(WarpEntity::name).sorted().toList());
        });
    }

    @Command(value = "delwarp", permission = RavenPermissions.DELWARP)
    CompletableFuture<Void> delete(CommandSourceStack source, @Arg("warp") String name) {
        return warps.delete(name).thenAccept(deleted -> {
            if (!deleted) throw new CommandException("Warp não encontrada: " + name);
            Messages.send(source, "Warp " + name + " apagada.");
        });
    }

    private static void validate(String name) {
        if (!name.matches("[A-Za-z0-9_-]{1,32}")) {
            throw new CommandException("O nome da warp deve ter 1 a 32 caracteres: letras, números, _ ou -.");
        }
    }
}
