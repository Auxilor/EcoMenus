<div align="center">

# EcoMenus

**Custom GUIs from config files, with effects on every click.**

[![Version](https://img.shields.io/github/v/tag/Auxilor/EcoMenus?sort=semver&style=for-the-badge&label=version&color=2ea44f)](https://ecohub.wiki/resources/ecomenus)
[![Build](https://img.shields.io/github/actions/workflow/status/Auxilor/EcoMenus/build.yml?branch=master&style=for-the-badge&label=build)](https://github.com/Auxilor/EcoMenus/actions/workflows/build.yml)
[![Servers](https://img.shields.io/bstats/servers/31230?style=for-the-badge&color=informational)](https://bstats.org/plugin/bukkit/EcoMenus/31230)
[![Players](https://img.shields.io/bstats/players/31230?style=for-the-badge&color=informational)](https://bstats.org/plugin/bukkit/EcoMenus/31230)
[![Discord](https://img.shields.io/discord/452518336627081236?style=for-the-badge&label=discord&color=5865F2)](https://discord.gg/ZcwpSsE)

![Minecraft 1.21+](https://img.shields.io/badge/Minecraft-1.21+-62B47A?style=flat-square)
![Spigot, Paper and Folia](https://img.shields.io/badge/Spigot%20%7C%20Paper%20%7C%20Folia-supported-F7CF0D?style=flat-square)
[![License](https://img.shields.io/badge/license-GPLv3-lightgrey?style=flat-square)](LICENSE.md)

[Download](#download) · [Documentation](https://ecohub.wiki/wiki/ecomenus) · [Features](#features) · [Build](#build) · [Discord](https://ecohub.wiki/discord) · [Donate](https://ecohub.wiki/donate)

</div>

---

## Features

- **Clicks that run effects.** Send messages, give items, run commands, open menus and hundreds more.
- **Layers.** Several items can share a slot, each shown under its own conditions.
- **Pages and masks.** Multi-page menus with filler patterns and navigation arrows.
- **Menus that link.** Menus open each other and remember where the player came from.

## Download

| | |
| --- | --- |
| **EcoMenus** | [EcoHub](https://ecohub.wiki/resources/ecomenus), [SpigotMC](https://www.spigotmc.org/resources/134977/), [BuiltByBit](https://builtbybit.com/resources/115697/), [VoxelShop](https://polymart.org/resource/9992) or [McModels](https://mcmodels.net/products/16917/ecomenus/) |
| **Requires** | [eco](https://ecohub.wiki/resources/eco) 2027.01 or newer |
| **Minecraft** | 1.21 or newer |
| **Server** | Paper (recommended), Spigot or Folia |

Put EcoMenus and eco in `plugins/` and restart.

> [!IMPORTANT]
> **Coming from a version before 2027.01?** Back up your server and database, then update eco and all of your eco plugins
> together. Old and new versions do not work with each other. The [eco README](https://github.com/Auxilor/eco#download) has the
> details.

## Documentation

The [wiki](https://ecohub.wiki/wiki/ecomenus) covers everything. Good places to start:

- [How to Make a Custom Menu](ecohub/ecomenus/how-to-make-a-custom-menu.md)
- [Commands and Permissions](ecohub/ecomenus/commands-and-permissions.md)
- [Plugin Config](ecohub/ecomenus/plugin-config.md)

## Build

You need Java 25 or newer to run Gradle.

```bash
git clone https://github.com/Auxilor/EcoMenus
cd EcoMenus
./gradlew build
```

### API

`build.gradle.kts`

```kotlin
repositories {
    maven("https://ecohub.wiki/maven/api/")
}

dependencies {
    compileOnly("wiki.ecohub:EcoMenus:2027.01")
}
```

Questions are welcome in the [Discord](https://ecohub.wiki/discord).

## License

EcoMenus is licensed under the [GNU GPLv3](LICENSE.md).

---

<div align="center">

### Our hosting partner

<a href="https://bearded.wtf/eco"><img src="https://ecohub.wiki/api/public/media/beardedhost-wide" alt="BeardedHost"></a>

</div>
