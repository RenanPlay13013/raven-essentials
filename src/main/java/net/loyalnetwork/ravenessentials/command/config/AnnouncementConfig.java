package net.loyalnetwork.ravenessentials.command.config;

import net.loyalnetwork.coffeelib.api.config.ConfigFormat;
import net.loyalnetwork.coffeelib.api.config.annotation.Comment;
import net.loyalnetwork.coffeelib.api.config.annotation.ConfigFile;

import java.util.LinkedHashMap;
import java.util.Map;

/** Configuração dos anúncios nomeados enviados pelo comando /announcement. */
@ConfigFile(value = "announcement", format = ConfigFormat.YAML)
public class AnnouncementConfig {
    @Comment("Cada chave é escolhida pelo jogador ou console em /announcement <nome>")
    public Map<String, Message> announcement = new LinkedHashMap<>();

    public static class Message {
        @Comment("Aceita cores, estilos e hyperlinks da CoffeeLib")
        public String text = "";
        @Comment("ID do som, por exemplo minecraft:entity_player_levelup")
        public String sound = "";
        public boolean soundEnabled = false;
    }
}
