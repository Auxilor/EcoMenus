package wiki.ecohub.ecomenus.menus.service

import wiki.ecohub.ecomenus.api.event.PlayerMenuCloseEvent
import wiki.ecohub.ecomenus.api.event.PlayerMenuOpenEvent
import wiki.ecohub.ecomenus.core.event.EventDispatcher
import wiki.ecohub.ecomenus.menus.ui.open
import wiki.ecohub.ecomenus.menus.ui.openWithHistory
import org.bukkit.entity.Player
import wiki.ecohub.core.plugin.EcoPlugin
import wiki.ecohub.modules.menus.menu.Menu
import wiki.ecohub.modules.menus.menu.clearPreviousMenus
import wiki.ecohub.modules.menus.menu.popPreviousMenu
import wiki.ecohub.modules.menus.menu.previousMenus
import wiki.ecohub.modules.menus.helper.openMenu

/** Opens menus, and goes back to the previous menu when one closes. */
class MenuNavigationService(
    private val plugin: EcoPlugin,
    private val events: EventDispatcher
) {
    /**
     * @return False if [player] does not meet the menu's conditions, and was sent its messages, or the open was
     * cancelled.
     */
    fun open(player: Player, menu: LoadedMenu, parent: Menu? = null): Boolean {
        if (!menu.access.allows(player)) {
            for (message in menu.access.cannotOpenMessages) {
                player.sendMessage(message)
            }
            return false
        }

        return show(player, menu, parent, isForced = false)
    }

    /** @return False if the open was cancelled. */
    fun forceOpen(player: Player, menu: LoadedMenu, parent: Menu? = null): Boolean =
        show(player, menu, parent, isForced = true)

    fun resetPreviousMenus(player: Player) {
        player.openMenu?.clearPreviousMenus(player)
    }

    /**
     * If another eco menu is being force-opened, this close was triggered by explicit
     * navigation (e.g. open_menu effect). forceRenderedInventory already points to the
     * new menu, so player.openMenu != menu. Skip the auto-back in that case.
     */
    fun handleClose(player: Player, menu: LoadedMenu) {
        val openMenu = player.openMenu
        if (openMenu != null && openMenu != menu.gui) return
        events.dispatch(PlayerMenuCloseEvent(player, menu))
        val prev = menu.gui.popPreviousMenu(player)
        if (prev == null || prev == menu.gui) {
            menu.effects.runClose(player)
            return
        }
        val history = menu.gui.previousMenus(player).toList()
        plugin.scheduler.onEntity(player).runLater(1) {
            prev.openWithHistory(player, history)
        }
    }

    private fun show(player: Player, menu: LoadedMenu, parent: Menu?, isForced: Boolean): Boolean {
        if (!events.dispatch(PlayerMenuOpenEvent(player, menu, isForced))) {
            return false
        }

        menu.gui.open(player, parent)
        menu.effects.runOpen(player)
        return true
    }
}
