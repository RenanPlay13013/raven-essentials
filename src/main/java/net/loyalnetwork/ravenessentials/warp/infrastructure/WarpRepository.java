package net.loyalnetwork.ravenessentials.warp.infrastructure;

import net.loyalnetwork.coffeelib.api.database.Database;
import net.loyalnetwork.coffeelib.database.hibernate.HibernateRepository;
import net.loyalnetwork.coffeelib.database.location.CoffeeLocation;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import org.hibernate.SessionFactory;

public class WarpRepository extends HibernateRepository<WarpEntity, String> {
    public WarpRepository(SessionFactory sessions, Database database) {
        super(sessions, database, WarpEntity.class);
    }

    public CompletableFuture<List<WarpEntity>> all() {
        return read(session -> session.createSelectionQuery("from WarpEntity order by name", WarpEntity.class).list());
    }

    public CompletableFuture<Optional<WarpEntity>> find(String name) {
        return read(session -> Optional.ofNullable(session.find(WarpEntity.class, key(name))));
    }

    public CompletableFuture<Void> save(String name, CoffeeLocation location) {
        return write(session -> {
            WarpEntity row = session.find(WarpEntity.class, key(name));
            if (row == null) session.persist(new WarpEntity(key(name), location));
            else row.update(location);
            return null;
        });
    }

    public CompletableFuture<Boolean> delete(String name) {
        return write(session -> {
            WarpEntity row = session.find(WarpEntity.class, key(name));
            if (row == null) return false;
            session.remove(row);
            return true;
        });
    }

    public static String key(String name) {
        return name.trim().toLowerCase(java.util.Locale.ROOT);
    }
}
