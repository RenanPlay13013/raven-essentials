package net.loyalnetwork.ravenessentials.warp.application;

import net.loyalnetwork.coffeelib.api.scheduler.Scheduler;
import net.loyalnetwork.coffeelib.database.location.CoffeeLocation;
import net.loyalnetwork.coffeelib.neoforge.location.Locations;
import net.loyalnetwork.ravenessentials.database.PlayerTracker;
import net.loyalnetwork.ravenessentials.warp.infrastructure.WarpEntity;
import net.loyalnetwork.ravenessentials.warp.infrastructure.WarpRepository;
import net.loyalnetwork.ravenessentials.world.TeleportProtection;
import net.minecraft.server.level.ServerPlayer;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public final class WarpService {
    private final WarpRepository repository;
    private final Scheduler scheduler;

    public WarpService(WarpRepository repository, Scheduler scheduler) {
        this.repository = repository;
        this.scheduler = scheduler;
    }

    public CompletableFuture<Void> set(ServerPlayer player, String name) {
        return scheduler.onMain(repository.save(WarpRepository.key(name), Locations.of(player)));
    }

    public CompletableFuture<List<WarpEntity>> all() {
        return scheduler.onMain(repository.all());
    }

    public CompletableFuture<Boolean> delete(String name) {
        return scheduler.onMain(repository.delete(WarpRepository.key(name)));
    }

    public CompletableFuture<Optional<WarpEntity>> find(String name) {
        return scheduler.onMain(repository.find(WarpRepository.key(name)));
    }

    public boolean travel(ServerPlayer player, CoffeeLocation location) {
        if (Locations.world(player.getServer(), location).isEmpty()) return false;
        PlayerTracker.rememberLocation(player);
        boolean moved = Locations.teleport(player, location);
        if (moved) TeleportProtection.protect(player);
        return moved;
    }
}
