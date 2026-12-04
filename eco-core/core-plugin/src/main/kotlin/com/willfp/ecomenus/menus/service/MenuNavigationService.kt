package com.willfp.ecomenus.menus.service

import com.willfp.ecomenus.menus.ui.open
import org.bukkit.entity.Player
import wiki.ecohub.core.plugin.EcoPlugin
import wiki.ecohub.game.entity.toDispatcher
import wiki.ecohub.modules.menus.menu.Menu
import wiki.ecohub.modules.menus.menu.popPreviousMenu
import wiki.ecohub.modules.menus.openMenu
import wiki.ecohub.rules.chain.Chain

/** Opens menus, and goes back to the previous menu when one closes. */
class MenuNavigationService(
    private val plugin: EcoPlugin
) {
    /** @return False if [player] does not meet the menu's conditions; they are sent its messages instead. */
    fun open(player: Player, menu: LoadedMenu, parent: Menu? = null): Boolean {
        if (!menu.access.allows(player)) {
            for (message in menu.access.cannotOpenMessages) {
                player.sendMessage(message)
            }
            return false
        }

        forceOpen(player, menu, parent)
        return true
    }

    fun forceOpen(player: Player, menu: LoadedMenu, parent: Menu? = null) {
        menu.gui.open(player, parent)
        menu.openEffects?.trigger(player.toDispatcher())
    }

    fun handleClose(player: Player, menu: Menu, closeEffects: Chain?) {
        // If another eco menu is being force-opened, this close was triggered by explicit
        // navigation (e.g. open_menu effect). forceRenderedInventory already points to the
        // new menu, so player.openMenu != menu. Skip the auto-back in that case.
        val openMenu = player.openMenu
        if (openMenu != null && openMenu != menu) return
        val prev = menu.popPreviousMenu(player)
        if (prev == null || prev == menu) {
            closeEffects?.trigger(player.toDispatcher())
            return
        }
        plugin.scheduler.on(player).runLater(1) {
            prev.open(player)
        }
    }
}
