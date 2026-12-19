package wiki.ecohub.ecomenus

import wiki.ecohub.ecomenus.api.event.PlayerMenuCloseEvent
import wiki.ecohub.ecomenus.api.event.PlayerMenuOpenEvent
import wiki.ecohub.ecomenus.menus.service.MenuNavigationService
import io.mockk.mockk
import io.mockk.verify
import org.bukkit.entity.Player
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class MenuNavigationServiceTest {
    private val player = mockk<Player>(relaxed = true)
    private val events = RecordingEvents()
    private val navigation = MenuNavigationService(mockk(), events)

    @Test
    fun `open needs the conditions`() {
        val locked = menu(conditionsMet = false)

        assertFalse(navigation.open(player, locked))

        verify { player.sendMessage("no") }
        verify(exactly = 0) { locked.gui.open(player) }
        assertTrue(events.fired.isEmpty())
    }

    @Test
    fun `open shows the menu`() {
        val shop = menu()

        assertTrue(navigation.open(player, shop))

        verify { shop.gui.open(player) }
        verify { shop.effects.runOpen(player) }
        verify(exactly = 0) { player.sendMessage(any<String>()) }
    }

    @Test
    fun `open fires an unforced event`() {
        val shop = menu()

        navigation.open(player, shop)

        val event = events.fired.single() as PlayerMenuOpenEvent
        assertSame(player, event.player)
        assertSame(shop, event.menu)
        assertFalse(event.isForced)
    }

    @Test
    fun `force open skips conditions`() {
        val locked = menu(conditionsMet = false)

        assertTrue(navigation.forceOpen(player, locked))

        verify { locked.gui.open(player) }
        assertTrue((events.fired.single() as PlayerMenuOpenEvent).isForced)
    }

    @Test
    fun `cancelled open stays closed`() {
        val cancelling = MenuNavigationService(mockk(), RecordingEvents { true })
        val shop = menu()

        assertFalse(cancelling.open(player, shop))
        assertFalse(cancelling.forceOpen(player, shop))

        verify(exactly = 0) { shop.gui.open(player) }
        verify(exactly = 0) { shop.effects.runOpen(player) }
    }

    @Test
    fun `close event names the menu`() {
        val shop = menu()
        val event = PlayerMenuCloseEvent(player, shop)

        assertSame(player, event.player)
        assertSame(shop, event.menu)
        assertSame(PlayerMenuCloseEvent.handlerList, event.handlers)
    }

    @Test
    fun `open event is cancellable`() {
        val event = PlayerMenuOpenEvent(player, menu(), isForced = false)

        event.isCancelled = true

        assertTrue(event.isCancelled)
        assertSame(PlayerMenuOpenEvent.handlerList, event.handlers)
    }
}
