package wiki.ecohub.ecomenus.menus.service

import wiki.ecohub.ecomenus.api.menu.EcoMenu
import wiki.ecohub.ecomenus.api.menu.MenuPage
import wiki.ecohub.ecomenus.api.menu.MenuPageArrows
import wiki.ecohub.ecomenus.api.menu.MenuRefresh
import wiki.ecohub.ecomenus.api.menu.MenuSlot
import wiki.ecohub.ecomenus.menus.model.MenuSettings
import wiki.ecohub.modules.menus.menu.Menu

/** One menu from the menus folder, ready to open. */
class LoadedMenu(
    override val id: String,
    val gui: Menu,
    val access: MenuAccess,
    val effects: MenuEffects,
    val settings: MenuSettings
) : EcoMenu {
    override val command: String?
        get() = settings.command

    override val title: String
        get() = settings.layout.title

    override val rows: Int
        get() = settings.layout.rows

    override val cannotOpenMessages: List<String>
        get() = access.cannotOpenMessages

    override val refresh: MenuRefresh
        get() = settings.refresh

    override val pageArrows: MenuPageArrows
        get() = settings.layout.pageArrows

    override val pages: List<MenuPage>
        get() = settings.layout.pages

    override val slots: List<MenuSlot>
        get() = settings.layout.slots
}
