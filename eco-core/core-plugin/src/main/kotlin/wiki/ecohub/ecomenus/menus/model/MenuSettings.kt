package wiki.ecohub.ecomenus.menus.model

import wiki.ecohub.ecomenus.api.menu.MenuRefresh

/** A menu's configured values. */
data class MenuSettings(
    val command: String?,
    val refresh: MenuRefresh,
    val layout: MenuLayout
)
