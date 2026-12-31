package wiki.ecohub.ecomenus.commands

import wiki.ecohub.ecomenus.menus.service.LoadedMenu
import wiki.ecohub.ecomenus.menus.service.MenuService
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import wiki.ecohub.core.command.CommandContext

/**
 * The menu named by argument 0, then the online player named by argument 1.
 */
internal fun CommandContext<*>.menuAndPlayer(menus: MenuService): Pair<LoadedMenu, Player> {
    val menu = args.getOrNull(0)?.let { menus.getMenu(it) } ?: fail("invalid-menu")
    val player = argument(1, "invalid-player", "invalid-player") { Bukkit.getPlayer(it) }

    return menu to player
}

internal fun CommandContext<*>.menuAndPlayerCompletions(menus: MenuService): List<String> = when (args.size) {
    1 -> menus.getMenus().map { it.id }
    2 -> playerNames()
    else -> emptyList()
}
