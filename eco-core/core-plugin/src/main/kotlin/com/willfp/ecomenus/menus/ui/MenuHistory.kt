package com.willfp.ecomenus.menus.ui

import org.bukkit.entity.Player
import wiki.ecohub.modules.menus.menu.Menu
import wiki.ecohub.modules.menus.menu.pushPreviousMenu

fun Menu.open(
    player: Player,
    from: Menu? = null
) {
    this.open(player)
    if (from != null) {
        // getState reads from the now-current RenderedInventory for this menu.
        this.pushPreviousMenu(player, from)
    }
}
