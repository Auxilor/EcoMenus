package wiki.ecohub.ecomenus.menus.model

import wiki.ecohub.ecomenus.api.menu.MenuPage
import wiki.ecohub.ecomenus.api.menu.MenuPageArrows
import wiki.ecohub.ecomenus.api.menu.MenuSlot

/** What a menu shows, as configured. */
data class MenuLayout(
    val title: String,
    val rows: Int,
    val pageArrows: MenuPageArrows,
    val pages: List<MenuPage>,
    val slots: List<MenuSlot>
)
