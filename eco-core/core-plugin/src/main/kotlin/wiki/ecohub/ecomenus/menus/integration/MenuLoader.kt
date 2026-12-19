package wiki.ecohub.ecomenus.menus.integration

import wiki.ecohub.ecomenus.api.menu.MenuPage
import wiki.ecohub.ecomenus.api.menu.MenuPageArrows
import wiki.ecohub.ecomenus.api.menu.MenuRefresh
import wiki.ecohub.ecomenus.api.menu.MenuSlot
import wiki.ecohub.ecomenus.api.menu.MenuSlotLocation
import wiki.ecohub.ecomenus.api.menu.MenuSlotText
import wiki.ecohub.ecomenus.core.error.LoadContext
import wiki.ecohub.ecomenus.core.registry.ConfigLoader
import wiki.ecohub.ecomenus.menus.model.MenuLayout
import wiki.ecohub.ecomenus.menus.model.MenuSettings
import wiki.ecohub.ecomenus.menus.model.isBelowOneTick
import wiki.ecohub.ecomenus.menus.service.LoadedMenu
import wiki.ecohub.ecomenus.menus.service.MenuAccess
import wiki.ecohub.ecomenus.menus.service.MenuEffects
import wiki.ecohub.ecomenus.menus.service.MenuNavigationService
import wiki.ecohub.ecomenus.menus.ui.MenuGui
import wiki.ecohub.config.Config
import wiki.ecohub.modules.menus.helper.getGUIRows
import wiki.ecohub.modules.menus.helper.getSlotLocations
import wiki.ecohub.modules.menus.menu.MenuLayer
import wiki.ecohub.rules.chain.NormalExecutorFactory
import wiki.ecohub.rules.condition.Conditions
import wiki.ecohub.rules.effect.Effects

class MenuLoader(
    private val navigation: MenuNavigationService
) : ConfigLoader<LoadedMenu> {
    override fun load(id: String, config: Config, context: LoadContext): LoadedMenu {
        lateinit var loaded: LoadedMenu

        val gui = MenuGui.build(config, context) { player, _ ->
            navigation.handleClose(player, loaded)
        }

        loaded = LoadedMenu(
            id = id,
            gui = gui,
            access = MenuAccess(
                conditions = Conditions.compile(
                    config.getSubsections("conditions"),
                    context.violationContext.with("conditions")
                ),
                cannotOpenMessages = config.getFormattedStrings("cannot-open-messages")
            ),
            effects = MenuEffects(
                open = Effects.compileChain(
                    config.getSubsections("open-effects"),
                    NormalExecutorFactory.create(),
                    context.violationContext.with("open effects")
                ),
                close = Effects.compileChain(
                    config.getSubsections("close-effects"),
                    NormalExecutorFactory.create(),
                    context.violationContext.with("close effects")
                )
            ),
            settings = MenuSettings(
                command = config.getStringOrNull("command"),
                refresh = refresh(config, context),
                layout = layout(config)
            )
        )

        return loaded
    }

    private fun refresh(config: Config, context: LoadContext): MenuRefresh {
        val refresh = MenuRefresh(config.getBool("refresh.enabled"), config.getInt("refresh.interval"))

        if (refresh.isBelowOneTick) {
            context.violation(
                param = "refresh.interval",
                message = "Refresh interval must be at least 1, refreshing every tick!"
            )
        }

        return refresh
    }

    private fun layout(config: Config) = MenuLayout(
        title = config.getFormattedString("title"),
        rows = config.getGUIRows(),
        pageArrows = MenuPageArrows(
            forwards = config.getBool("forwards-arrow.enabled"),
            backwards = config.getBool("backwards-arrow.enabled")
        ),
        pages = config.getSubsections("pages").map { page ->
            MenuPage(
                page = page.getInt("page"),
                maskItems = page.getStrings("mask.items"),
                maskPattern = page.getStrings("mask.pattern")
            )
        },
        slots = config.getSubsections("slots").map { slot(it) }
    )

    private fun slot(config: Config) = MenuSlot(
        locations = config.getSlotLocations().map { MenuSlotLocation(row = it.row, column = it.column) },
        page = config.getIntOrNull("location.page"),
        layer = config["location.layer"] as? Int ?: MenuLayer.MIDDLE,
        item = config.getString("item"),
        text = MenuSlotText(
            name = config.getStringOrNull("name"),
            lore = config.getStringsOrNull("lore")
        ),
        showIfNotMet = config.getBool("show-if-not-met")
    )
}
