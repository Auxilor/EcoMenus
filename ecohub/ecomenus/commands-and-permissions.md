---
title: "Commands and Permissions"
sidebar_position: 2
---

EcoMenus adds one base command for opening and managing menus, plus an optional per-menu command. This page lists every command and the permission node that gates it.

| Command | Description | Permission |
| --- | --- | --- |
| **`/ecomenus`** | Base command; shows an unknown-subcommand message on its own. | `ecomenus.command.ecomenus` |
| **`/ecomenus open <menu> <player>`** | Opens a menu for a player, checking that menu's open conditions. Tells you when the player does not meet them. | `ecomenus.command.open` |
| **`/ecomenus forceopen <menu> <player>`** | Force-opens a menu for a player, bypassing its conditions. | `ecomenus.command.forceopen` |
| **`/ecomenus reload`** | Reloads the plugin and all menu configs. | `ecomenus.command.reload` |
| **`/<command>`** | Opens a menu from its `command:` value in the menu config. Players only. | `ecomenus.menus.<menu_id>.command` |

`ecomenus.command.ecomenus` is given to everyone by default. Every other permission, including each menu's command, is for operators until you grant it. `ecomenus.*` and `ecomenus.command.*` grant every `/ecomenus` command, but not the per-menu command permissions.

<hr/>

## Where to go next

- **Build a menu:** [How to Make a Custom Menu](how-to-make-a-custom-menu) to set a menu's `command:` and open conditions.
- **Configuration:** [Plugin Config](plugin-config) for the global `config.yml`.