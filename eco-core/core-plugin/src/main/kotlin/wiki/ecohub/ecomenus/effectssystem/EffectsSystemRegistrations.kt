package wiki.ecohub.ecomenus.effectssystem

import wiki.ecohub.core.plugin.EcoPlugin
import wiki.ecohub.ecomenus.menus.service.MenuNavigationService
import wiki.ecohub.ecomenus.menus.service.MenuService
import wiki.ecohub.rules.effect.Effects

/** Every effects system node EcoMenus adds. */
class EffectsSystemRegistrations(
    private val plugin: EcoPlugin,
    private val menus: MenuService,
    private val navigation: MenuNavigationService
) {
    fun register() {
        Effects.register(EffectOpenMenu(plugin, menus, navigation))
        Effects.register(EffectResetPreviousMenu(plugin, navigation))
    }
}
