package wiki.ecohub.ecomenus.api.navigation

import wiki.ecohub.ecomenus.api.event.PlayerMenuOpenEvent
import wiki.ecohub.ecomenus.api.menu.EcoMenu
import org.bukkit.entity.Player

/** Opens menus for players and tracks the menus they came from. */
interface MenuNavigationManager {
    /** If [player] meets [menu]'s conditions. */
    fun canOpen(player: Player, menu: EcoMenu): Boolean

    /**
     * Opens [menu] if [player] meets its conditions, or sends them its cannot open messages: `/ecomenus open` and
     * the menu's command. Fires [PlayerMenuOpenEvent].
     *
     * @return If the menu opened.
     */
    fun open(player: Player, menu: EcoMenu): Boolean

    /**
     * Opens [menu] without checking its conditions: `/ecomenus forceopen`. Fires
     * [PlayerMenuOpenEvent].
     *
     * @return If the menu opened.
     */
    fun forceOpen(player: Player, menu: EcoMenu): Boolean

    /**
     * Opens [menu] without checking its conditions, so closing it goes back to the menu [player] has open: the
     * `open_menu` effect. Fires [PlayerMenuOpenEvent].
     *
     * @return If the menu opened.
     */
    fun openOver(player: Player, menu: EcoMenu): Boolean

    /** The menu [player] has open, or null when it is not an EcoMenus menu. */
    fun getOpenMenu(player: Player): EcoMenu?

    /** Forgets the menus [player] came from, so closing goes back to none: the `reset_previous_menu` effect. */
    fun resetPreviousMenus(player: Player)
}
