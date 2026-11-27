package net.loyalnetwork.ravenessentials.economy.config;

import net.loyalnetwork.coffeelib.api.config.ConfigFormat;
import net.loyalnetwork.coffeelib.api.config.annotation.Comment;
import net.loyalnetwork.coffeelib.api.config.annotation.ConfigFile;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Moedas e recompensas econômicas do RavenEssentials. */
@ConfigFile(value = "economy", format = ConfigFormat.YAML)
public class EconomyConfig {

    @Comment("Moedas registradas na CoffeeLib")
    public List<CurrencyConfig> currencies = new ArrayList<>(List.of(
            new CurrencyConfig("coins", "Coins", 2, BigDecimal.ZERO)));

    @Comment("Valores por moeda aplicados ao jogador que morreu")
    public Map<String, BigDecimal> deathRewards = new LinkedHashMap<>();
    public Map<String, BigDecimal> deathPenalties = new LinkedHashMap<>();

    @Comment("Valores por moeda aplicados ao jogador que matou")
    public Map<String, BigDecimal> killRewards = new LinkedHashMap<>();
    public Map<String, BigDecimal> killPenalties = new LinkedHashMap<>();

    public static class CurrencyConfig {
        public String id;
        public String displayName;
        public int fractionalDigits;
        public BigDecimal initialBalance;

        public CurrencyConfig() {
            this("coins", "Coins", 2, BigDecimal.ZERO);
        }

        public CurrencyConfig(String id, String displayName, int fractionalDigits, BigDecimal initialBalance) {
            this.id = id;
            this.displayName = displayName;
            this.fractionalDigits = fractionalDigits;
            this.initialBalance = initialBalance;
        }
    }
}
