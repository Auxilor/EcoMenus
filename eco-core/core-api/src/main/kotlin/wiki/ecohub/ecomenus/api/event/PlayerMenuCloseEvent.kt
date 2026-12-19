package wiki.ecohub.ecomenus.api.event

import wiki.ecohub.ecomenus.api.menu.EcoMenu
import org.bukkit.entity.Player
import org.bukkit.event.Event
import org.bukkit.event.HandlerList

/** A player closed a menu. Not fired when the menu closes because another menu opened over it. */
class PlayerMenuCloseEvent(
    /** The player. */
    val player: Player,
    override val menu: EcoMenu
) : Event(), MenuEvent {
    override fun getHandlers(): HandlerList = handlerList

    /** Holds the handler list. */
    companion object {
        /** The handlers listening for this event. */
        @JvmStatic
        val handlerList = HandlerList()
    }
}
