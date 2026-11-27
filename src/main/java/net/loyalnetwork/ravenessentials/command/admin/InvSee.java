package net.loyalnetwork.ravenessentials.command.admin;

import net.loyalnetwork.coffeelib.api.command.annotation.Arg;
import net.loyalnetwork.coffeelib.api.command.annotation.Command;
import net.loyalnetwork.ravenessentials.core.RavenPermissions;
import net.loyalnetwork.ravenessentials.util.Menus;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.ChestMenu;

public class InvSee {
    @Command(value = "invsee", permission = RavenPermissions.INVSEE)
    void invSee(ServerPlayer player, @Arg("jogador") ServerPlayer target) {
        Menus.open(player, Component.literal("Inventário de " + target.getGameProfile().getName()),
                (containerId, inventory, ignored) -> ChestMenu.sixRows(containerId, inventory, target.getInventory()));
    }
}
