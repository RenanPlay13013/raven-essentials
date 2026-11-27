package net.loyalnetwork.ravenessentials.command.chat;

import net.loyalnetwork.coffeelib.api.command.SuggestContext;
import net.loyalnetwork.coffeelib.api.command.annotation.Arg;
import net.loyalnetwork.coffeelib.api.command.annotation.Command;
import net.loyalnetwork.coffeelib.api.command.annotation.Suggest;
import net.loyalnetwork.coffeelib.api.command.exception.CommandException;
import net.loyalnetwork.coffeelib.neoforge.CoffeeLib;
import net.loyalnetwork.ravenessentials.RavenEssentials;
import net.loyalnetwork.ravenessentials.command.config.AnnouncementConfig;
import net.loyalnetwork.ravenessentials.core.RavenPermissions;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.sounds.SoundSource;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/** Envia uma mensagem nomeada configurada em announcement.yml para todos os jogadores. */
public class AnnouncementCommand {
    private static volatile AnnouncementConfig config = new AnnouncementConfig();

    public static void install(AnnouncementConfig loaded) {
        config = loaded == null ? new AnnouncementConfig() : loaded;
    }

    @Command(value = "announcement", permission = RavenPermissions.ANNOUNCEMENT)
    void announcement(CommandSourceStack source,
                      @Arg("announcement") @Suggest(provider = "announcements") String name) {
        AnnouncementConfig.Message announcement = find(name);
        if (announcement == null) {
            throw new CommandException("Announcement não encontrada: " + name);
        }
        if (announcement.text == null || announcement.text.isBlank()) {
            throw new CommandException("A announcement '" + name + "' não possui texto configurado.");
        }
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) throw new CommandException("O servidor ainda não está disponível.");

        Component message = CoffeeLib.text(RavenEssentials.MODID).parse(announcement.text);
        server.getPlayerList().broadcastSystemMessage(message, false);
        playSound(server, announcement);
    }

    Collection<String> announcements(SuggestContext context) {
        if (config.announcement == null) return List.of();
        return config.announcement.keySet().stream().filter(name -> name != null && !name.isBlank()).toList();
    }

    private static AnnouncementConfig.Message find(String name) {
        if (config.announcement == null || name == null) return null;
        AnnouncementConfig.Message direct = config.announcement.get(name);
        if (direct != null) return direct;
        for (Map.Entry<String, AnnouncementConfig.Message> entry : config.announcement.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(name)) return entry.getValue();
        }
        return null;
    }

    private static void playSound(MinecraftServer server, AnnouncementConfig.Message announcement) {
        if (!announcement.soundEnabled || announcement.sound == null || announcement.sound.isBlank()) return;
        ResourceLocation id = ResourceLocation.tryParse(announcement.sound.trim());
        if (id == null) return;
        BuiltInRegistries.SOUND_EVENT.getOptional(id).ifPresent(sound ->
                server.getPlayerList().getPlayers().forEach(player ->
                        player.playNotifySound(sound, SoundSource.MASTER, 1.0F, 1.0F)));
    }
}
