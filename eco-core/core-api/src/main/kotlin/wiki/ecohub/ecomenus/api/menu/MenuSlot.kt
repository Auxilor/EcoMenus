package wiki.ecohub.ecomenus.api.menu

/** One configured slot of a menu. */
data class MenuSlot(
    /** Every position the slot fills. */
    val locations: List<MenuSlotLocation>,

    /** The page it shows on, or null for every page. */
    val page: Int?,

    /** The layer; higher layers render on top of lower ones in the same position. */
    val layer: Int,

    /** The item, as configured: an item lookup string, maybe with placeholders. */
    val item: String,

    /** The name and lore, as configured. */
    val text: MenuSlotText,

    /** If the slot shows, unclickable, to players who do not meet its conditions. */
    val showIfNotMet: Boolean
)
