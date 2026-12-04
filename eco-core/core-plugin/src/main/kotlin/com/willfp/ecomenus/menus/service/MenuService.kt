package com.willfp.ecomenus.menus.service

import com.willfp.ecomenus.api.menu.MenusManager
import com.willfp.ecomenus.core.registry.ConfigDrivenRegistry

/** The loaded menus. */
class MenuService(
    private val registry: ConfigDrivenRegistry<LoadedMenu>
) : MenusManager {
    override fun getMenus(): List<LoadedMenu> = registry.all().toList()

    override fun getMenu(id: String): LoadedMenu? = registry.find(id)
}
