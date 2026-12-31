package wiki.ecohub.ecomenus

import wiki.ecohub.ecomenus.menus.service.MenuNavigationApiService
import wiki.ecohub.ecomenus.menus.service.MenuNavigationService
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import io.mockk.verify
import org.bukkit.entity.Player
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import wiki.ecohub.modules.menus.helper.openMenu

class MenuNavigationApiServiceTest {
    private val player = mockk<Player>(relaxed = true)
    private val shop = menu("shop")
    private val locked = menu("locked", conditionsMet = false)
    private val stranger = menu("stranger")
    private val navigation = mockk<MenuNavigationService>(relaxed = true)
    private val api = MenuNavigationApiService(menuServiceOf(shop, locked), navigation)

    @BeforeEach
    fun openMenus() {
        mockkStatic("wiki.ecohub.modules.menus.helper.PlayerMenusKt")
        every { player.openMenu } returns shop.gui
    }

    @AfterEach
    fun release() {
        unmockkStatic("wiki.ecohub.modules.menus.helper.PlayerMenusKt")
    }

    @Test
    fun `can open checks conditions`() {
        assertTrue(api.canOpen(player, shop))
        assertFalse(api.canOpen(player, locked))
        assertFalse(api.canOpen(player, stranger))
    }

    @Test
    fun `opens resolve loaded menus`() {
        every { navigation.open(player, shop) } returns true
        every { navigation.forceOpen(player, shop) } returns true
        every { navigation.forceOpen(player, shop, shop.gui) } returns true

        assertTrue(api.open(player, shop))
        assertTrue(api.forceOpen(player, shop))
        assertTrue(api.openOver(player, shop))
    }

    @Test
    fun `unknown menus do not open`() {
        assertFalse(api.open(player, stranger))
        assertFalse(api.forceOpen(player, stranger))
        assertFalse(api.openOver(player, stranger))
    }

    @Test
    fun `open menu is found by gui`() {
        assertSame(shop, api.getOpenMenu(player))

        every { player.openMenu } returns null
        assertNull(api.getOpenMenu(player))
    }

    @Test
    fun `reset goes to navigation`() {
        api.resetPreviousMenus(player)

        verify { navigation.resetPreviousMenus(player) }
    }
}
