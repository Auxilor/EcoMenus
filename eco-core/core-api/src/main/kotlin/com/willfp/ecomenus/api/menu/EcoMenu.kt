package com.willfp.ecomenus.api.menu

interface EcoMenu {
    val id: String

    /** The command that opens this menu, or null when it has none. */
    val command: String?

    /** The title, formatted, with `%page%` and `%max_page%` left in. */
    val title: String

    /** The number of rows, from `rows` or the longest mask pattern. */
    val rows: Int

    /** The messages sent to a player who does not meet the conditions, formatted. */
    val cannotOpenMessages: List<String>

    val refresh: MenuRefresh

    val pageArrows: MenuPageArrows

    /** Every page, in config order. */
    val pages: List<MenuPage>

    /** Every slot, in config order. */
    val slots: List<MenuSlot>
}
