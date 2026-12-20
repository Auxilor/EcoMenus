---
title: "How to Make a Custom Menu"
sidebar_position: 1
---

A **menu** is a config-driven GUI that players open with a command or another menu. Each menu file defines its **pages**, the **slots** (clickable items) on them, and the **effects** that run when a slot is clicked or the menu opens and closes. This page covers making one from scratch.

## Quick start

1. Open the `menus/` folder inside your EcoMenus config folder.
2. Copy `_example.yml` to a new file and name it after your menu, e.g. `store.yml`. The file name is the menu's ID.
3. Set the `title` and (optionally) a `command` to open it. The menu has one row for each line of a page's mask `pattern`.
4. Lay out your background in `pages` and add your clickable items to `slots`.
5. Run `/ecomenus reload` to load the menu.
6. Open it with `/ecomenus open <menu> <player>` (or your `command:` value) and confirm the GUI appears with your items.

:::tip
`_example.yml` is included as a reference and is **never loaded**, so copy or rename it to make a real menu. You can also organise menus into subfolders inside `menus/`, and they'll still load.
:::

## Naming and IDs

The file name without `.yml` is the menu's **ID**: `store.yml` has the ID `store`. You use that ID in `/ecomenus open`, `/ecomenus forceopen`, and the `open_menu` effect. Slot items are resolved through the [Item Lookup System](https://hub.auxilor.io/wiki/eco/the-item-lookup-system-the-item-lookup-system), so any item string that works elsewhere in eco works here too.

:::warning ID rules
IDs may only contain lowercase letters, numbers, and underscores (a-z, 0-9, _). No spaces, capitals, or hyphens, or the menu will not load.
:::

## The structure of a menu

A menu config has five parts:

| Part | What it controls |
| --- | --- |
| **Menu info** | The title, optional command, size, and auto-refresh. |
| **Open and close effects** | Conditions to open the menu, and effects that fire on open and close. |
| **Page arrows** | The forwards and backwards navigation items. |
| **Pages and masks** | How many pages there are and the background filler pattern. |
| **Slots** | The clickable items: their position, layer, conditions, and click effects. |

Here is a complete menu with every part in place:

```yaml
# === Menu info: title, command, size, refresh ===
title: "Store Menu" # The GUI title shown to the player.
command: store # Optional. Registers /store to open this menu, omit for no command.

refresh: # Optional. Re-renders the menu for viewers on a timer.
  enabled: false
  interval: 20 # Refresh interval in ticks (20 ticks = 1 second), minimum 1.

# === Open and close: conditions and effects ===
conditions: [ ] # Conditions the player must meet to open the menu.
cannot-open-messages: # Sent when the open conditions are not met.
  - "&cYou cannot open this menu!"
open-effects: [ ] # Effects that run when the menu opens.
close-effects: [ ] # Effects that run when the menu closes.

# === Page arrows: navigation between pages ===
forwards-arrow:
  item: arrow # The arrow item. Hidden automatically on the last page.
  name: "&fNext Page"
  enabled: true
  location:
    row: 6
    column: 8
backwards-arrow:
  item: arrow # Hidden automatically on the first page.
  name: "&fPrevious Page"
  enabled: true
  location:
    row: 6
    column: 2

# === Pages and masks: background layout ===
pages:
  - page: 1
    mask:
      items: # Each pattern digit maps to a material here (1 = first, 2 = second).
        - gray_stained_glass_pane
        - black_stained_glass_pane
      pattern: # One line per row, each exactly 9 characters. 0 means empty.
        - "211101112"
        - "211111112"
        - "210000012"
        - "210010012"
        - "211111112"
        - "211101112"

# === Slots: the clickable items ===
slots:
  - item: barrier
    name: "&cClose"
    location:
      row: 6
      column: 5
      page: 1
    left-click:
      - id: close_inventory
```

### Menu info

The top of the file sets the title and how the player gets in. The size comes from the mask `pattern`: one row for each line.

```yaml
title: "Store Menu" # The GUI title shown to the player.
command: store # Optional. Registers /store to open this menu, omit for no command.

refresh: # Optional. Re-renders the menu for viewers on a timer.
  enabled: false
  interval: 20 # Refresh interval in ticks (20 ticks = 1 second), minimum 1.
```

Enable `refresh` when slot items change while the menu is open (e.g. a balance display), so viewers see updates without reopening.

### Open and close effects

Gate who can open the menu, and run effects when it opens or closes.

```yaml
conditions: [ ] # Conditions the player must meet to open the menu.
cannot-open-messages: # Sent when the open conditions are not met.
  - "&cYou cannot open this menu!"
open-effects: # Run once when the menu opens.
  - id: send_message
    args:
      message: "&aOpened the store"
close-effects: [ ] # Run once when the menu closes.
```

When a menu was opened from another menu with `open_menu`, closing it reopens that menu instead, and `close-effects` do not run. They run when the player closes a menu with no previous menu to return to.

:::danger Effects are their own system
Effects, conditions, and chains are a shared libreforge system, documented in full elsewhere:

- [Configuring an Effect](https://hub.auxilor.io/wiki/libreforge/configuring-an-effect)
- [Configuring an Effect Chain](https://hub.auxilor.io/wiki/libreforge/configuring-a-chain)
:::

### Page arrows

The forwards and backwards arrows move the player between pages.

```yaml
forwards-arrow:
  item: arrow # The arrow item. Hidden automatically on the last page.
  name: "&fNext Page"
  enabled: true # Set false to remove this arrow entirely.
  location:
    row: 6
    column: 8
backwards-arrow:
  item: arrow # Hidden automatically on the first page.
  name: "&fPrevious Page"
  enabled: true
  location:
    row: 6
    column: 2
page-change-sound: # Optional. The sound played when changing pages. Leave it out for no sound.
  enabled: true
  sound: ui.button.click
  pitch: 1.0
  volume: 1.0
```

To show a greyed-out arrow on the first or last page instead of hiding it, give the arrow an inactive state:

```yaml
forwards-arrow:
  item:
    active: arrow
    inactive: gray_dye # Shown on the last page
  name:
    active: "&fNext Page"
    inactive: "&7Next Page"
```

The older form, with the name inline in the lookup string (`item: arrow name:"&fNext Page"`) and `item-inactive`, still works.

`%page%` and `%max_page%` work in the arrow item names.

### Pages and masks

Each page has a **mask**: a list of materials and a pattern that paints them onto the background.

```yaml
pages:
  - page: 1 # The page number.
    mask:
      items: # Pattern digit 1 = first material, 2 = second, up to 9.
        - gray_stained_glass_pane
        - black_stained_glass_pane
      pattern: # One line per row, each exactly 9 characters. 0 leaves the slot empty.
        - "211101112"
        - "211111112"
        - "210000012"
        - "210010012"
        - "211111112"
        - "211101112"
```

:::info How masks fill slots
The mask is the background layer. Any slot left as `0`, or covered by a higher-layer slot, shows the slot item instead. See [Pages](https://hub.auxilor.io/wiki/eco/pages) for the full system.
:::

### Slots

A slot is a positioned item with optional conditions and per-click effects.

```yaml
slots:
  - item: barrier # Resolved through the Item Lookup System.
    name: "&cClose" # Optional. The item name.
    lore: [ ] # Optional. Replaces the item's lore, and supports placeholders.
    location:
      row: 6
      column: 5
      page: 1 # Optional. Omit to place the slot on every page.
      layer: 2 # Optional. Higher layers render on top, so stacked slots can swap by condition. Defaults to the middle layer.
    conditions: [ ] # Conditions required for the slot to show and be clickable.
    show-if-not-met: false # If true, the item still shows when conditions fail, but is unclickable, with the conditions' not-met lines added to its lore.
    left-click:
      - id: close_inventory
    right-click: [ ]
    shift-left-click: [ ]
    shift-right-click:
      - id: open_menu # An EcoMenus effect. Opens another menu and remembers this one.
        args:
          menu: another_menu
```

A name inline in the lookup string (`item: barrier name:"&cClose"`) still works; when both are set, the `name` key wins.

To show the same slot in several places, add a `locations` list. Each entry takes a `row` and `column`, and `page` and `layer` still come from `location`:

```yaml
slots:
  - item: barrier
    name: "&cClose"
    location:
      page: 1
    locations:
      - row: 6
        column: 1
      - row: 6
        column: 9
    left-click:
      - id: close_inventory
```

The page arrows accept the same `locations` list beside their `location`.

Slot `item` strings can contain placeholders, resolved for each player, e.g. `player_head head:%player%`. The page arrows sit on the top layer, so a slot covers an arrow only with an explicit `layer`.

Each slot supports a click handler for each click type, each running its own effects. The common ones:

| Action | Runs when |
| --- | --- |
| **`left-click`** | The item is left-clicked. |
| **`right-click`** | The item is right-clicked. |
| **`shift-left-click`** | The item is shift + left-clicked. |
| **`shift-right-click`** | The item is shift + right-clicked. |

Any other Bukkit click type works the same way, written in lowercase with hyphens and ending in `-click`, e.g. `middle-click`, `double-click`, `drop-click`, `number-key-click` or `swap-offhand-click`.

:::info Menu navigation effects
EcoMenus adds two effects for linking menus: `open_menu` (opens a menu by ID and pushes the current one onto the back stack, so closing returns to it) and `reset_previous_menu` (clears that back stack). Use them in any click handler. `open_menu` opens the target menu even if the player does not meet its `conditions`.
:::

With your slots in place the menu is complete, so reload and open it to test. If something is off, the common causes are below.

## Internal placeholders

| Placeholder | What it returns |
| --- | --- |
| `%page%` | The current page, in the `title` and the arrow item names |
| `%max_page%` | The number of pages, in the `title` and the arrow item names |

:::tip Troubleshooting
- **Menu won't load after a reload?** The file name is the ID, so check it is all lowercase letters, numbers, and underscores, and that the YAML is valid.
- **`_example.yml` won't open?** It is intentionally never loaded. Copy or rename it to a real menu file first.
- **A slot item is missing?** Its `conditions` are probably not met. Set `show-if-not-met: true` to keep it visible but unclickable, or check the item string against the Item Lookup System.
- **Slot hidden behind the background?** Give it a higher `layer` so it renders on top of the mask.
- **Menu opens empty?** Check the console for a warning about `pages`. A menu needs at least one page under `pages` to show anything.
- **Console warns about `refresh.interval`?** `refresh` is enabled with no `interval`, or an interval below 1, so the menu refreshes every tick. Set an interval of 1 or more.
:::

<hr/>

## Where to go next

- **Effects and conditions:** [Configuring an Effect](https://hub.auxilor.io/wiki/libreforge/configuring-an-effect) and [Configuring a Chain](https://hub.auxilor.io/wiki/libreforge/configuring-a-chain) for everything a click can do.
- **Items:** the [Item Lookup System](https://hub.auxilor.io/wiki/eco/the-item-lookup-system-the-item-lookup-system) for crafting your slot items.
- **Commands:** [Commands and Permissions](commands-and-permissions) to open menus and gate access.
- **Defaults:** the shipped [`_example.yml`](https://github.com/Auxilor/EcoMenus/tree/master/eco-core/core-plugin/src/main/resources/menus) as a starting point.