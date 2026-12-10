package com.willfp.ecomenus.api.event

import com.willfp.ecomenus.api.menu.EcoMenu

/** An event about one menu. */
interface MenuEvent {
    /** The menu. */
    val menu: EcoMenu
}
