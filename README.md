<div align="center">

[![Magic](https://i.imgur.com/E1U4CaR.png)](https://www.spigotmc.org/resources/magic.1056/)

# Magic

**Magic wands, items, spells and mobs for your server.**

[![Spigot rating](https://img.shields.io/spiget/rating/1056?style=flat&label=Spigot%20rating&color=6d2fa0)](https://www.spigotmc.org/resources/magic.1056/)
[![Servers](https://img.shields.io/bstats/servers/321?style=flat&label=servers&color=6d2fa0)](https://bstats.org/plugin/bukkit/Magic/321)
[![Minecraft](https://img.shields.io/badge/Minecraft-1.17%20and%20up-4a5fa5?style=flat)](#download)
[![Code size](https://img.shields.io/github/languages/code-size/elBukkit/MagicPlugin?style=flat&color=4a5fa5)](https://github.com/elBukkit/MagicPlugin)
[![License](https://img.shields.io/github/license/elBukkit/MagicPlugin?style=flat&color=4a5fa5)](LICENSE)

[![Discord](https://discord.com/api/guilds/580099743875727363/widget.png)](https://discord.elmakers.com "Discord")

[FAQ](https://github.com/elBukkit/MagicPlugin/wiki/FAQ) | [Wiki](https://github.com/elBukkit/MagicPlugin/wiki) | [Reference](https://reference.elmakers.com/) | [Spells and wands](https://magic.elmakers.com/) | [Sandbox](http://sandbox.elmakers.com/) | [Discord](https://discord.elmakers.com)

<a href="https://www.youtube.com/watch?v=2k3Zy9TFUKw"><img width="640" src="https://i.imgur.com/jf2vpKB.png" alt="Introduction video: a wizard holding a wand under a magic sky"></a>

</div>

Magic plugin for CraftBukkit/Spigot. Adds powerful magic wands and items to your server. Players may obtain or craft wands that can cast a variety of configurable spells: left-click casts the active spell, and an enchanting table upgrades the wand.

You can try it on the development server, `mine.elmakers.com`.

## Download

Get it from [SpigotMC](https://www.spigotmc.org/resources/magic.1056/) or [BukkitDev](https://dev.bukkit.org/projects/magic).

| Minecraft | Magic |
|---|---|
| 1.17 and up | [Latest version](https://www.spigotmc.org/resources/magic.1056/history) |
| 1.9.3 and up | [10.9.8](https://releases.elmakers.com/Magic-10.9.8.jar) |
| 1.9 | [6.0.4](https://www.spigotmc.org/resources/magic.1056/download?version=74655) |
| 1.8.8 to 1.8.9 | [5.5.6](https://dev.bukkit.org/projects/magic/files/2597587) |
| 1.8.1 to 1.8.8 | [5.3.3](https://dev.bukkit.org/projects/magic/files/911768) |

## Built-in examples

A new install runs the `survival` example, an "RPG lite" extension of survival. Others turn Magic into something else entirely:

| Example | Theme |
|---|---|
| [`potter`](https://github.com/elBukkit/MagicPlugin/wiki/Potter) | Harry Potter |
| [`stars`](https://github.com/elBukkit/MagicPlugin/wiki/Stars) | Star Wars |
| [`bending`](https://github.com/elBukkit/MagicPlugin/wiki/Bending) | Avatar |
| `war` | Guns and cars |
| [`engineering`](https://github.com/elBukkit/MagicPlugin/wiki/Engineering) | Building magic, an add-on for survival |

```
/mconfig example set potter
/mconfig example add engineering
```

`set` replaces the active example, `add` puts one on top. Try them on a test server first, a different example can break existing wands. The full list is [in the wiki](https://github.com/elBukkit/MagicPlugin/wiki/Examples).

## Commands

| Command | What it does |
|---|---|
| `/wand` | Create and modify wands, `/help wand` lists the subcommands |
| `/cast <spell>` | Cast a spell directly |
| `/spells` | List all spells |
| `/mitem` | Create and modify custom items |
| `/mconfig editor` | Edit spells, wands and mobs in the web editor |
| `/getrp` | Get the resource pack or change its settings |

The [resource pack](https://github.com/elBukkit/Magic-RP) lives in its own repository. To use Magic from your own plugin, see the [API](MagicAPI/README.md).

## Compile

Requires JDK 17 or newer, the classes target Java 17. Import directly as Maven Project. Build against parent with `clean install`:

```
mvn clean install
```

## Credits

- Lead Developer: NathanWolf
- Contributing Developers: killme, dumptruckman, S-Toad, Boosik, Dr00bles, grisstyl

Please see the README in the [resource pack repository](https://github.com/elBukkit/Magic-RP) for artist credits!

Some of the spell icons contained in this plugin are used with permission from eleazzaar's [Painterly Spell Icons pack](https://opengameart.org/content/painterly-spell-icons-part-1). This pack is licensed under Creative Commons 3.0, any re-use needs to fall under that license and not the less-restrictive MIT license that covers the rest of the Magic source code and assets.

Powered by<br>
[![JetBrains logo.](https://resources.jetbrains.com/storage/products/company/brand/logos/jetbrains.svg)](https://jb.gg/OpenSource)

## Issues

Issues, feature requests, or suggestions for this plugin should be made at our [issue tracker](https://github.com/elBukkit/MagicPlugin/issues). For questions, come to the [Discord server](https://discord.elmakers.com).
