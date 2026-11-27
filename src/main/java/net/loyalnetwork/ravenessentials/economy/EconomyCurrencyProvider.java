package net.loyalnetwork.ravenessentials.economy;

import net.loyalnetwork.coffeelib.api.economy.CurrencyProvider;
import net.loyalnetwork.coffeelib.api.economy.TransactionResult;
import net.loyalnetwork.ravenessentials.economy.config.EconomyConfig;
import net.loyalnetwork.ravenessentials.economy.infrastructure.EconomyAccountRepository;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/** Provider persistente de uma moeda configurada no economy.yml. */
public final class EconomyCurrencyProvider implements CurrencyProvider {
    private final EconomyConfig.CurrencyConfig config;
    private final EconomyAccountRepository accounts;

    public EconomyCurrencyProvider(EconomyConfig.CurrencyConfig config, EconomyAccountRepository accounts) {
        this.config = config;
        this.accounts = accounts;
    }

    @Override
    public String id() {
        return config.id;
    }

    @Override
    public String displayName() {
        return config.displayName;
    }

    @Override
    public int fractionalDigits() {
        return Math.max(0, config.fractionalDigits);
    }

    @Override
    public CompletableFuture<Boolean> hasAccount(UUID player) {
        return accounts.hasAccount(id(), player.toString());
    }

    @Override
    public CompletableFuture<BigDecimal> balance(UUID player) {
        return accounts.balance(id(), player.toString(), initial());
    }

    @Override
    public CompletableFuture<TransactionResult> deposit(UUID player, BigDecimal amount) {
        if (!valid(amount)) return invalidAmount();
        return accounts.deposit(id(), player.toString(), amount, initial());
    }

    @Override
    public CompletableFuture<TransactionResult> withdraw(UUID player, BigDecimal amount) {
        if (!valid(amount)) return invalidAmount();
        return accounts.withdraw(id(), player.toString(), amount, initial());
    }

    @Override
    public CompletableFuture<TransactionResult> set(UUID player, BigDecimal amount) {
        if (amount == null || amount.signum() < 0) {
            return CompletableFuture.completedFuture(TransactionResult.failure(
                    TransactionResult.Status.INVALID_AMOUNT, "O valor não pode ser negativo"));
        }
        return accounts.set(id(), player.toString(), amount, initial());
    }

    private BigDecimal initial() {
        return config.initialBalance == null ? BigDecimal.ZERO : config.initialBalance;
    }

    private boolean valid(BigDecimal amount) {
        return amount != null && amount.signum() > 0;
    }

    private CompletableFuture<TransactionResult> invalidAmount() {
        return CompletableFuture.completedFuture(TransactionResult.failure(
                TransactionResult.Status.INVALID_AMOUNT, "O valor deve ser maior que zero"));
    }
}
