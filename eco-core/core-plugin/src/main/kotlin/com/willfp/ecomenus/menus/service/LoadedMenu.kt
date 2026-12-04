package com.willfp.ecomenus.menus.service

import com.willfp.ecomenus.api.menu.EcoMenu
import com.willfp.ecomenus.menus.model.RefreshSettings
import wiki.ecohub.modules.menus.menu.Menu
import wiki.ecohub.rules.chain.Chain

/** One menu from the menus folder, ready to open. */
class LoadedMenu(
    override val id: String,
    override val command: String?,
    val gui: Menu,
    val access: MenuAccess,
    val openEffects: Chain?,
    val refresh: RefreshSettings
) : EcoMenu
