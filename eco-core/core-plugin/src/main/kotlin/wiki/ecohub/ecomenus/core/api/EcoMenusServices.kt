package wiki.ecohub.ecomenus.core.api

import wiki.ecohub.ecomenus.api.EcoMenusApi
import wiki.ecohub.ecomenus.api.menu.MenusManager
import wiki.ecohub.ecomenus.api.navigation.MenuNavigationManager

/** The API, as registered with the services manager. */
class EcoMenusServices(
    override val menus: MenusManager,
    override val navigation: MenuNavigationManager
) : EcoMenusApi
