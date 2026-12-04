package com.willfp.ecomenus.core.api

import com.willfp.ecomenus.api.EcoMenusApi
import com.willfp.ecomenus.api.menu.MenusManager

/** The API, as registered with the services manager. */
class EcoMenusServices(
    override val menus: MenusManager
) : EcoMenusApi
