package wiki.ecohub.ecomenus.menus.service

import org.bukkit.entity.Player
import wiki.ecohub.game.entity.toDispatcher
import wiki.ecohub.rules.chain.Chain

/** The effects a menu runs when it opens and closes. */
class MenuEffects(
    private val open: Chain?,
    private val close: Chain?
) {
    fun runOpen(player: Player) {
        open?.trigger(player.toDispatcher())
    }

    fun runClose(player: Player) {
        close?.trigger(player.toDispatcher())
    }
}
