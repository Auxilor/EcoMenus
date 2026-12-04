package com.willfp.ecomenus.core.api

import com.willfp.ecomenus.api.EcoMenusApi
import com.willfp.ecomenus.api.menu.MenusManager
import com.willfp.ecomenus.api.navigation.MenuNavigationManager

/** The API, as registered with the services manager. */
class EcoMenusServices(
    override val menus: MenusManager,
    override val navigation: MenuNavigationManager
) : EcoMenusApi
