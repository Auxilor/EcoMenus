package wiki.ecohub.ecomenus.effectssystem

import wiki.ecohub.config.ArgType
import wiki.ecohub.config.Config
import wiki.ecohub.config.arguments
import wiki.ecohub.core.plugin.EcoPlugin
import wiki.ecohub.core.registry.NoCompileData
import wiki.ecohub.ecomenus.menus.service.MenuNavigationService
import wiki.ecohub.ecomenus.menus.service.MenuService
import wiki.ecohub.game.entity.runOwned
import wiki.ecohub.modules.menus.helper.openMenu
import wiki.ecohub.rules.effect.Effect
import wiki.ecohub.rules.trigger.TriggerData
import wiki.ecohub.rules.trigger.TriggerParameter

class EffectOpenMenu(
    private val plugin: EcoPlugin,
    private val menus: MenuService,
    private val navigation: MenuNavigationService
) : Effect<NoCompileData>("open_menu") {
    override val description = "Opens a menu for the player."

    override val categories = setOf("meta")

    override val parameters = setOf(
        TriggerParameter.PLAYER
    )

    override val arguments = arguments {
        require(
            name = "menu",
            message = "You must specify the menu ID!",
            description = "The ID of the menu to open for the player.",
            type = ArgType.STRING,
            example = "shop"
        )
    }

    override fun onTrigger(config: Config, data: TriggerData, compileData: NoCompileData): Boolean {
        val player = data.player ?: return false

        val menu = menus.getMenu(config.getString("menu"))

        if (menu != null) {
            player.runOwned(plugin) {
                navigation.forceOpen(player, menu, player.openMenu)
            }
        }

        return menu != null
    }
}
