package wiki.ecohub.ecomenus.menus.service

import wiki.ecohub.ecomenus.api.menu.MenusManager
import wiki.ecohub.ecomenus.core.registry.ConfigDrivenRegistry

/** The loaded menus. */
class MenuService(
    private val registry: ConfigDrivenRegistry<LoadedMenu>
) : MenusManager {
    override fun getMenus(): List<LoadedMenu> = registry.all().toList()

    override fun getMenu(id: String): LoadedMenu? = registry.find(id)
}
