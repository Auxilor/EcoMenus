package com.willfp.ecomenus

import com.willfp.ecomenus.core.registry.ConfigDrivenRegistry
import com.willfp.ecomenus.menus.model.RefreshSettings
import com.willfp.ecomenus.menus.service.LoadedMenu
import com.willfp.ecomenus.menus.service.MenuAccess
import com.willfp.ecomenus.menus.service.MenuService
import io.mockk.every
import io.mockk.mockk
import io.mockk.slot

fun menu(
    id: String = "shop",
    command: String? = null,
    conditionsMet: Boolean = true
): LoadedMenu = LoadedMenu(
    id = id,
    command = command,
    gui = mockk(relaxed = true),
    access = mockk<MenuAccess> {
        every { allows(any()) } returns conditionsMet
        every { cannotOpenMessages } returns listOf("no")
    },
    openEffects = null,
    refresh = RefreshSettings(enabled = false, interval = 20)
)

/** A registry mock holding [menus], found by ID. */
fun registryOf(vararg menus: LoadedMenu): ConfigDrivenRegistry<LoadedMenu> = mockk {
    val id = slot<String>()
    every { all() } returns menus.sortedBy { it.id }
    every { find(capture(id)) } answers { menus.firstOrNull { menu -> menu.id == id.captured } }
}

fun menuServiceOf(vararg menus: LoadedMenu): MenuService = MenuService(registryOf(*menus))
