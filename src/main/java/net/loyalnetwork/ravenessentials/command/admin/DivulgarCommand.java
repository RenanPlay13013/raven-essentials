package net.loyalnetwork.ravenessentials.command.admin;

import net.loyalnetwork.coffeelib.api.command.SuggestContext;
import net.loyalnetwork.coffeelib.api.command.annotation.Arg;
import net.loyalnetwork.coffeelib.api.command.annotation.Command;
import net.loyalnetwork.coffeelib.api.command.annotation.Default;
import net.loyalnetwork.coffeelib.api.command.annotation.Suggest;
import net.loyalnetwork.coffeelib.neoforge.CoffeeLib;
import net.loyalnetwork.ravenessentials.RavenEssentials;
import net.loyalnetwork.ravenessentials.command.config.DivulgarConfig;
import net.loyalnetwork.ravenessentials.util.Permissions;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

/** Publica uma divulgação configurada para todos os jogadores online. */
public class DivulgarCommand {
    private static final String NONE = "__none__";
    private static final String WILDCARD_PERMISSION = "ravenessentials.divulgar.*";
    private static volatile DivulgarConfig config = new DivulgarConfig();

    public static void install(DivulgarConfig loaded) {
        config = loaded == null ? new DivulgarConfig() : loaded;
    }

    @Command("divulgar")
    void divulgar(ServerPlayer player,
                  @Arg("streamerName") @Default(NONE) @Suggest(provider = "divulgacoes") String streamerName) {
        List<String> available = availableFor(player);
        String selected = select(streamerName, available);
        DivulgarConfig.Announcement announcement = find(selected);
        if (announcement == null) {
            player.sendSystemMessage(Component.literal("Divulgação não encontrada: " + selected));
            return;
        }

        var server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            player.sendSystemMessage(Component.literal("O servidor ainda não está disponível."));
            return;
        }
        String text = randomText(announcement);
        if (text == null) {
            player.sendSystemMessage(Component.literal("A divulgação '" + selected + "' não possui texto configurado."));
            return;
        }

        var message = CoffeeLib.text(RavenEssentials.MODID).parse(text);
        server.getPlayerList().broadcastSystemMessage(message, false);
        playSound(server, announcement);
    }

    Collection<String> divulgacoes(SuggestContext context) {
        if (!(context.source().player() instanceof ServerPlayer player)) return List.of();
        return availableFor(player);
    }

    private static String select(String requested, List<String> available) {
        if (requested != null && !NONE.equals(requested)) {
            String selected = available.stream().filter(value -> value.equals(requested)).findFirst().orElse(null);
            if (selected == null) {
                throw new net.loyalnetwork.coffeelib.api.command.exception.CommandException(
                        "Você não possui permissão para essa divulgação.");
            }
            return selected;
        }
        if (available.size() == 1) return available.get(0);
        if (available.isEmpty()) {
            throw new net.loyalnetwork.coffeelib.api.command.exception.CommandException(
                    "Você não possui nenhuma permissão de divulgação.");
        }
        throw new net.loyalnetwork.coffeelib.api.command.exception.CommandException(
                "Escolha uma divulgação: " + String.join(", ", available));
    }

    private static List<String> availableFor(ServerPlayer player) {
        if (config.divulgar == null || config.divulgar.isEmpty()) return List.of();
        List<String> available = new ArrayList<>();
        boolean wildcard = Permissions.has(player, WILDCARD_PERMISSION);
        for (String name : config.divulgar.keySet()) {
            if (name == null || name.isBlank()) continue;
            if (wildcard || Permissions.has(player, "ravenessentials.divulgar." + name)) {
                available.add(name);
            }
        }
        return available;
    }

    private static DivulgarConfig.Announcement find(String name) {
        if (config.divulgar == null) return null;
        DivulgarConfig.Announcement direct = config.divulgar.get(name);
        if (direct != null) return direct;
        for (Map.Entry<String, DivulgarConfig.Announcement> entry : config.divulgar.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(name)) return entry.getValue();
        }
        return null;
    }

    private static String randomText(DivulgarConfig.Announcement announcement) {
        if (announcement.text == null) return null;
        List<String> validTexts = announcement.text.stream()
                .filter(text -> text != null && !text.isBlank())
                .toList();
        if (validTexts.isEmpty()) return null;
        return validTexts.get(ThreadLocalRandom.current().nextInt(validTexts.size()));
    }

    private static void playSound(net.minecraft.server.MinecraftServer server,
                                  DivulgarConfig.Announcement announcement) {
        if (!announcement.soundEnabled || announcement.sound == null || announcement.sound.isBlank()) return;
        ResourceLocation id = ResourceLocation.tryParse(announcement.sound.trim());
        if (id == null) return;
        BuiltInRegistries.SOUND_EVENT.getOptional(id).ifPresent(sound ->
                server.getPlayerList().getPlayers().forEach(player ->
                        player.playNotifySound(sound, SoundSource.MASTER, 1.0F, 1.0F)));
    }
}
