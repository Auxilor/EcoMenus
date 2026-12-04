package com.willfp.ecomenus.libreforge

import wiki.ecohub.config.Config
import wiki.ecohub.core.plugin.EcoPlugin
import wiki.ecohub.core.registry.NoCompileData
import wiki.ecohub.game.entity.runOwned
import wiki.ecohub.modules.menus.menu.clearPreviousMenus
import wiki.ecohub.modules.menus.openMenu
import wiki.ecohub.rules.effect.Effect
import wiki.ecohub.rules.trigger.TriggerData
import wiki.ecohub.rules.trigger.TriggerParameter

class EffectResetPreviousMenu(
    private val plugin: EcoPlugin
) : Effect<NoCompileData>("reset_previous_menu") {
    override val description = "Clears the player's history of previously opened menus, so the back button " +
        "will no longer return to them."

    override val categories = setOf("meta")

    override val parameters = setOf(
        TriggerParameter.PLAYER
    )

    override fun onTrigger(config: Config, data: TriggerData, compileData: NoCompileData): Boolean {
        val player = data.player ?: return false

        player.runOwned(plugin) {
            player.openMenu?.clearPreviousMenus(player)
        }

        return true
    }
}
