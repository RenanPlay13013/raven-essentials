package net.loyalnetwork.ravenessentials.command.admin;

import net.loyalnetwork.coffeelib.api.command.annotation.Command;
import net.loyalnetwork.ravenessentials.core.RavenPermissions;
import net.loyalnetwork.ravenessentials.util.Messages;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;

public class SetSpawn {
    @Command(value = "setspawn", permission = RavenPermissions.SETSPAWN)
    void setSpawn(ServerPlayer player) {
        var level = player.serverLevel();
        level.setDefaultSpawnPos(BlockPos.containing(player.position()), player.getYRot());
        Messages.send(player, "Spawn definido neste local.");
    }
}
