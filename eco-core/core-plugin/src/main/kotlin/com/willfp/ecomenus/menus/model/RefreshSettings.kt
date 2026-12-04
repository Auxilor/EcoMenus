package com.willfp.ecomenus.menus.model

/** How often a menu renders again for the players viewing it. */
data class RefreshSettings(
    val enabled: Boolean,

    /** In ticks, as configured. */
    val interval: Int
) {
    /** True when refresh is on with an interval below one tick. */
    val isBelowOneTick: Boolean
        get() = enabled && interval <= 0

    /** The interval the scheduler uses: at least one tick. */
    val ticks: Long
        get() = interval.toLong().coerceAtLeast(1)
}
