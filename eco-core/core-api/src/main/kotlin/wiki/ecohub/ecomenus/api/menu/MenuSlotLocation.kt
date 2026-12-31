package wiki.ecohub.ecomenus.api.menu

/** A slot position, both from 1. */
data class MenuSlotLocation(
    /** The row, from 1. */
    val row: Int,

    /** The column, from 1. */
    val column: Int
)
