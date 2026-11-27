package net.loyalnetwork.ravenessentials.world;

import net.loyalnetwork.ravenessentials.world.config.WorldConfig;
import net.minecraft.server.level.ServerPlayer;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class TeleportProtection {
    private static final Map<UUID, Long> UNTIL = new ConcurrentHashMap<>();
    private static volatile int seconds;

    private TeleportProtection() {
    }

    public static void install(WorldConfig config) {
        seconds = Math.max(0, config.teleportProtectionSeconds);
    }

    public static void protect(ServerPlayer player) {
        if (seconds > 0) UNTIL.put(player.getUUID(), player.level().getGameTime() + seconds * 20L);
    }

    public static boolean blocksDamage(ServerPlayer player) {
        Long until = UNTIL.get(player.getUUID());
        if (until == null) return false;
        if (player.level().getGameTime() < until) return true;
        UNTIL.remove(player.getUUID(), until);
        return false;
    }
}
