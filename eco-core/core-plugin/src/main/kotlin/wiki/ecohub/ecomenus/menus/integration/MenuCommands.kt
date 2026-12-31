package wiki.ecohub.ecomenus.menus.integration

import wiki.ecohub.ecomenus.menus.service.LoadedMenu
import wiki.ecohub.ecomenus.menus.service.MenuNavigationService
import wiki.ecohub.core.command.EcoCommand
import wiki.ecohub.core.command.playerCommand
import wiki.ecohub.core.plugin.EcoPlugin
import java.util.concurrent.CopyOnWriteArrayList

/** Registers the command set in each menu's `command`. */
class MenuCommands(
    private val plugin: EcoPlugin,
    private val navigation: MenuNavigationService
) {
    private val commands = CopyOnWriteArrayList<EcoCommand>()

    fun register(menus: Collection<LoadedMenu>) {
        for (menu in menus) {
            val name = menu.command ?: continue

            commands += plugin.playerCommand(name = name, permission = "ecomenus.menus.${menu.id}.command") {
                executes {
                    navigation.open(sender, menu)
                }
            }.apply { register() }
        }
    }

    fun unregisterAll() {
        commands.forEach { it.unregister() }
        commands.clear()
    }
}
