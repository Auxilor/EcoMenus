package wiki.ecohub.ecomenus.api.event

import wiki.ecohub.ecomenus.api.menu.EcoMenu

/** An event about one menu. */
interface MenuEvent {
    /** The menu. */
    val menu: EcoMenu
}
