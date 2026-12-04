package com.willfp.ecomenus.api

import com.willfp.ecomenus.api.menu.MenusManager
import com.willfp.ecomenus.api.navigation.MenuNavigationManager
import org.bukkit.Bukkit

interface EcoMenusApi {
    /** Every menu. */
    val menus: MenusManager

    /**
     * Opening menus: `/ecomenus open`, `/ecomenus forceopen`, each menu's command and the `open_menu` and
     * `reset_previous_menu` effects.
     */
    val navigation: MenuNavigationManager

    companion object {
        @JvmStatic
        fun get(): EcoMenusApi =
            Bukkit.getServicesManager().load(EcoMenusApi::class.java) ?: error("EcoMenus is not enabled")
    }
}
