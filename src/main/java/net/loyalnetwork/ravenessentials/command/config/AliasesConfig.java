package net.loyalnetwork.ravenessentials.command.config;

import net.loyalnetwork.coffeelib.api.config.ConfigFormat;
import net.loyalnetwork.coffeelib.api.config.annotation.Comment;
import net.loyalnetwork.coffeelib.api.config.annotation.ConfigFile;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@ConfigFile(value = "aliases", format = ConfigFormat.YAML)
public class AliasesConfig {
    @Comment("Cada comando usa sua lista de aliases. Os comandos principais são registrados em inglês.")
    public Map<String, List<String>> commands = new LinkedHashMap<>(defaults());

    private static Map<String, List<String>> defaults() {
        Map<String, List<String>> aliases = new LinkedHashMap<>();
        aliases.put("clearchat", new ArrayList<>());
        aliases.put("broadcast", new ArrayList<>());
        aliases.put("announcement", new ArrayList<>());
        aliases.put("colors", new ArrayList<>(List.of("cores")));
        aliases.put("title", new ArrayList<>());
        aliases.put("online", new ArrayList<>());
        aliases.put("ping", new ArrayList<>());
        aliases.put("seen", new ArrayList<>());
        aliases.put("statistics", new ArrayList<>(List.of("stats", "estatisticas")));
        aliases.put("anvil", new ArrayList<>(List.of("bigorna")));
        aliases.put("clear", new ArrayList<>());
        aliases.put("compact", new ArrayList<>(List.of("compactar")));
        aliases.put("craft", new ArrayList<>());
        aliases.put("enderchest", new ArrayList<>(List.of("ec", "echest")));
        aliases.put("smelt", new ArrayList<>(List.of("derreter")));
        aliases.put("trash", new ArrayList<>(List.of("disposal", "lixeira")));
        aliases.put("enchant", new ArrayList<>());
        aliases.put("hat", new ArrayList<>(List.of("chapeu")));
        aliases.put("potion", new ArrayList<>());
        aliases.put("repair", new ArrayList<>(List.of("fix", "reparar")));
        aliases.put("skull", new ArrayList<>());
        aliases.put("feed", new ArrayList<>());
        aliases.put("gamemode", new ArrayList<>(List.of("gm")));
        aliases.put("heal", new ArrayList<>());
        aliases.put("nightvision", new ArrayList<>(List.of("nv", "luz")));
        aliases.put("speed", new ArrayList<>());
        aliases.put("pvp", new ArrayList<>());
        aliases.put("back", new ArrayList<>());
        aliases.put("slime", new ArrayList<>());
        aliases.put("spawn", new ArrayList<>());
        aliases.put("teleport", new ArrayList<>(List.of("tp")));
        aliases.put("setspawn", new ArrayList<>());
        aliases.put("sudo", new ArrayList<>());
        aliases.put("edititem", new ArrayList<>(List.of("editaritem")));
        aliases.put("playsound", new ArrayList<>(List.of("executarsom")));
        aliases.put("invsee", new ArrayList<>());
        aliases.put("money", new ArrayList<>());
        aliases.put("fly", new ArrayList<>());
        aliases.put("god", new ArrayList<>());
        aliases.put("kit", new ArrayList<>(List.of("kits")));
        aliases.put("home", new ArrayList<>());
        aliases.put("sethome", new ArrayList<>());
        aliases.put("delhome", new ArrayList<>());
        aliases.put("homes", new ArrayList<>());
        aliases.put("tphere", new ArrayList<>());
        aliases.put("tpall", new ArrayList<>());
        aliases.put("tpa", new ArrayList<>());
        aliases.put("tpaccept", new ArrayList<>());
        aliases.put("tpdeny", new ArrayList<>());
        aliases.put("tpcancel", new ArrayList<>());
        aliases.put("tptoggle", new ArrayList<>());
        aliases.put("vanish", new ArrayList<>(List.of("v")));
        aliases.put("list", new ArrayList<>());
        aliases.put("setwarp", new ArrayList<>());
        aliases.put("warp", new ArrayList<>());
        aliases.put("warps", new ArrayList<>());
        aliases.put("delwarp", new ArrayList<>());
        return aliases;
    }
}
