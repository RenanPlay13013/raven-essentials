# O que falta no RavenEssentials

Levantado do cartão **Raven Essentials** (lista "A fazer" do quadro Raven Network, no Trello),
a partir da página salva em 2026-11-20.

| Checklist | Feito no cartão |
|---|---|
| Comandos | 27/59 |
| Funções | 0/53 |
| Future Ideas | 0/7 |

> A coluna "Feito no cartão" é a foto do Trello em 2026-11-20; ela não inclui o que foi feito
> depois. As caixas abaixo são o estado atual no mod.

> **Já existem no mod e agora estão marcados:** `/back`, `/lixeira` (`/trash`), os sete comandos
> de kit, as homes e o sistema de teleporte. Os comandos feitos usam nomes em inglês no mod:
> `/anvil` (bigorna), `/hat` (chapeu), `/compact` (compactar), `/colors` (cores), `/smelt`
> (derreter), `/ec` (echest), `/nightvision` (luz), `/repair` (reparar) e `/gm` (gamemode).

---

## Comandos

### Homes
Feitos no mod (o cartão ainda pode estar desmarcado): o básico por comando, o resto no menu do `/homes`
(botão direito numa home: mover, renomear, ícone, pública, apagar). Aparência e mensagens em
`raven/essentials/homes.yml`; limite por `ravenessentials.homes.limit.<N>`.

- [x] `/sethome` — Define uma home. (`/sethome [home]`; sem nome, `home`)
- [x] `/home` — Teleporta até uma home. (`/home [home]`, ou `/home dono:home` para a pública de outro)
- [x] `/homes` — Mostra a lista de homes salvas. (`/homes [jogador]`)
- [x] `/delhome` — Deleta uma home. (`/delhome <home>`)
- [x] `/publica` — Define uma home como pública. (`/homes` → botão direito → Pública)

### Warps
- [x] `/setwarp` — Define uma warp.
- [x] `/warp` — Teleporta até uma warp.
- [x] `/warps` — Lista todas as warps disponíveis.
- [x] `/delwarp` — Deleta uma warp.

### Kits
Feitos no mod por menu (o cartão ainda pode estar desmarcado): `/kit view` (ou `/kit`, `/kits`) lista os kits e
mostra os itens de cada um (`/kit view [jogador] <kit>` abre direto a prévia, também para
outro jogador), `/kit claim [kit]` pega, `/kit give` dá por fora das regras, `/kit reset` zera o
cooldown, e o `/kit admin` cria, edita (itens, ícone, nome, cooldown, acesso) e exclui. Aparência e mensagens em `raven/essentials/kits.yml`.

- [x] `/criarkit` — Cria um kit. (`/kit admin` → Criar kit)
- [x] `/kit` — Pega um kit. (`/kit claim [kit]`)
- [x] `/kits` — Lista todos os kits disponíveis. (`/kit view`)
- [x] `/darkit` — Envia um kit para um player. (`/kit give <jogador> <kit>`)
- [x] `/verkit` — Visualiza os itens de um kit. (`/kit view` → clique no kit)
- [x] `/editarkit` — Edita um kit criado. (`/kit admin` → clique no kit)
- [x] `/delkit` — Deleta um kit. (`/kit admin` → kit → Excluir)

### Teleporte
Feitos: `/tp` (coordenadas/dimensão), `/back` (último teleporte ou morte) e `/spawn` usam o
`PlayerTracker` e o `Locations`; o `/back` guarda o local atual antes de voltar. Os pedidos e os
teleportes para outros jogadores ficam em [Pedidos de teleporte](#pedidos-de-teleporte).

- [x] `/tp` — Teleporta para coordenadas/dimensão. (`/tp <x> <y> <z> [dimensão]`)
- [x] `/back` — Volta ao local anterior. (`/back`)
- [x] `/spawn` — Teleporta ao spawn do mundo. (`/spawn`)

### Pedidos de teleporte
Feitos: os pedidos ficam pendentes por `request-seconds` e o alvo recebe botões de aceitar/negar no
chat. O `/tptoggle` fica salvo no jogador (attachment `tp_disabled`). Aparência e mensagens em
`raven/essentials/tpa.yml`; permissões `ravenessentials.tpa`, `.tpaccept`, `.tpdeny`, `.tpcancel`
e `.tptoggle` para todos, e `/tphere`/`/tpall` para a staff (operadores por padrão).

- [x] `/tpa` — Envia uma solicitação de teleporte.
- [x] `/tpaccept` — Aceita uma solicitação de teleporte.
- [x] `/tpdeny` — Rejeita uma solicitação de teleporte.
- [x] `/tpcancel` — Cancela uma solicitação de teleporte enviada.
- [x] `/tptoggle` — Desativa o recebimento de solicitações de teleporte.
- [x] `/tphere` — Teleporta um player até você.
- [x] `/tpall` — Teleporta todos os players.

### PvP
- [x] `/pvp` — Ativa ou desativa o PvP individual do jogador. O estado é persistido entre relogs e mortes;
  o dano entre jogadores é bloqueado quando o atacante ou a vítima está com o PvP desativado.

### Administração
- [x] `/setspawn` — Define o spawn do servidor.
- [x] `/invsee` — Abre o inventário de um player.
- [x] `/sudo` — Executa um comando para um player.
- [x] `/editaritem` — Edita o nome do item que está na mão.
- [x] `/executarsom` — Executa um som para um player ou para todo o servidor.
- [x] `/money give <jogador|*|**> <moeda> <quantia>` — Adiciona saldo.
- [x] `/money take <jogador|*|**> <moeda> <quantia>` — Retira saldo.
- [x] `/money set <jogador|*|**> <moeda> <quantia>` — Define saldo.

Nos comandos de economia, `*` executa para todos os jogadores online e `**` executa para todos os
jogadores registrados no banco, inclusive offline.

### Informação
- [x] `/seen` — Visualiza as informações persistidas de um player.
- [x] `/estatisticas` — Mostra sessões e tempo jogado de um player.

### Já feitos no mod (conferir no cartão)
Estes já existem no mod, mas não estavam na lista. O nome do mod vai entre parênteses.

- [x] `/lixeira` — Abre a lixeira. (`/trash`, `/disposal`)
- [x] `/bigorna` — Abre uma bigorna. (`/anvil`)
- [x] `/chapeu` — Coloca o item da mão na cabeça. (`/hat`)
- [x] `/compactar` — Compacta os itens do inventário. (`/compact`)
- [x] `/cores` — Mostra a lista de cores e formatações. (`/colors`)
- [x] `/derreter` — Derrete os itens da mão. (`/smelt`)
- [x] `/echest` — Abre o ender chest. (`/ec`)
- [x] `/luz` — Liga/desliga a visão noturna. (`/nightvision`)
- [x] `/reparar` — Repara o item da mão. (`/repair`)
- [x] `/gamemode` — Muda o modo de jogo. (`/gm`)

---

## Funções que faltam

### Bloqueios
- [x] Bloquear os players de abrirem certos tipos de contêineres.
- [x] Bloquear os players de caírem no void.
- [x] Bloquear a cama.
- [x] Bloquear comandos específicos. Configure `blockedCommands` em `raven/essentials/world.yml`.
- [x] Bloquear a água de congelar. Configure `disableWaterFreeze` em `world.yml`.
- [ ] Bloquear o craft de certos itens.
- [x] Bloquear a criação de portais.
- [x] Bloquear o gelo e a neve de derreterem. Configure `disableIceSnowMelt` em `world.yml`.
- [x] Bloquear os zumbis e esqueletos de pegarem fogo com o sol. Configure `disableSunFire` em `world.yml`.
- [x] Bloquear o uso da NameTag nos mobs.
- [x] Bloquear o uso de nicks impróprios (bloquear certas palavras no nick).
- [x] Bloquear o player de passar para o outro lado da borda com ender pearl.
- [x] Bloquear palavras de serem usadas em placas. Configure `blockedSignWords` em `world.yml`.
- [x] Bloquear o SHIFT em certos contêineres. Configure `blockedShiftContainers` em `world.yml`.
- [x] Bloquear a utilização de veículos.
- [x] Bloquear subir em cima do teto do Nether.
- [x] Bloquear o teleporte por portais.
- [x] Bloquear o bug do duplo login; a sessão anterior do mesmo UUID é desconectada antes da entrada.
- [x] Bloquear as explosões de destruírem itens dropados no chão.
- [x] Bloquear o dup do money (NaN e null); valores inválidos são rejeitados pelo provider e pelos comandos.

### Desativar comportamentos do mundo
- [x] Desativar a chuva.
- [x] Desativar o ciclo do dia.
- [x] Desativar o dano do Ender Dragon.
- [x] Desativar o dano do Wither (completamente).
- [x] Desativar o flow Y da água (impede a água de escorrer para baixo).
- [x] Desativar a fome.
- [x] Desativar a mensagem de morte (entrada e saída continuam pendentes).
- [x] Desativar o spawn de mobs naturais (só nasce com ovo, spawner ou comando).
- [x] Desativar a propagação do fogo.
- [x] Desativar a queda da areia e do cascalho.
- [x] Desativar a queda da bigorna.
- [x] Desativar a queda das folhas das árvores quebradas. Configure `disableLeafDecay` em `world.yml`.
- [x] Desativar as plantações de serem quebradas quando pisoteadas.
- [x] Desativar o dano dos cactos.
- [x] Desativar as bolas de fogo do Blaze e do Ghast.

### Sistemas
- [x] Deletar comandos do servidor. Configure `deletedCommands` em `world.yml`; os nós são removidos após o registro completo.
- [ ] Administrar os plugins do servidor (Plugman).
- [x] Bigornas infinitas (você repara na bigorna e ela não quebra). Configure `infiniteAnvils` em `world.yml`.
- [x] Cores nas placas. Configure `coloredSigns: true` e use códigos `&` no texto.
- [x] Cores nas bigornas. Configure `coloredAnvils: true` e use códigos `&` no nome.
- [x] Cooldown para o uso da ender pearl.
- [x] Não tomar dano por alguns segundos ao se teleportar.
- [x] Limitar o número de players do servidor.
- [x] Slots para VIPs. O limite base vem de `server.properties` (`max-players`); configure `vipSlots`, `vipSlotPermission` e `enforceMaxPlayers` em `world.yml`.
- [x] Não perder o XP ao morrer.
- [x] Mensagem de boas-vindas ao entrar no servidor.
- [x] Title de boas-vindas ao entrar no servidor.
- [x] Sistema de morte completo, com mensagem para quem matou, para quem morreu e broadcast.
- [x] Dropar a cabeça do player ao morrer.
- [x] Auto-anúncio que envia mensagens automaticamente no chat.

As mensagens de morte aceitam `{player}`, `{killer}`, `{weapon}`, `{weapon_name}`, `{cause}` e `{world}`.
As listas `deathRewardCommands`, `deathPenaltyCommands`, `killRewardCommands` e `killPenaltyCommands`
em `world.yml` executam comandos do servidor após uma morte, usando os mesmos placeholders.

O Essentials também registra um provider multi-moeda na CoffeeLib. As moedas são criadas pela lista
`currencies` de `raven/essentials/economy.yml`, e cada uma tem `id`, `displayName`,
`fractionalDigits` e `initialBalance`. Os saldos ficam persistidos no Hibernate. Os mapas
`deathRewards`, `deathPenalties`, `killRewards` e `killPenalties` desse arquivo aplicam valores
diretamente nas moedas configuradas. Em textos processados pela CoffeeLib, os placeholders de morte
podem ser usados como `%ravenessentials_player%`, `%ravenessentials_killer%`,
`%ravenessentials_weapon%`, `%ravenessentials_weapon_name%`, `%ravenessentials_cause%` e
`%ravenessentials_world%` durante o contexto de uma morte; também existem as versões com prefixo
`death_`.

---

## Future Ideas
- [ ] Executar comandos quando o player entrar no servidor pela primeira vez.
- [ ] Scoreboard (simples).
- [ ] Tablist.
- [ ] `/particular` — Define uma home como particular. (As homes já são particulares.)
- [ ] `/setmundovip` — Define o mundo VIP e o não VIP do servidor.
- [ ] `/mundovip` — Teleporta até o mundo VIP.
- [ ] `/system` — Comando geral do plugin, com diversas funções.
- [x] `/broadcast` — Envia uma mensagem global com formatação padrão, personalizada ou neutra.
- [ ] `/sgive` — Envia geradores para um player.
- [x] `/divulgar` — Divulga uma mensagem configurada no chat, com permissão por divulgação e som opcional.
- [x] `/announcement <nome>` — Envia um anúncio configurado, escolhido pelo jogador ou console, com som opcional.

---

## O que já ajuda
- **Warps:** o pacote `home` é quase o mesmo sistema (local salvo, menu, ir pela lista), só
  sem dono e sem limite. O `Positions` já guarda a volta para o `/back`.
- **Sistema de teleporte:** `TeleportService`/`TeleportRequests` em `teleport/application`,
  config `raven/essentials/tpa.yml`, `TeleportToggle` no attachment `tp_disabled` e os comandos
  em `teleport/command`. `/tphere` e `/tpall` respeitam o vanish e guardam o `/back`.
- **`/seen`:** o `PlayerRepository.findByName` e o histórico do jogador (`firstJoin`, `lastJoin`, `playTime`).
- **Qualquer menu novo:** o pacote `menu` (config de menu em YAML, páginas, placeholders,
  prompt por chat, confirmação, botões), usado pelos kits e pelas homes.
