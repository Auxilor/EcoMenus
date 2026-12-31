package wiki.ecohub.ecomenus.menus.ui

import wiki.ecohub.ecomenus.core.lifecycle.Tickable
import org.bukkit.Bukkit
import wiki.ecohub.core.plugin.EcoPlugin
import wiki.ecohub.game.entity.runOwned
import wiki.ecohub.modules.menus.menu.Menu
import wiki.ecohub.modules.menus.helper.openMenu

/** Renders one menu again for every player viewing it. */
class MenuRefresh(
    private val plugin: EcoPlugin,
    private val menu: Menu,
    override val tickInterval: Long
) : Tickable {
    override fun tick() {
        for (player in Bukkit.getOnlinePlayers()) {
            player.runOwned(plugin) {
                if (player.isOnline && player.openMenu == menu) {
                    menu.refresh(player)
                }
            }
        }
    }
}
