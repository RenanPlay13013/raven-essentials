package net.loyalnetwork.ravenessentials.command.admin;

import net.loyalnetwork.coffeelib.api.command.annotation.Arg;
import net.loyalnetwork.coffeelib.api.command.annotation.Command;
import net.loyalnetwork.coffeelib.api.command.annotation.Suggest;
import net.loyalnetwork.coffeelib.api.command.exception.CommandException;
import net.loyalnetwork.coffeelib.api.scheduler.Scheduler;
import net.loyalnetwork.coffeelib.api.economy.Currency;
import net.loyalnetwork.coffeelib.api.economy.TransactionResult;
import net.loyalnetwork.coffeelib.api.di.annotation.Receive;
import net.loyalnetwork.ravenessentials.core.RavenPermissions;
import net.loyalnetwork.ravenessentials.database.PlayerEntity;
import net.loyalnetwork.ravenessentials.database.PlayerRepository;
import net.loyalnetwork.ravenessentials.economy.EconomyService;
import net.loyalnetwork.ravenessentials.util.Messages;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/** Administração das moedas: * = online e ** = todos os registros do banco. */
@Command("money")
public class MoneyCommand {
    private static final String ONLINE = "*";
    private static final String DATABASE = "**";

    @Receive PlayerRepository players;
    @Receive Scheduler scheduler;

    @Command(value = "give", permission = RavenPermissions.MONEY_GIVE)
    CompletableFuture<Void> give(CommandSourceStack source, @Arg("jogador") String target,
                                  @Arg("moeda") @Suggest(provider = "currencies") String currency,
                                  @Arg("quantia") String amount) {
        return execute(source, target, currency, amount, Operation.GIVE);
    }

    @Command(value = "take", permission = RavenPermissions.MONEY_TAKE)
    CompletableFuture<Void> take(CommandSourceStack source, @Arg("jogador") String target,
                                 @Arg("moeda") @Suggest(provider = "currencies") String currency,
                                 @Arg("quantia") String amount) {
        return execute(source, target, currency, amount, Operation.TAKE);
    }

    @Command(value = "set", permission = RavenPermissions.MONEY_SET)
    CompletableFuture<Void> set(CommandSourceStack source, @Arg("jogador") String target,
                                @Arg("moeda") @Suggest(provider = "currencies") String currency,
                                @Arg("quantia") String amount) {
        return execute(source, target, currency, amount, Operation.SET);
    }

    Collection<String> currencies() {
        return EconomyService.manager() == null ? List.of() : EconomyService.manager().currencies();
    }

    private CompletableFuture<Void> execute(CommandSourceStack source, String target, String currencyName,
                                            String rawAmount, Operation operation) {
        BigDecimal amount = parseAmount(rawAmount, operation);
        Currency currency = EconomyService.manager() == null ? null
                : EconomyService.manager().currency(currencyName);
        if (currency == null || !currency.isAvailable()) {
            throw new CommandException("Moeda não encontrada ou indisponível: " + currencyName);
        }

        return resolve(source, target).thenCompose(targets -> apply(currency, targets, amount, operation))
                .thenCompose(summary -> scheduler.onMain(CompletableFuture.completedFuture(summary)))
                .thenAccept(summary -> Messages.send(source, operation.label + " aplicado em " + summary.successes
                        + " jogador(es); falhas: " + summary.failures + "."));
    }

    private CompletableFuture<Summary> apply(Currency currency, List<MoneyTarget> targets, BigDecimal amount,
                                              Operation operation) {
        Summary summary = new Summary();
        CompletableFuture<Void> chain = CompletableFuture.completedFuture(null);
        for (MoneyTarget target : targets) {
            chain = chain.thenCompose(ignored -> transact(currency, target.uuid(), amount, operation)
                    .thenAccept(result -> {
                        if (result.succeeded()) summary.successes++;
                        else summary.failures++;
                    }));
        }
        return chain.thenApply(ignored -> summary);
    }

    private CompletableFuture<TransactionResult> transact(Currency currency, UUID player, BigDecimal amount,
                                                           Operation operation) {
        return switch (operation) {
            case GIVE -> currency.deposit(player, amount);
            case TAKE -> currency.withdraw(player, amount);
            case SET -> currency.set(player, amount);
        };
    }

    private CompletableFuture<List<MoneyTarget>> resolve(CommandSourceStack source, String target) {
        if (ONLINE.equals(target)) {
            return CompletableFuture.completedFuture(source.getServer().getPlayerList().getPlayers().stream()
                    .map(player -> new MoneyTarget(player.getUUID(), player.getGameProfile().getName())).toList());
        }
        if (DATABASE.equals(target)) {
            return players.all().thenApply(rows -> rows.stream()
                    .map(row -> new MoneyTarget(UUID.fromString(row.getId()), row.getName()))
                    .toList());
        }

        ServerPlayer online = source.getServer().getPlayerList().getPlayerByName(target);
        if (online != null) {
            return CompletableFuture.completedFuture(List.of(
                    new MoneyTarget(online.getUUID(), online.getGameProfile().getName())));
        }
        return scheduler.onMain(players.findByName(target)).thenApply(found -> {
            PlayerEntity row = found.orElseThrow(() -> new CommandException("Jogador não encontrado: " + target));
            return List.of(new MoneyTarget(UUID.fromString(row.getId()), row.getName()));
        });
    }

    private static BigDecimal parseAmount(String raw, Operation operation) {
        try {
            BigDecimal amount = new BigDecimal(raw.replace(',', '.'));
            if (amount.signum() < 0 || (amount.signum() == 0 && operation != Operation.SET)) {
                throw new NumberFormatException();
            }
            return amount;
        } catch (NumberFormatException exception) {
            throw new CommandException("A quantia deve ser um número válido" +
                    (operation == Operation.SET ? " não negativo." : " maior que zero."));
        }
    }

    private enum Operation {
        GIVE("Saldo adicionado"), TAKE("Saldo retirado"), SET("Saldo definido");

        private final String label;

        Operation(String label) {
            this.label = label;
        }
    }

    private record MoneyTarget(UUID uuid, String name) {
    }

    private static final class Summary {
        private int successes;
        private int failures;
    }
}
