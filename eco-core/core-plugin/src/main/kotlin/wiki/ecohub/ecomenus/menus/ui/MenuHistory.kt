package wiki.ecohub.ecomenus.menus.ui

import org.bukkit.entity.Player
import wiki.ecohub.modules.menus.menu.Menu
import wiki.ecohub.modules.menus.menu.previousMenus

/**
 * Opens this menu and records [from] as the previous menu, after the menus [player] reached
 * [from] through.
 */
fun Menu.open(
    player: Player,
    from: Menu? = null
) {
    this.openWithHistory(player, from?.let { it.previousMenus(player) + it }.orEmpty())
}

/**
 * Opens this menu with [history] as its previous menus, most recent last. The history is stored in
 * the state of the opened inventory, so it can only be recorded once the menu is open.
 */
fun Menu.openWithHistory(
    player: Player,
    history: List<Menu>
) {
    this.open(player)
    if (history.isNotEmpty()) {
        this.previousMenus(player).addAll(history)
    }
}
