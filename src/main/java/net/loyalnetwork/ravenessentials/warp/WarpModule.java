package net.loyalnetwork.ravenessentials.warp;

import net.loyalnetwork.coffeelib.api.di.annotation.Provide;
import net.loyalnetwork.coffeelib.api.scheduler.Scheduler;
import net.loyalnetwork.coffeelib.neoforge.CoffeeLib;
import net.loyalnetwork.ravenessentials.core.RavenPaths;
import net.loyalnetwork.ravenessentials.database.RavenDatabase;
import net.loyalnetwork.ravenessentials.warp.application.WarpService;
import net.loyalnetwork.ravenessentials.warp.infrastructure.WarpRepository;
import net.neoforged.fml.ModContainer;

public final class WarpModule {
    private final WarpService service;

    private WarpModule(WarpService service) {
        this.service = service;
    }

    public static WarpModule install(ModContainer container, Scheduler scheduler) {
        return new WarpModule(new WarpService(
                new WarpRepository(RavenDatabase.sessions(), RavenDatabase.database()), scheduler));
    }

    @Provide
    WarpService service() {
        return service;
    }
}
