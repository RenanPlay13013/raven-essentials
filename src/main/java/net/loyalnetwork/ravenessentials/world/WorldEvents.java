package net.loyalnetwork.ravenessentials.world;

import net.loyalnetwork.ravenessentials.RavenEssentials;
import net.loyalnetwork.ravenessentials.economy.DeathPlaceholders;
import net.loyalnetwork.ravenessentials.economy.EconomyService;
import net.loyalnetwork.ravenessentials.economy.config.EconomyConfig;
import net.loyalnetwork.ravenessentials.pvp.Pvp;
import net.loyalnetwork.ravenessentials.util.Messages;
import net.loyalnetwork.ravenessentials.util.Permissions;
import net.loyalnetwork.ravenessentials.util.Players;
import net.loyalnetwork.ravenessentials.world.config.WorldConfig;
import net.loyalnetwork.ravenessentials.command.config.AliasesConfig;
import net.loyalnetwork.coffeelib.neoforge.CoffeeLib;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.CommandNode;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Fireball;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.EntityMountEvent;
import net.neoforged.neoforge.event.entity.EntityTeleportEvent;
import net.neoforged.neoforge.event.entity.EntityTravelToDimensionEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingExperienceDropEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.MobSpawnEvent;
import net.neoforged.neoforge.event.entity.player.CanPlayerSleepEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.CommandEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.BlockEvent.FluidPlaceBlockEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.loyalnetwork.ravenessentials.mixin.world.CommandNodeAccess;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;

import java.util.List;

/** Implementa as regras opcionais de mundo sem mudar o comportamento padrão por configuração. */
@EventBusSubscriber(modid = RavenEssentials.MODID)
public final class WorldEvents {
    private static volatile WorldConfig config = new WorldConfig();
    private static volatile EconomyConfig economyConfig = new EconomyConfig();
    private static volatile AliasesConfig aliasesConfig = new AliasesConfig();

    private WorldEvents() {
    }

    public static void install(WorldConfig loaded, EconomyConfig loadedEconomy, AliasesConfig loadedAliases) {
        config = loaded;
        economyConfig = loadedEconomy;
        aliasesConfig = loadedAliases;
        TeleportProtection.install(loaded);
    }

    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
        var root = event.getServer().getCommands().getDispatcher().getRoot();
        if (root instanceof CommandNodeAccess<?> access) {
            for (String configured : config.deletedCommands) {
                if (configured == null || configured.isBlank()) continue;
                String command = configured.trim().toLowerCase(java.util.Locale.ROOT);
                if (command.startsWith("/")) command = command.substring(1);
                access.ravenEssentials$removeChild(command);
            }
        }
        registerAliases(root);
    }

    /** Literais redirecionados aparecem nas sugestões e usam a mesma execução/permissão do comando original. */
    private static void registerAliases(CommandNode<net.minecraft.commands.CommandSourceStack> root) {
        if (aliasesConfig.commands == null) return;
        aliasesConfig.commands.forEach((canonical, aliases) -> {
            if (canonical == null || canonical.isBlank() || aliases == null) return;
            CommandNode<net.minecraft.commands.CommandSourceStack> target =
                    root.getChild(canonical.toLowerCase(java.util.Locale.ROOT));
            if (target == null) return;
            for (String configuredAlias : aliases) {
                if (configuredAlias == null || configuredAlias.isBlank()) continue;
                String alias = configuredAlias.trim().toLowerCase(java.util.Locale.ROOT);
                if (alias.equals(target.getName()) || root.getChild(alias) != null) continue;
                root.addChild(LiteralArgumentBuilder.<net.minecraft.commands.CommandSourceStack>literal(alias)
                        .redirect(target).build());
            }
        });
    }

    public static boolean blocksWaterFreeze() {
        return config.disableWaterFreeze;
    }

    public static boolean blocksIceSnowMelt() {
        return config.disableIceSnowMelt;
    }

    public static boolean blocksLeafDecay() {
        return config.disableLeafDecay;
    }

    public static boolean hasInfiniteAnvils() {
        return config.infiniteAnvils;
    }

    public static boolean blocksSunFire() {
        return config.disableSunFire;
    }

    public static boolean blocksSignWords(List<String> lines) {
        if (config.blockedSignWords.isEmpty()) return false;
        String text = String.join(" ", lines).toLowerCase(java.util.Locale.ROOT);
        return config.blockedSignWords.stream().filter(word -> word != null && !word.isBlank())
                .map(word -> word.toLowerCase(java.util.Locale.ROOT)).anyMatch(text::contains);
    }

    public static boolean hasColoredSigns() {
        return config.coloredSigns;
    }

    public static MutableComponent formatSignText(String text) {
        return config.coloredSigns ? CoffeeLib.text(RavenEssentials.MODID).parse(text) : Component.literal(text);
    }

    public static MutableComponent formatAnvilText(String text) {
        return config.coloredAnvils ? CoffeeLib.text(RavenEssentials.MODID).parse(text) : Component.literal(text);
    }

    @SubscribeEvent
    public static void onCommand(CommandEvent event) {
        if (config.blockedCommands.isEmpty()) return;
        var source = event.getParseResults().getContext().getSource();
        if (!(source.getEntity() instanceof net.minecraft.server.level.ServerPlayer player)) return;
        String command = event.getParseResults().getReader().getString().trim();
        if (command.startsWith("/")) command = command.substring(1);
        int separator = command.indexOf(' ');
        if (separator >= 0) command = command.substring(0, separator);
        String commandName = command.toLowerCase(java.util.Locale.ROOT);
        if (config.blockedCommands.stream().map(value -> value.toLowerCase(java.util.Locale.ROOT))
                .anyMatch(commandName::equals)) {
            event.setCanceled(true);
            player.sendSystemMessage(Messages.info("Esse comando está bloqueado."));
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof Player player) || player.level().isClientSide()) return;
        if (config.disableHunger) {
            player.getFoodData().setFoodLevel(20);
            player.getFoodData().setSaturation(20.0F);
        }
        if (!(player instanceof net.minecraft.server.level.ServerPlayer serverPlayer)) return;
        if (config.blockVoid && player.getY() < player.level().getMinBuildHeight() - 16) {
            Players.teleportToSpawn(serverPlayer);
            serverPlayer.sendSystemMessage(Messages.info("Você caiu no void e voltou ao spawn."));
        }
        if (config.blockNetherRoof && player.level().dimension() == Level.NETHER
                && player.getY() >= player.level().getMaxBuildHeight()) {
            ServerLevel level = (ServerLevel) player.level();
            serverPlayer.teleportTo(level, player.getX(), level.getMaxBuildHeight() - 2,
                    player.getZ(), player.getYRot(), player.getXRot());
            serverPlayer.sendSystemMessage(Messages.info("O teto do Nether está bloqueado."));
        }
    }

    @SubscribeEvent
    public static void onLevelTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        if (config.disableRain) level.setWeatherParameters(0, 0, false, false);
        level.getGameRules().getRule(GameRules.RULE_WEATHER_CYCLE).set(!config.disableRain, level.getServer());
        level.getGameRules().getRule(GameRules.RULE_DAYLIGHT).set(!config.disableDayCycle, level.getServer());
        level.getGameRules().getRule(GameRules.RULE_DOFIRETICK).set(!config.disableFireSpread, level.getServer());
        level.getGameRules().getRule(GameRules.RULE_DOMOBSPAWNING).set(!config.disableNaturalMobSpawn, level.getServer());
        level.getGameRules().getRule(GameRules.RULE_SHOWDEATHMESSAGES)
                .set(!config.disableDeathMessages && !config.customDeathMessages, level.getServer());
        if (!config.announcements.isEmpty() && config.announcementSeconds > 0
                && level.dimension() == Level.OVERWORLD) {
            long period = Math.max(20L, config.announcementSeconds * 20L);
            if (level.getGameTime() % period == 0) {
                int index = (int) ((level.getGameTime() / period) % config.announcements.size());
                String text = config.announcements.get(index)
                        .replace("{online}", Integer.toString(level.getServer().getPlayerCount()));
                level.getServer().getPlayerList().broadcastSystemMessage(Component.literal(text), false);
            }
        }
        level.getGameRules().getRule(GameRules.RULE_SHOWDEATHMESSAGES)
                .set(!config.disableDeathMessages && !config.customDeathMessages, level.getServer());
    }

    @SubscribeEvent
    public static void onDamage(LivingIncomingDamageEvent event) {
        Entity source = event.getSource().getEntity();
        net.minecraft.server.level.ServerPlayer attacker = attackingPlayer(source);
        if (attacker != null && event.getEntity() instanceof net.minecraft.server.level.ServerPlayer victim
                && attacker != victim && (!Pvp.isEnabled(attacker) || !Pvp.isEnabled(victim))) {
            event.setCanceled(true);
            return;
        }
        if (event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player
                && TeleportProtection.blocksDamage(player)) event.setCanceled(true);
        if (config.disableDragonDamage && source instanceof EnderDragon) event.setCanceled(true);
        if (config.disableWitherDamage && source instanceof WitherBoss) event.setCanceled(true);
        if (config.disableCactusDamage && "cactus".equals(event.getSource().getMsgId())) event.setCanceled(true);
        if (config.disableBlazeGhastFireballs && source instanceof Fireball) event.setCanceled(true);
        if (config.disableSunFire && isSunFireTarget(event.getEntity())
                && "onFire".equals(event.getSource().getMsgId())) event.setCanceled(true);
    }

    private static boolean isSunFireTarget(Entity entity) {
        return entity.getType() == EntityType.ZOMBIE || entity.getType() == EntityType.SKELETON;
    }

    @SubscribeEvent
    public static void onExperienceDrop(LivingExperienceDropEvent event) {
        if (config.keepXpOnDeath && event.getEntity() instanceof net.minecraft.server.level.ServerPlayer) {
            event.setDroppedExperience(0);
        }
    }

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player)) return;
        String name = player.getGameProfile().getName();
        boolean vip = config.vipSlotPermission != null && !config.vipSlotPermission.isBlank()
                && Permissions.has(player, config.vipSlotPermission);
        int allowedPlayers = player.getServer().getMaxPlayers();
        if (vip && config.vipSlots > 0) allowedPlayers += config.vipSlots;
        if (config.enforceMaxPlayers && player.getServer().getPlayerCount() > allowedPlayers) {
            player.connection.disconnect(Component.literal("O servidor está cheio."));
            return;
        }
        String lowerName = name.toLowerCase(java.util.Locale.ROOT);
        if (config.bannedNameWords.stream().map(word -> word.toLowerCase(java.util.Locale.ROOT))
                .anyMatch(lowerName::contains)) {
            player.connection.disconnect(Component.literal("Este nick não é permitido neste servidor."));
            return;
        }
        if (config.welcomeMessage) {
            player.sendSystemMessage(Component.literal(config.welcomeText.replace("{player}", name)));
        }
        if (config.welcomeTitle) {
            player.connection.send(new ClientboundSetTitleTextPacket(Component.literal(config.welcomeTitleText)));
            player.connection.send(new ClientboundSetSubtitleTextPacket(Component.literal(config.welcomeSubtitleText)));
        }
    }

    @SubscribeEvent
    public static void onNameTag(PlayerInteractEvent.EntityInteract event) {
        if (config.blockNameTags && event.getItemStack().is(Items.NAME_TAG)) event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onEnderPearl(PlayerInteractEvent.RightClickItem event) {
        if (config.enderPearlCooldownSeconds <= 0 || !(event.getEntity() instanceof Player player)
                || !event.getItemStack().is(Items.ENDER_PEARL)) return;
        if (player.getCooldowns().isOnCooldown(Items.ENDER_PEARL)) {
            event.setCanceled(true);
            return;
        }
        player.getCooldowns().addCooldown(Items.ENDER_PEARL, config.enderPearlCooldownSeconds * 20);
    }

    @SubscribeEvent
    public static void onEnderPearlTeleport(EntityTeleportEvent.EnderPearl event) {
        if (!config.blockPearlOutsideBorder) return;
        ServerLevel level = event.getPlayer().serverLevel();
        if (!level.getWorldBorder().isWithinBounds(event.getTargetX(), event.getTargetZ())) {
            event.setCanceled(true);
            event.getPlayer().sendSystemMessage(Messages.info("A Ender Pearl não pode atravessar a borda do mundo."));
        }
    }

    @SubscribeEvent
    public static void onPortalTeleport(EntityTravelToDimensionEvent event) {
        if (config.blockPortalTeleports && event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player) {
            event.setCanceled(true);
            player.sendSystemMessage(Messages.info("O teleporte por portais está bloqueado."));
        }
    }

    @SubscribeEvent
    public static void onFluidPlace(FluidPlaceBlockEvent event) {
        if (!config.disableWaterVerticalFlow || !event.getNewState().is(Blocks.WATER)) return;
        if (event.getPos().getY() < event.getLiquidPos().getY()) event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onContainer(PlayerInteractEvent.RightClickBlock event) {
        String id = BuiltInRegistries.BLOCK.getKey(event.getLevel().getBlockState(event.getPos()).getBlock()).toString();
        if (config.blockedContainers.contains(id)
                || (event.getEntity().isShiftKeyDown() && config.blockedShiftContainers.contains(id))) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player)) return;

        if (config.dropPlayerHead) {
            ItemStack head = new ItemStack(Items.PLAYER_HEAD);
            head.set(DataComponents.PROFILE, new ResolvableProfile(player.getGameProfile()));
            player.level().addFreshEntity(new net.minecraft.world.entity.item.ItemEntity(
                    player.level(), player.getX(), player.getY(), player.getZ(), head));
        }

        if (player.getServer() == null) return;
        String playerName = player.getGameProfile().getName();
        Entity source = event.getSource().getEntity();
        net.minecraft.server.level.ServerPlayer killer = attackingPlayer(source);
        String killerName = killer == null ? "" : killer.getGameProfile().getName();
        ItemStack weapon = killer == null ? ItemStack.EMPTY : killer.getMainHandItem();
        String weaponId = weapon.isEmpty() ? "minecraft:air"
                : BuiltInRegistries.ITEM.getKey(weapon.getItem()).toString();
        String weaponName = weapon.isEmpty() ? "Mãos" : weapon.getHoverName().getString();
        String cause = event.getSource().getMsgId();
        String world = player.level().dimension().location().toString();

        if (config.customDeathMessages) {
            String broadcast = killer == null ? config.deathEnvironmentText : config.deathBroadcastText;
            player.getServer().getPlayerList().broadcastSystemMessage(Component.literal(
                    formatDeathMessage(broadcast, playerName, killerName, weaponId, weaponName, cause, world)), false);
            player.sendSystemMessage(Component.literal(formatDeathMessage(config.deathVictimText, playerName,
                    killerName, weaponId, weaponName, cause, world)));
            if (killer != null && killer != player) {
                killer.sendSystemMessage(Component.literal(formatDeathMessage(config.deathKillerText, playerName,
                        killerName, weaponId, weaponName, cause, world)));
            }
        }

        executeDeathCommands(player.getServer(), config.deathRewardCommands, playerName, killerName,
                weaponId, weaponName, cause, world);
        executeDeathCommands(player.getServer(), config.deathPenaltyCommands, playerName, killerName,
                weaponId, weaponName, cause, world);
        if (killer != null) {
            executeDeathCommands(player.getServer(), config.killRewardCommands, playerName, killerName,
                    weaponId, weaponName, cause, world);
            executeDeathCommands(player.getServer(), config.killPenaltyCommands, playerName, killerName,
                    weaponId, weaponName, cause, world);
        }
        EconomyService.apply(economyConfig.deathRewards, player.getUUID(), true);
        EconomyService.apply(economyConfig.deathPenalties, player.getUUID(), false);
        if (killer != null) {
            EconomyService.apply(economyConfig.killRewards, killer.getUUID(), true);
            EconomyService.apply(economyConfig.killPenalties, killer.getUUID(), false);
        }
    }

    private static net.minecraft.server.level.ServerPlayer attackingPlayer(Entity source) {
        if (source instanceof net.minecraft.server.level.ServerPlayer player) return player;
        if (source instanceof Projectile projectile
                && projectile.getOwner() instanceof net.minecraft.server.level.ServerPlayer player) return player;
        return null;
    }

    private static String formatDeathMessage(String template, String player, String killer, String weapon,
                                             String weaponName, String cause, String world) {
        String replaced = template.replace("{player}", player)
                .replace("{killer}", killer)
                .replace("{weapon}", weapon)
                .replace("{weapon_name}", weaponName)
                .replace("{cause}", cause)
                .replace("{world}", world);
        return DeathPlaceholders.apply(new DeathPlaceholders.DeathContext(
                player, killer, weapon, weaponName, cause, world), replaced);
    }

    private static void executeDeathCommands(net.minecraft.server.MinecraftServer server, List<String> commands,
                                             String player, String killer, String weapon, String weaponName,
                                             String cause, String world) {
        for (String template : commands) {
            if (template == null || template.isBlank()) continue;
            server.getCommands().performPrefixedCommand(server.createCommandSourceStack(),
                    formatDeathMessage(template, player, killer, weapon, weaponName, cause, world));
        }
    }

    @SubscribeEvent
    public static void onNaturalSpawn(MobSpawnEvent.PositionCheck event) {
        if (config.disableNaturalMobSpawn && event.getSpawnType() == MobSpawnType.NATURAL) {
            event.setResult(MobSpawnEvent.PositionCheck.Result.FAIL);
        }
    }

    @SubscribeEvent
    public static void onPortal(BlockEvent.PortalSpawnEvent event) {
        if (config.blockPortals) event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onBed(CanPlayerSleepEvent event) {
        if (config.blockBeds) event.setProblem(net.minecraft.world.entity.player.Player.BedSleepingProblem.OTHER_PROBLEM);
    }

    @SubscribeEvent
    public static void onVehicle(EntityMountEvent event) {
        if (config.blockVehicles && event.isMounting()) event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onFarmland(BlockEvent.FarmlandTrampleEvent event) {
        if (config.protectFarmland) event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onExplosion(ExplosionEvent.Detonate event) {
        if (config.protectDroppedItems) {
            event.getAffectedEntities().removeIf(entity -> entity instanceof ItemEntity);
        }
    }

    @SubscribeEvent
    public static void onFallingBlock(EntityJoinLevelEvent event) {
        if (config.disableFallingBlocks && event.getEntity() instanceof FallingBlockEntity) event.setCanceled(true);
    }
}
