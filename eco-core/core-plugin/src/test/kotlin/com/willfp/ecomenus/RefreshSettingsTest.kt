package com.willfp.ecomenus

import com.willfp.ecomenus.menus.model.RefreshSettings
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RefreshSettingsTest {
    @Test
    fun `zero interval is too fast`() {
        assertTrue(RefreshSettings(enabled = true, interval = 0).isBelowOneTick)
        assertTrue(RefreshSettings(enabled = true, interval = -5).isBelowOneTick)
    }

    @Test
    fun `off refresh is never too fast`() {
        assertFalse(RefreshSettings(enabled = false, interval = 0).isBelowOneTick)
        assertFalse(RefreshSettings(enabled = true, interval = 1).isBelowOneTick)
    }

    @Test
    fun `ticks are at least one`() {
        assertEquals(1L, RefreshSettings(enabled = true, interval = 0).ticks)
        assertEquals(1L, RefreshSettings(enabled = true, interval = -5).ticks)
        assertEquals(40L, RefreshSettings(enabled = true, interval = 40).ticks)
    }
}
