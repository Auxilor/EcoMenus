package com.willfp.ecomenus.api.event

import com.willfp.ecomenus.api.menu.EcoMenu
import org.bukkit.entity.Player
import org.bukkit.event.Event
import org.bukkit.event.HandlerList

/** A player closed a menu. Not fired when the menu closes because another menu opened over it. */
class PlayerMenuCloseEvent(
    val player: Player,
    override val menu: EcoMenu
) : Event(), MenuEvent {
    override fun getHandlers(): HandlerList = handlerList

    companion object {
        @JvmStatic
        val handlerList = HandlerList()
    }
}
