package com.willfp.ecomenus

import com.willfp.ecomenus.menus.service.MenuNavigationService
import io.mockk.mockk
import io.mockk.verify
import org.bukkit.entity.Player
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class MenuNavigationServiceTest {
    private val player = mockk<Player>(relaxed = true)
    private val navigation = MenuNavigationService(mockk())

    @Test
    fun `open needs the conditions`() {
        val locked = menu(conditionsMet = false)

        assertFalse(navigation.open(player, locked))

        verify { player.sendMessage("no") }
        verify(exactly = 0) { locked.gui.open(player) }
    }

    @Test
    fun `open shows the menu`() {
        val shop = menu()

        assertTrue(navigation.open(player, shop))

        verify { shop.gui.open(player) }
        verify(exactly = 0) { player.sendMessage(any<String>()) }
    }

    @Test
    fun `force open skips conditions`() {
        val locked = menu(conditionsMet = false)

        navigation.forceOpen(player, locked)

        verify { locked.gui.open(player) }
        verify(exactly = 0) { player.sendMessage(any<String>()) }
    }
}
