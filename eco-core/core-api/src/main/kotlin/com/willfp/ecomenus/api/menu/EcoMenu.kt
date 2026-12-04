package com.willfp.ecomenus.api.menu

interface EcoMenu {
    val id: String

    /** The command that opens this menu, or null when it has none. */
    val command: String?
}
