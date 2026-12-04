package com.willfp.ecomenus.menus.integration

import com.willfp.ecomenus.core.error.LoadContext
import com.willfp.ecomenus.core.registry.ConfigLoader
import com.willfp.ecomenus.menus.model.RefreshSettings
import com.willfp.ecomenus.menus.service.LoadedMenu
import com.willfp.ecomenus.menus.service.MenuAccess
import com.willfp.ecomenus.menus.service.MenuNavigationService
import com.willfp.ecomenus.menus.ui.MenuGui
import wiki.ecohub.config.Config
import wiki.ecohub.rules.chain.NormalExecutorFactory
import wiki.ecohub.rules.condition.Conditions
import wiki.ecohub.rules.effect.Effects

class MenuLoader(
    private val navigation: MenuNavigationService
) : ConfigLoader<LoadedMenu> {
    override fun load(id: String, config: Config, context: LoadContext): LoadedMenu {
        val closeEffects = Effects.compileChain(
            config.getSubsections("close-effects"),
            NormalExecutorFactory.create(),
            context.violationContext.with("close effects")
        )

        return LoadedMenu(
            id = id,
            command = config.getStringOrNull("command"),
            gui = MenuGui.build(config, context) { player, menu ->
                navigation.handleClose(player, menu, closeEffects)
            },
            access = MenuAccess(
                conditions = Conditions.compile(
                    config.getSubsections("conditions"),
                    context.violationContext.with("conditions")
                ),
                cannotOpenMessages = config.getFormattedStrings("cannot-open-messages")
            ),
            openEffects = Effects.compileChain(
                config.getSubsections("open-effects"),
                NormalExecutorFactory.create(),
                context.violationContext.with("open effects")
            ),
            refresh = refreshSettings(config, context)
        )
    }

    private fun refreshSettings(config: Config, context: LoadContext): RefreshSettings {
        val settings = RefreshSettings(config.getBool("refresh.enabled"), config.getInt("refresh.interval"))

        if (settings.isBelowOneTick) {
            context.violation(
                param = "refresh.interval",
                message = "Refresh interval must be at least 1, refreshing every tick!"
            )
        }

        return settings
    }
}
