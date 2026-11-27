package net.loyalnetwork.ravenessentials.economy;

import net.loyalnetwork.coffeelib.api.economy.EconomyManager;
import net.loyalnetwork.coffeelib.neoforge.CoffeeLib;
import net.loyalnetwork.ravenessentials.database.RavenDatabase;
import net.loyalnetwork.ravenessentials.economy.config.EconomyConfig;
import net.loyalnetwork.ravenessentials.economy.infrastructure.EconomyAccountRepository;
import net.neoforged.fml.ModContainer;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

/** Registro multi-moeda e operações econômicas do Essentials. */
public final class EconomyService {
    private static volatile EconomyManager manager;

    private EconomyService() {
    }

    public static void install(ModContainer container, EconomyConfig config) {
        EconomyManager economy = CoffeeLib.economy(container);
        EconomyAccountRepository accounts = new EconomyAccountRepository(
                RavenDatabase.sessions(), RavenDatabase.database());
        for (EconomyConfig.CurrencyConfig currency : config.currencies) {
            if (currency == null || currency.id == null || currency.id.isBlank()) continue;
            economy.register(new EconomyCurrencyProvider(currency, accounts));
        }
        manager = economy;
    }

    public static EconomyManager manager() {
        return manager;
    }

    public static void apply(Map<String, BigDecimal> amounts, UUID player, boolean deposit) {
        if (manager == null || player == null || amounts == null) return;
        for (Map.Entry<String, BigDecimal> entry : amounts.entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null || entry.getValue().signum() <= 0) continue;
            var currency = manager.currency(entry.getKey());
            if (!currency.isAvailable()) continue;
            if (deposit) currency.deposit(player, entry.getValue());
            else currency.withdraw(player, entry.getValue());
        }
    }
}
