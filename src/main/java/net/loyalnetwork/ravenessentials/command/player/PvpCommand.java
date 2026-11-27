package net.loyalnetwork.ravenessentials.command.player;

import net.loyalnetwork.coffeelib.api.command.annotation.Command;
import net.loyalnetwork.coffeelib.api.permission.PermissionDefault;
import net.loyalnetwork.coffeelib.api.permission.annotation.Permission;
import net.loyalnetwork.ravenessentials.core.RavenPermissions;
import net.loyalnetwork.ravenessentials.pvp.Pvp;
import net.loyalnetwork.ravenessentials.util.Messages;
import net.minecraft.server.level.ServerPlayer;

public class PvpCommand {

    @Command(value = "pvp", permission = RavenPermissions.PVP)
    @Permission(def = PermissionDefault.EVERYONE, description = "Toggle personal PvP")
    void toggle(ServerPlayer player) {
        Messages.toggled(player.createCommandSourceStack(), player, "PvP", Pvp.toggle(player));
    }
}
