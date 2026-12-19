package wiki.ecohub.ecomenus

import wiki.ecohub.ecomenus.api.EcoMenusApi
import wiki.ecohub.ecomenus.api.menu.MenuPage
import wiki.ecohub.ecomenus.api.menu.MenuPageArrows
import wiki.ecohub.ecomenus.api.menu.MenuRefresh
import wiki.ecohub.ecomenus.api.navigation.MenuNavigationManager
import wiki.ecohub.ecomenus.core.api.EcoMenusServices
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import org.bukkit.Bukkit
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class MenuServiceTest {
    private val shop = menu("shop", command = "shop")
    private val help = menu("help")
    private val menus = menuServiceOf(shop, help)

    @Test
    fun `menus are sorted by id`() {
        assertEquals(listOf("help", "shop"), menus.getMenus().map { it.id })
    }

    @Test
    fun `menus are found by id`() {
        assertSame(shop, menus.getMenu("shop"))
        assertNull(menus.getMenu("missing"))
    }

    @Test
    fun `menu keeps its command`() {
        assertEquals("shop", menus.getMenu("shop")?.command)
        assertNull(menus.getMenu("help")?.command)
    }

    @Test
    fun `menu exposes its config`() {
        assertEquals("Shop", shop.title)
        assertEquals(6, shop.rows)
        assertEquals(listOf("no"), shop.cannotOpenMessages)
        assertEquals(MenuRefresh(enabled = true, interval = 20), shop.refresh)
        assertEquals(MenuPageArrows(forwards = true, backwards = false), shop.pageArrows)
        assertEquals(
            listOf(MenuPage(page = 1, maskItems = listOf("glass"), maskPattern = listOf("111111111"))),
            shop.pages
        )
        assertEquals(listOf(closeSlot), shop.slots)
    }

    @Test
    fun `slot values are kept`() {
        val slot = shop.slots.single()

        assertEquals(6, slot.locations.single().row)
        assertEquals(5, slot.locations.single().column)
        assertEquals(1, slot.page)
        assertEquals(2, slot.layer)
        assertEquals("barrier", slot.item)
        assertEquals("&cClose", slot.text.name)
        assertNull(slot.text.lore)
        assertEquals(false, slot.showIfNotMet)
    }

    @Test
    fun `api exposes every manager`() {
        val navigation = mockk<MenuNavigationManager>()
        val api = EcoMenusServices(menus, navigation)

        assertSame(menus, api.menus)
        assertSame(navigation, api.navigation)
    }

    @Test
    fun `api is found via services`() {
        val api = EcoMenusServices(menus, mockk())
        mockkStatic(Bukkit::class)
        try {
            every { Bukkit.getServicesManager().load(EcoMenusApi::class.java) } returns api
            assertSame(api, EcoMenusApi.get())

            every { Bukkit.getServicesManager().load(EcoMenusApi::class.java) } returns null
            assertThrows(IllegalStateException::class.java) { EcoMenusApi.get() }
        } finally {
            unmockkStatic(Bukkit::class)
        }
    }
}
