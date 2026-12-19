package wiki.ecohub.ecomenus.api.menu

/** A slot's name and lore as configured, unformatted. */
data class MenuSlotText(
    /** Null to keep the item's own name. */
    val name: String?,

    /** Null to keep the item's own lore. */
    val lore: List<String>?
)
