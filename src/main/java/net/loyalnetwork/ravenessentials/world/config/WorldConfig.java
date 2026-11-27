package net.loyalnetwork.ravenessentials.world.config;

import net.loyalnetwork.coffeelib.api.config.ConfigFormat;
import net.loyalnetwork.coffeelib.api.config.annotation.Comment;
import net.loyalnetwork.coffeelib.api.config.annotation.ConfigFile;
import java.util.ArrayList;
import java.util.List;

/** Regras opcionais do mundo; todas ficam desligadas por padrão para preservar servidores existentes. */
@ConfigFile(value = "world", format = ConfigFormat.YAML)
public class WorldConfig {
    @Comment("Impede queda no void, levando o jogador ao spawn")
    public boolean blockVoid = false;
    @Comment("Impede o jogador de subir acima do teto do Nether")
    public boolean blockNetherRoof = false;
    @Comment("Impede dormir em camas")
    public boolean blockBeds = false;
    @Comment("Impede o uso de NameTag em mobs")
    public boolean blockNameTags = false;
    @Comment("IDs de blocos que não podem ser abertos, por exemplo minecraft:ender_chest")
    public List<String> blockedContainers = new ArrayList<>();
    @Comment("IDs de blocos que não aceitam interações com Shift pressionado")
    public List<String> blockedShiftContainers = new ArrayList<>();
    @Comment("Comandos bloqueados para jogadores, sem a barra inicial, por exemplo tp ou plugins")
    public List<String> blockedCommands = new ArrayList<>();
    @Comment("Comandos removidos da árvore Brigadier após o registro, sem a barra inicial")
    public List<String> deletedCommands = new ArrayList<>();
    @Comment("Palavras proibidas em nomes de jogadores")
    public List<String> bannedNameWords = new ArrayList<>();
    @Comment("Palavras proibidas no texto de placas")
    public List<String> blockedSignWords = new ArrayList<>();
    @Comment("Permite usar & seguido de código de cor no texto de placas")
    public boolean coloredSigns = false;
    @Comment("Permite usar & seguido de código de cor em nomes definidos na bigorna")
    public boolean coloredAnvils = false;
    @Comment("Impede a criação de portais")
    public boolean blockPortals = false;
    @Comment("Impede o teleporte de jogadores entre dimensões por portais")
    public boolean blockPortalTeleports = false;
    @Comment("Impede Ender Pearls de atravessarem a borda do mundo")
    public boolean blockPearlOutsideBorder = false;
    @Comment("Impede o uso de veículos")
    public boolean blockVehicles = false;
    @Comment("Impede pisoteio de plantações")
    public boolean protectFarmland = false;
    @Comment("Impede mobs naturais; ovos, spawners e comandos continuam funcionando")
    public boolean disableNaturalMobSpawn = false;
    @Comment("Impede dano do Ender Dragon")
    public boolean disableDragonDamage = false;
    @Comment("Impede completamente dano causado pelo Wither")
    public boolean disableWitherDamage = false;
    @Comment("Impede dano de cactos")
    public boolean disableCactusDamage = false;
    @Comment("Impede bolas de fogo de Blaze e Ghast")
    public boolean disableBlazeGhastFireballs = false;
    @Comment("Impede que zumbis e esqueletos sofram dano por fogo causado pelo sol")
    public boolean disableSunFire = false;
    @Comment("Impede a água de fluir verticalmente para baixo")
    public boolean disableWaterVerticalFlow = false;
    @Comment("Impede a água de congelar")
    public boolean disableWaterFreeze = false;
    @Comment("Impede gelo e neve de derreterem")
    public boolean disableIceSnowMelt = false;
    @Comment("Impede folhas de árvores de desaparecerem por decay")
    public boolean disableLeafDecay = false;
    @Comment("Impede explosões de destruir itens dropados")
    public boolean protectDroppedItems = false;
    @Comment("Desativa a chuva e trovoada")
    public boolean disableRain = false;
    @Comment("Desativa o ciclo do dia")
    public boolean disableDayCycle = false;
    @Comment("Desativa a fome")
    public boolean disableHunger = false;
    @Comment("Não deixa o jogador perder XP ao morrer")
    public boolean keepXpOnDeath = false;
    @Comment("Desativa as mensagens de morte vanilla")
    public boolean disableDeathMessages = false;
    @Comment("Ativa mensagens customizadas de morte para vítima, assassino e servidor")
    public boolean customDeathMessages = false;
    public String deathBroadcastText = "{player} foi morto por {killer}.";
    public String deathEnvironmentText = "{player} morreu.";
    public String deathVictimText = "Você morreu.";
    public String deathKillerText = "Você matou {player}.";
    @Comment("Comandos executados para o jogador morto; placeholders: {player}, {killer}, {weapon}, {weapon_name}, {cause}, {world}")
    public List<String> deathRewardCommands = new ArrayList<>();
    public List<String> deathPenaltyCommands = new ArrayList<>();
    @Comment("Comandos executados para o jogador que matou; usam os mesmos placeholders")
    public List<String> killRewardCommands = new ArrayList<>();
    public List<String> killPenaltyCommands = new ArrayList<>();
    @Comment("Desativa a propagação do fogo")
    public boolean disableFireSpread = false;
    @Comment("Mantém areia, cascalho e bigornas no lugar")
    public boolean disableFallingBlocks = false;
    @Comment("Derruba a cabeça do jogador ao morrer")
    public boolean dropPlayerHead = false;
    @Comment("Mostra uma mensagem de boas-vindas no chat")
    public boolean welcomeMessage = false;
    public String welcomeText = "Bem-vindo ao servidor, {player}!";
    @Comment("Mostra um title de boas-vindas")
    public boolean welcomeTitle = false;
    public String welcomeTitleText = "Bem-vindo!";
    public String welcomeSubtitleText = "Aproveite o servidor";
    @Comment("Expulsa jogadores quando o limite configurado é excedido")
    public boolean enforceMaxPlayers = true;
    @Comment("Quantidade de slots extras reservados para jogadores com a permissão VIP")
    public int vipSlots = 0;
    @Comment("Permissão necessária para usar os slots VIP")
    public String vipSlotPermission = "ravenessentials.vip";
    @Comment("Cooldown da Ender Pearl em segundos; 0 desativa")
    public int enderPearlCooldownSeconds = 0;
    @Comment("Segundos sem dano depois de um teleporte; 0 desativa")
    public int teleportProtectionSeconds = 0;
    @Comment("Impede que bigornas se danifiquem ao serem usadas ou caírem")
    public boolean infiniteAnvils = false;
    @Comment("Mensagens automáticas. Use {online} para jogadores online")
    public List<String> announcements = new ArrayList<>();
    public int announcementSeconds = 300;
}
