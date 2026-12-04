package com.willfp.ecomenus

import com.willfp.ecomenus.core.api.EcoMenusServices
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertSame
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
    fun `api exposes the menus`() {
        assertSame(menus, EcoMenusServices(menus).menus)
    }
}
