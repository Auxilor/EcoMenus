package wiki.ecohub.ecomenus

import org.bukkit.plugin.ServicePriority
import wiki.ecohub.config.category.NativeConfigCategory
import wiki.ecohub.core.command.EcoCommand
import wiki.ecohub.core.plugin.EcoPlugin
import wiki.ecohub.ecomenus.api.EcoMenusApi
import wiki.ecohub.ecomenus.commands.ecoMenusCommand
import wiki.ecohub.ecomenus.core.api.EcoMenusServices
import wiki.ecohub.ecomenus.core.error.LoadReport
import wiki.ecohub.ecomenus.core.event.BukkitEventDispatcher
import wiki.ecohub.ecomenus.core.registry.CategoryOptions
import wiki.ecohub.ecomenus.core.registry.ConfigDrivenRegistry
import wiki.ecohub.ecomenus.effectssystem.EffectsSystemRegistrations
import wiki.ecohub.ecomenus.menus.integration.MenuCommands
import wiki.ecohub.ecomenus.menus.integration.MenuLoader
import wiki.ecohub.ecomenus.menus.service.LoadedMenu
import wiki.ecohub.ecomenus.menus.service.MenuNavigationApiService
import wiki.ecohub.ecomenus.menus.service.MenuNavigationService
import wiki.ecohub.ecomenus.menus.service.MenuService
import wiki.ecohub.ecomenus.menus.ui.MenuRefreshes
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
        EffectsSystemRegistrations(this, menus, navigation).register()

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
