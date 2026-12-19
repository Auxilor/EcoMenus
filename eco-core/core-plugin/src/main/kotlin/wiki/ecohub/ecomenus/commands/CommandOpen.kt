package wiki.ecohub.ecomenus.commands

import wiki.ecohub.ecomenus.menus.service.MenuNavigationService
import wiki.ecohub.ecomenus.menus.service.MenuService
import org.bukkit.command.CommandSender
import wiki.ecohub.core.command.CommandBuilder
import wiki.ecohub.game.entity.player.PlayerUtils
import wiki.ecohub.game.entity.runOwned
import wiki.ecohub.ui.text.StringUtils

internal fun CommandBuilder<CommandSender>.openCommand(
    menus: MenuService,
    navigation: MenuNavigationService
) = subcommand(
    name = "open",
    permission = "ecomenus.command.open"
) {
    executes {
        val (menu, player) = menuAndPlayer(menus)

        player.runOwned(plugin) {
            sender.sendMessage(
                plugin.langYml.getMessage(
                    if (navigation.open(player, menu)) "opened" else "could-not-open",
                    StringUtils.FormatOption.WITHOUT_PLACEHOLDERS
                )
                    .replace(oldValue = "%player%", newValue = PlayerUtils.getSavedDisplayName(player))
                    .replace(oldValue = "%menu%", newValue = menu.id)
            )
        }
    }

    completes {
        menuAndPlayerCompletions(menus)
    }
}
