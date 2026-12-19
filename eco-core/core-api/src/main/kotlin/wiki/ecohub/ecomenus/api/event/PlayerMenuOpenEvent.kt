package wiki.ecohub.ecomenus.api.event

import wiki.ecohub.ecomenus.api.menu.EcoMenu
import org.bukkit.entity.Player
import org.bukkit.event.Cancellable
import org.bukkit.event.Event
import org.bukkit.event.HandlerList

/** A player is about to open a menu, after its conditions passed or were skipped. Cancelling keeps it closed. */
class PlayerMenuOpenEvent(
    /** The player. */
    val player: Player,
    override val menu: EcoMenu,

    /** If the menu's conditions were skipped: `/ecomenus forceopen` and the `open_menu` effect. */
    val isForced: Boolean
) : Event(), Cancellable, MenuEvent {
    private var cancelled = false

    override fun isCancelled() = this.cancelled

    override fun setCancelled(cancelled: Boolean) {
        this.cancelled = cancelled
    }

    override fun getHandlers(): HandlerList = handlerList

    /** Holds the handler list. */
    companion object {
        /** The handlers listening for this event. */
        @JvmStatic
        val handlerList = HandlerList()
    }
}
