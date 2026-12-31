package wiki.ecohub.ecomenus

import wiki.ecohub.ecomenus.api.menu.MenuRefresh
import wiki.ecohub.ecomenus.menus.model.isBelowOneTick
import wiki.ecohub.ecomenus.menus.model.ticks
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RefreshTimingTest {
    @Test
    fun `zero interval is too fast`() {
        assertTrue(MenuRefresh(enabled = true, interval = 0).isBelowOneTick)
        assertTrue(MenuRefresh(enabled = true, interval = -5).isBelowOneTick)
    }

    @Test
    fun `off refresh is never too fast`() {
        assertFalse(MenuRefresh(enabled = false, interval = 0).isBelowOneTick)
        assertFalse(MenuRefresh(enabled = true, interval = 1).isBelowOneTick)
    }

    @Test
    fun `ticks are at least one`() {
        assertEquals(1L, MenuRefresh(enabled = true, interval = 0).ticks)
        assertEquals(1L, MenuRefresh(enabled = true, interval = -5).ticks)
        assertEquals(40L, MenuRefresh(enabled = true, interval = 40).ticks)
    }
}
