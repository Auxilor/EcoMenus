---
title: "Plugin Config"
sidebar_position: 3
---

EcoMenus is configured almost entirely through individual menu files; the global `config.yml`, at `/plugins/EcoMenus/config.yml`, has no options to set. After any change, run `/ecomenus reload` to apply it.

## Default config.yml

```yaml
#
# EcoMenus
#
```

The shipped file is intentionally empty. All behaviour lives in your menu files under `menus/`; see [How to Make a Custom Menu](how-to-make-a-custom-menu).

<hr/>

## Where to go next

- **Build a menu:** [How to Make a Custom Menu](how-to-make-a-custom-menu) for the per-menu config.
- **Commands:** [Commands and Permissions](commands-and-permissions) for opening menus and permission nodes.
- **Defaults:** the shipped config.yml lives [here](https://github.com/Auxilor/EcoMenus/blob/master/eco-core/core-plugin/src/main/resources/config.yml).