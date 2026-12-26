package wiki.ecohub.ecomenus.api.menu

/** If a menu renders again for the players viewing it, and how often. */
data class MenuRefresh(
    /** If the menu renders again while open. */
    val enabled: Boolean,

    /** In ticks, as configured. */
    val interval: Int
)
