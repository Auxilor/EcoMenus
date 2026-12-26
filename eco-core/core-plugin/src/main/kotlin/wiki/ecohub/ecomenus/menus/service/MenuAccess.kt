package wiki.ecohub.ecomenus.menus.service

import org.bukkit.entity.Player
import wiki.ecohub.game.entity.toDispatcher
import wiki.ecohub.rules.condition.ConditionList
import wiki.ecohub.rules.holder.EmptyProvidedHolder

/** Who may open a menu, and what they are told when they may not. */
class MenuAccess(
    private val conditions: ConditionList,
    val cannotOpenMessages: List<String>
) {
    fun allows(player: Player): Boolean = conditions.areMet(player.toDispatcher(), EmptyProvidedHolder)
}
