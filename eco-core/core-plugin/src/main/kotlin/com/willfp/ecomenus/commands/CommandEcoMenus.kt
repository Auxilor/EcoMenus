package com.willfp.ecomenus.commands

import com.willfp.ecomenus.EcoMenusPlugin
import com.willfp.ecomenus.menus.EcoMenus
import wiki.ecohub.core.command.command
import wiki.ecohub.core.command.reloadSubcommand

internal fun EcoMenusPlugin.ecoMenusCommand() = command(name = "ecomenus", permission = "ecomenus.command.ecomenus") {
    reloadSubcommand(
        "ecomenus.command.reload",
        "count" to { EcoMenus.values().size }
    )
    openCommand()
    forceOpenCommand()
}
