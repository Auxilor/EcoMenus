package com.willfp.ecomenus

import com.willfp.ecomenus.api.EcoMenusApi
import com.willfp.ecomenus.commands.ecoMenusCommand
import com.willfp.ecomenus.core.api.EcoMenusServices
import com.willfp.ecomenus.core.error.LoadReport
import com.willfp.ecomenus.core.event.BukkitEventDispatcher
import com.willfp.ecomenus.core.registry.CategoryOptions
import com.willfp.ecomenus.core.registry.ConfigDrivenRegistry
import com.willfp.ecomenus.libreforge.LibreforgeRegistrations
import com.willfp.ecomenus.menus.integration.MenuCommands
import com.willfp.ecomenus.menus.integration.MenuLoader
import com.willfp.ecomenus.menus.service.LoadedMenu
import com.willfp.ecomenus.menus.service.MenuNavigationApiService
import com.willfp.ecomenus.menus.service.MenuNavigationService
import com.willfp.ecomenus.menus.service.MenuService
import com.willfp.ecomenus.menus.ui.MenuRefreshes
import org.bukkit.plugin.ServicePriority
import wiki.ecohub.config.category.NativeConfigCategory
import wiki.ecohub.core.command.EcoCommand
import wiki.ecohub.core.plugin.EcoPlugin
import wiki.ecohub.provider.metrics.EcoMetricsChart

/** Composition root: wiring only. */
class EcoMenusPlugin : EcoPlugin() {
    private val report = LoadReport().apply { quiet = true }

    private val navigation = MenuNavigationService(this, BukkitEventDispatcher)

    private val menuRegistry = ConfigDrivenRegistry<LoadedMenu>(
        id = "menu",
        directory = "menus",
        displayName = "menus",
        loader = MenuLoader(navigation),
        report = report,
        options = CategoryOptions(onBeforeReload = ::disposeMenus)
    )
    private val menus = MenuService(menuRegistry)

    private val menuCommands = MenuCommands(this, navigation)
    private val refreshes = MenuRefreshes(this)

    override fun loadConfigCategories(): List<NativeConfigCategory> = listOf(
        menuRegistry
    )

    override fun handleEnable() {
        LibreforgeRegistrations(this, menus, navigation).register()

        server.servicesManager.register(
            EcoMenusApi::class.java,
            EcoMenusServices(menus, MenuNavigationApiService(menus, navigation)),
            this,
            ServicePriority.Normal
        )
    }

    override fun handleReload() {
        menuCommands.register(menus.getMenus())
        refreshes.start(menus.getMenus())

        if (!report.quiet) {
            logger.info(report.summary())
        }
        report.reset()
    }

    override fun handleAfterLoad() {
        report.quiet = false
    }

    override fun loadPluginCommands(): List<EcoCommand> = listOf(
        ecoMenusCommand(menus, navigation)
    )

    override fun getCustomCharts() = listOf(
        EcoMetricsChart.SingleLine("total_menus") { menus.getMenus().size }
    )

    private fun disposeMenus() {
        menuCommands.unregisterAll()
        refreshes.stop()
    }
}
