package net.loyalnetwork.ravenessentials.command.config;

import net.loyalnetwork.coffeelib.api.config.ConfigFormat;
import net.loyalnetwork.coffeelib.api.config.annotation.Comment;
import net.loyalnetwork.coffeelib.api.config.annotation.ConfigFile;

import java.util.LinkedHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Divulgações disponíveis por permissão individual. */
@ConfigFile(value = "divulgar", format = ConfigFormat.YAML)
public class DivulgarConfig {
    @Comment("Cada entrada exige ravenessentials.divulgar.<nome> ou ravenessentials.divulgar.*")
    public Map<String, Announcement> divulgar = new LinkedHashMap<>();

    public static class Announcement {
        @Comment("Escolhe uma mensagem aleatoriamente; aceita a sintaxe da CoffeeLib, incluindo cores, estilos e hyperlinks")
        public List<String> text = new ArrayList<>();
        @Comment("ID do som, por exemplo minecraft:entity_player_levelup")
        public String sound = "";
        public boolean soundEnabled = false;
    }
}
