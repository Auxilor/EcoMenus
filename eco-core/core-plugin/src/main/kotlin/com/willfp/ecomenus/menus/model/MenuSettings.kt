package com.willfp.ecomenus.menus.model

import com.willfp.ecomenus.api.menu.MenuRefresh

/** A menu's configured values. */
data class MenuSettings(
    val command: String?,
    val refresh: MenuRefresh,
    val layout: MenuLayout
)
