package wiki.ecohub.ecomenus.menus.ui

import wiki.ecohub.ecomenus.core.lifecycle.LifecycleManager
import wiki.ecohub.ecomenus.menus.model.ticks
import wiki.ecohub.ecomenus.menus.service.LoadedMenu
import wiki.ecohub.core.plugin.EcoPlugin

/** Owns the refresh task of every menu with refresh on; menus change on reload, so the tasks do too. */
class MenuRefreshes(
    private val plugin: EcoPlugin
) {
    private var lifecycle = LifecycleManager(plugin, emptyList())

    fun start(menus: Collection<LoadedMenu>) {
        lifecycle = LifecycleManager(
            plugin,
            menus.filter { it.refresh.enabled }.map { MenuRefresh(plugin, it.gui, it.refresh.ticks) }
        )
        lifecycle.start()
    }

    fun stop() {
        lifecycle.stop()
    }
}
