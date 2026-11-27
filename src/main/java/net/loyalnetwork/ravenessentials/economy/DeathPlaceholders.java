package net.loyalnetwork.ravenessentials.economy;

import net.loyalnetwork.coffeelib.api.placeholder.PlaceholderManager;
import net.loyalnetwork.coffeelib.api.placeholder.annotation.Context;
import net.loyalnetwork.coffeelib.api.placeholder.annotation.Placeholder;

/** Placeholders de morte registrados no namespace ravenessentials da CoffeeLib. */
public final class DeathPlaceholders {
    private static volatile PlaceholderManager manager;

    private DeathPlaceholders() {
    }

    public static void install(PlaceholderManager placeholders) {
        manager = placeholders;
        placeholders.register(new Resolvers());
    }

    public static String apply(DeathContext context, String text) {
        PlaceholderManager placeholders = manager;
        return placeholders == null ? text : placeholders.apply(context, text);
    }

    public record DeathContext(String player, String killer, String weapon, String weaponName,
                               String cause, String world) {
    }

    private static final class Resolvers {
        @Placeholder("death_player")
        String player(@Context DeathContext context) {
            return context.player();
        }

        @Placeholder("death_killer")
        String killer(@Context DeathContext context) {
            return context.killer();
        }

        @Placeholder("death_weapon")
        String weapon(@Context DeathContext context) {
            return context.weapon();
        }

        @Placeholder("death_weapon_name")
        String weaponName(@Context DeathContext context) {
            return context.weaponName();
        }

        @Placeholder("death_cause")
        String cause(@Context DeathContext context) {
            return context.cause();
        }

        @Placeholder("death_world")
        String world(@Context DeathContext context) {
            return context.world();
        }

        @Placeholder("player")
        String playerAlias(@Context DeathContext context) {
            return context.player();
        }

        @Placeholder("killer")
        String killerAlias(@Context DeathContext context) {
            return context.killer();
        }

        @Placeholder("weapon")
        String weaponAlias(@Context DeathContext context) {
            return context.weapon();
        }

        @Placeholder("weapon_name")
        String weaponNameAlias(@Context DeathContext context) {
            return context.weaponName();
        }

        @Placeholder("cause")
        String causeAlias(@Context DeathContext context) {
            return context.cause();
        }

        @Placeholder("world")
        String worldAlias(@Context DeathContext context) {
            return context.world();
        }
    }
}
