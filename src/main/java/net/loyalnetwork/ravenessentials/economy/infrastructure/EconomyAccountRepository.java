package net.loyalnetwork.ravenessentials.economy.infrastructure;

import net.loyalnetwork.coffeelib.api.database.Database;
import net.loyalnetwork.coffeelib.database.hibernate.HibernateRepository;
import net.loyalnetwork.coffeelib.api.economy.TransactionResult;
import org.hibernate.SessionFactory;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;

public class EconomyAccountRepository extends HibernateRepository<EconomyAccountEntity, String> {
    public EconomyAccountRepository(SessionFactory sessions, Database database) {
        super(sessions, database, EconomyAccountEntity.class);
    }

    public CompletableFuture<Boolean> hasAccount(String currency, String playerId) {
        return read(session -> session.find(EconomyAccountEntity.class, key(currency, playerId)) != null);
    }

    public CompletableFuture<BigDecimal> balance(String currency, String playerId, BigDecimal initial) {
        return read(session -> {
            EconomyAccountEntity row = session.find(EconomyAccountEntity.class, key(currency, playerId));
            return row == null ? initial : row.getBalance();
        });
    }

    public CompletableFuture<TransactionResult> deposit(String currency, String playerId, BigDecimal amount,
                                                         BigDecimal initial) {
        return write(session -> {
            EconomyAccountEntity row = account(session, currency, playerId, initial);
            BigDecimal balance = row.getBalance().add(amount);
            row.setBalance(balance);
            return TransactionResult.success(balance);
        });
    }

    public CompletableFuture<TransactionResult> withdraw(String currency, String playerId, BigDecimal amount,
                                                          BigDecimal initial) {
        return write(session -> {
            EconomyAccountEntity row = account(session, currency, playerId, initial);
            if (row.getBalance().compareTo(amount) < 0) {
                return TransactionResult.failure(TransactionResult.Status.INSUFFICIENT_FUNDS,
                        "Saldo insuficiente");
            }
            BigDecimal balance = row.getBalance().subtract(amount);
            row.setBalance(balance);
            return TransactionResult.success(balance);
        });
    }

    public CompletableFuture<TransactionResult> set(String currency, String playerId, BigDecimal amount,
                                                     BigDecimal initial) {
        return write(session -> {
            EconomyAccountEntity row = account(session, currency, playerId, initial);
            row.setBalance(amount);
            return TransactionResult.success(amount);
        });
    }

    private static EconomyAccountEntity account(org.hibernate.Session session, String currency, String playerId,
                                                BigDecimal initial) {
        String id = key(currency, playerId);
        EconomyAccountEntity row = session.find(EconomyAccountEntity.class, id);
        if (row == null) {
            row = new EconomyAccountEntity(id, currency, playerId, initial);
            session.persist(row);
        }
        return row;
    }

    private static String key(String currency, String playerId) {
        return currency + ":" + playerId;
    }
}
