package com.willfp.ecomenus.api

import com.willfp.ecomenus.api.menu.MenusManager
import org.bukkit.Bukkit

interface EcoMenusApi {
    /** Every menu. */
    val menus: MenusManager

    companion object {
        @JvmStatic
        fun get(): EcoMenusApi =
            Bukkit.getServicesManager().load(EcoMenusApi::class.java) ?: error("EcoMenus is not enabled")
    }
}
