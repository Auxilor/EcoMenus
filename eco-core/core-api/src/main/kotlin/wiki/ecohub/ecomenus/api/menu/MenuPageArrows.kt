package wiki.ecohub.ecomenus.api.menu

/** Which page arrows a menu shows. */
data class MenuPageArrows(
    /** If the forwards arrow shows. */
    val forwards: Boolean,

    /** If the backwards arrow shows. */
    val backwards: Boolean
)
