package com.willfp.ecomenus.menus.model

import com.willfp.ecomenus.api.menu.MenuPage
import com.willfp.ecomenus.api.menu.MenuPageArrows
import com.willfp.ecomenus.api.menu.MenuSlot

/** What a menu shows, as configured. */
data class MenuLayout(
    val title: String,
    val rows: Int,
    val pageArrows: MenuPageArrows,
    val pages: List<MenuPage>,
    val slots: List<MenuSlot>
)
