package net.loyalnetwork.ravenessentials.pvp;

import net.loyalnetwork.ravenessentials.core.RavenAttachments;
import net.minecraft.server.level.ServerPlayer;

/** Estado individual de PvP, salvo no jogador. */
public final class Pvp {

    private Pvp() {
    }

    public static boolean isEnabled(ServerPlayer player) {
        return player.getData(RavenAttachments.PVP_ENABLED);
    }

    public static boolean toggle(ServerPlayer player) {
        boolean enabled = !isEnabled(player);
        player.setData(RavenAttachments.PVP_ENABLED, enabled);
        return enabled;
    }
}
