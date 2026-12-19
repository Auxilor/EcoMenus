package wiki.ecohub.ecomenus.menus.model

import wiki.ecohub.ecomenus.api.menu.MenuRefresh

/** True when refresh is on with an interval below one tick. */
val MenuRefresh.isBelowOneTick: Boolean
    get() = enabled && interval <= 0

/** The interval the scheduler uses: at least one tick. */
val MenuRefresh.ticks: Long
    get() = interval.toLong().coerceAtLeast(1)
