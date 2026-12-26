package wiki.ecohub.ecomenus.api.menu

/** Every loaded menu. */
interface MenusManager {
    /** Every menu, sorted by ID. */
    fun getMenus(): List<EcoMenu>

    /** The menu with [id], or null when there is none. */
    fun getMenu(id: String): EcoMenu?
}
