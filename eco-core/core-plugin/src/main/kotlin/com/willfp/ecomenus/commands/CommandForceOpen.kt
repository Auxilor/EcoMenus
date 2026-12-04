package com.willfp.ecomenus.commands

import com.willfp.ecomenus.menus.service.MenuNavigationService
import com.willfp.ecomenus.menus.service.MenuService
import org.bukkit.command.CommandSender
import wiki.ecohub.core.command.CommandBuilder
import wiki.ecohub.game.entity.player.PlayerUtils
import wiki.ecohub.game.entity.runOwned

internal fun CommandBuilder<CommandSender>.forceOpenCommand(
    menus: MenuService,
    navigation: MenuNavigationService
) = subcommand(
    name = "forceopen",
    permission = "ecomenus.command.forceopen"
) {
    executes {
        val (menu, player) = menuAndPlayer(menus)

        player.runOwned(plugin) {
            if (navigation.forceOpen(player, menu)) {
                reply("opened", "player" to PlayerUtils.getSavedDisplayName(player), "menu" to menu.id)
            }
        }
    }

    completes {
        menuAndPlayerCompletions(menus)
    }
}
