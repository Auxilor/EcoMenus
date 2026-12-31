package wiki.ecohub.ecomenus

import wiki.ecohub.ecomenus.api.menu.MenuPage
import wiki.ecohub.ecomenus.api.menu.MenuPageArrows
import wiki.ecohub.ecomenus.api.menu.MenuRefresh
import wiki.ecohub.ecomenus.api.menu.MenuSlot
import wiki.ecohub.ecomenus.api.menu.MenuSlotLocation
import wiki.ecohub.ecomenus.api.menu.MenuSlotText
import wiki.ecohub.ecomenus.core.event.EventDispatcher
import wiki.ecohub.ecomenus.core.registry.ConfigDrivenRegistry
import wiki.ecohub.ecomenus.menus.model.MenuLayout
import wiki.ecohub.ecomenus.menus.model.MenuSettings
import wiki.ecohub.ecomenus.menus.service.LoadedMenu
import wiki.ecohub.ecomenus.menus.service.MenuAccess
import wiki.ecohub.ecomenus.menus.service.MenuService
import io.mockk.every
import io.mockk.mockk
import io.mockk.slot
import org.bukkit.event.Cancellable
import org.bukkit.event.Event
import java.util.concurrent.CopyOnWriteArrayList

val closeSlot = MenuSlot(
    locations = listOf(MenuSlotLocation(row = 6, column = 5)),
    page = 1,
    layer = 2,
    item = "barrier",
    text = MenuSlotText(name = "&cClose", lore = null),
    showIfNotMet = false
)

fun menu(
    id: String = "shop",
    command: String? = null,
    conditionsMet: Boolean = true
): LoadedMenu = LoadedMenu(
    id = id,
    gui = mockk(relaxed = true),
    access = mockk<MenuAccess> {
        every { allows(any()) } returns conditionsMet
        every { cannotOpenMessages } returns listOf("no")
    },
    effects = mockk(relaxed = true),
    settings = MenuSettings(
        command = command,
        refresh = MenuRefresh(enabled = true, interval = 20),
        layout = MenuLayout(
            title = "Shop",
            rows = 6,
            pageArrows = MenuPageArrows(forwards = true, backwards = false),
            pages = listOf(MenuPage(page = 1, maskItems = listOf("glass"), maskPattern = listOf("111111111"))),
            slots = listOf(closeSlot)
        )
    )
)

/** A registry mock holding [menus], found by ID. */
fun registryOf(vararg menus: LoadedMenu): ConfigDrivenRegistry<LoadedMenu> = mockk {
    val id = slot<String>()
    every { all() } returns menus.sortedBy { it.id }
    every { find(capture(id)) } answers { menus.firstOrNull { menu -> menu.id == id.captured } }
}

fun menuServiceOf(vararg menus: LoadedMenu): MenuService = MenuService(registryOf(*menus))

/** Records every event and cancels those [cancel] picks. */
class RecordingEvents(private val cancel: (Event) -> Boolean = { false }) : EventDispatcher {
    val fired = CopyOnWriteArrayList<Event>()

    override fun dispatch(event: Event): Boolean {
        fired += event

        if (cancel(event) && event is Cancellable) {
            event.isCancelled = true
        }

        return event !is Cancellable || !event.isCancelled
    }
}
