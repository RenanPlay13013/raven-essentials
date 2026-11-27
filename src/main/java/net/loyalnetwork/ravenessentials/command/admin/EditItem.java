package net.loyalnetwork.ravenessentials.command.admin;

import net.loyalnetwork.coffeelib.api.command.annotation.Arg;
import net.loyalnetwork.coffeelib.api.command.annotation.Command;
import net.loyalnetwork.coffeelib.api.command.annotation.Greedy;
import net.loyalnetwork.coffeelib.api.text.TextFormatter;
import net.loyalnetwork.coffeelib.neoforge.CoffeeLib;
import net.loyalnetwork.ravenessentials.RavenEssentials;
import net.loyalnetwork.ravenessentials.core.RavenPermissions;
import net.loyalnetwork.ravenessentials.util.Messages;
import net.loyalnetwork.ravenessentials.util.Players;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;

public class EditItem {
    private static final TextFormatter<MutableComponent> TEXT = CoffeeLib.text(RavenEssentials.MODID);

    @Command(value = "edititem", permission = RavenPermissions.EDIT_ITEM)
    void edit(ServerPlayer player, @Arg("nome") @Greedy String name) {
        var item = Players.requireHeldItem(player);
        item.set(DataComponents.CUSTOM_NAME, TEXT.parse(name));
        Messages.send(player, "Nome do item alterado.");
    }
}
