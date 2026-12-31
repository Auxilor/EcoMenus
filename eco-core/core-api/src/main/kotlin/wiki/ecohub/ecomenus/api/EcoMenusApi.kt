package wiki.ecohub.ecomenus.api

import wiki.ecohub.ecomenus.api.menu.MenusManager
import wiki.ecohub.ecomenus.api.navigation.MenuNavigationManager
import org.bukkit.Bukkit

/** The EcoMenus API, registered with Bukkit's services manager while EcoMenus is enabled. */
interface EcoMenusApi {
    /** Every menu. */
    val menus: MenusManager

    /**
     * Opening menus: `/ecomenus open`, `/ecomenus forceopen`, each menu's command and the `open_menu` and
     * `reset_previous_menu` effects.
     */
    val navigation: MenuNavigationManager

    /** Looks up the registered API. */
    companion object {
        /**
         * Gets the API from Bukkit's services manager.
         *
         * @return The API.
         * @throws IllegalStateException When EcoMenus is not enabled.
         */
        @JvmStatic
        fun get(): EcoMenusApi =
            Bukkit.getServicesManager().load(EcoMenusApi::class.java) ?: error("EcoMenus is not enabled")
    }
}
