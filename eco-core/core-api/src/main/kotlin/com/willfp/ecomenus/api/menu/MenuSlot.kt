package com.willfp.ecomenus.api.menu

/** One configured slot of a menu. */
data class MenuSlot(
    val locations: List<MenuSlotLocation>,

    /** The page it shows on, or null for every page. */
    val page: Int?,

    val layer: Int,

    /** The item, as configured: an item lookup string, maybe with placeholders. */
    val item: String,

    val text: MenuSlotText,

    /** If the slot shows, unclickable, to players who do not meet its conditions. */
    val showIfNotMet: Boolean
)
