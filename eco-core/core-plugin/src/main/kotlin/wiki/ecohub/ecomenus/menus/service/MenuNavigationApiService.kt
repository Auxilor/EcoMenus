package wiki.ecohub.ecomenus.menus.service

import wiki.ecohub.ecomenus.api.menu.EcoMenu
import wiki.ecohub.ecomenus.api.navigation.MenuNavigationManager
import org.bukkit.entity.Player
import wiki.ecohub.modules.menus.helper.openMenu

/** The navigation API: resolves API menus to loaded ones, then hands over to [MenuNavigationService]. */
class MenuNavigationApiService(
    private val menus: MenuService,
    private val navigation: MenuNavigationService
) : MenuNavigationManager {
    override fun canOpen(player: Player, menu: EcoMenu): Boolean =
        menus.getMenu(menu.id)?.run { access.allows(player) } == true

    override fun open(player: Player, menu: EcoMenu): Boolean =
        menus.getMenu(menu.id)?.let { navigation.open(player, it) } == true

    override fun forceOpen(player: Player, menu: EcoMenu): Boolean =
        menus.getMenu(menu.id)?.let { navigation.forceOpen(player, it) } == true

    override fun openOver(player: Player, menu: EcoMenu): Boolean =
        menus.getMenu(menu.id)?.let { navigation.forceOpen(player, it, player.openMenu) } == true

    override fun getOpenMenu(player: Player): EcoMenu? {
        val gui = player.openMenu ?: return null
        return menus.getMenus().firstOrNull { it.gui == gui }
    }

    override fun resetPreviousMenus(player: Player) {
        navigation.resetPreviousMenus(player)
    }
}
