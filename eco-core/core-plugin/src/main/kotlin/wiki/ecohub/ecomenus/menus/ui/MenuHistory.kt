package wiki.ecohub.ecomenus.menus.ui

import org.bukkit.entity.Player
import wiki.ecohub.modules.menus.menu.Menu
import wiki.ecohub.modules.menus.menu.pushPreviousMenu

/**
 * Opens this menu and records [from] as the previous menu. getState reads from the now-current
 * RenderedInventory for this menu.
 */
fun Menu.open(
    player: Player,
    from: Menu? = null
) {
    this.open(player)
    if (from != null) {
        this.pushPreviousMenu(player, from)
    }
}
