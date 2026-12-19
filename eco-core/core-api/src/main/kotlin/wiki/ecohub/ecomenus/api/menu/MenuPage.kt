package wiki.ecohub.ecomenus.api.menu

/** One page of a menu. */
data class MenuPage(
    /** The page number, from 1. */
    val page: Int,

    /** Item lookup strings for the mask, numbered from 1 in [maskPattern]. */
    val maskItems: List<String>,

    /** One string per row, nine characters each. */
    val maskPattern: List<String>
)
