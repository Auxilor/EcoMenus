package com.willfp.ecomenus.commands

import com.willfp.ecomenus.menus.service.MenuNavigationService
import com.willfp.ecomenus.menus.service.MenuService
import wiki.ecohub.core.command.command
import wiki.ecohub.core.command.reloadSubcommand
import wiki.ecohub.core.plugin.EcoPlugin

internal fun EcoPlugin.ecoMenusCommand(
    menus: MenuService,
    navigation: MenuNavigationService
) = command(name = "ecomenus", permission = "ecomenus.command.ecomenus") {
    reloadSubcommand(
        "ecomenus.command.reload",
        "count" to { menus.getMenus().size }
    )
    openCommand(menus, navigation)
    forceOpenCommand(menus, navigation)
}
