package com.willfp.ecomenus.api.menu

/** If a menu renders again for the players viewing it, and how often. */
data class MenuRefresh(
    val enabled: Boolean,

    /** In ticks, as configured. */
    val interval: Int
)
