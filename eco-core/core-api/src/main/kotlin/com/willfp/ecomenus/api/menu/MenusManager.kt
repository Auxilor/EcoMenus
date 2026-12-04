package com.willfp.ecomenus.api.menu

interface MenusManager {
    /** Every menu, sorted by ID. */
    fun getMenus(): List<EcoMenu>

    fun getMenu(id: String): EcoMenu?
}
