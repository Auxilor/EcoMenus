package wiki.ecohub.ecomenus.menus.ui

import wiki.ecohub.ecomenus.core.error.LoadContext
import org.bukkit.entity.Player
import wiki.ecohub.config.Config
import wiki.ecohub.game.sound.PlayableSound
import wiki.ecohub.modules.menus.helper.addPage
import wiki.ecohub.modules.menus.helper.addPageChanger
import wiki.ecohub.modules.menus.helper.getGUIRows
import wiki.ecohub.modules.menus.helper.menu
import wiki.ecohub.modules.menus.menu.Menu
import wiki.ecohub.modules.menus.menu.MenuBuilder
import wiki.ecohub.modules.menus.page.PageChanger
import wiki.ecohub.modules.menus.helper.setMask

/** Builds a menu's GUI from its config. */
object MenuGui {
    fun build(config: Config, context: LoadContext, onClose: (Player, Menu) -> Unit): Menu {
        val pageConfigs = config.getSubsections("pages")

        if (pageConfigs.isEmpty()) {
            context.violation(param = "pages", message = "Menu has no pages, it will open empty!")
        }

        val slots = config.getSubsections("slots").map { ConfigurableSlot(context.violationContext, it) }

        return menu(config.getGUIRows()) {
            setTitle(config.getFormattedString("title"))

            allowChangingHeldItem()

            maxPages(pageConfigs.size)

            addPageChangers(config)

            for (page in pageConfigs) {
                val pageNumber = page.getInt("page")

                addPage(pageNumber) {
                    setMask(page, "")

                    for (slot in slots) {
                        if (slot.page == null || pageNumber == slot.page) {
                            slot.add(this)
                        }
                    }
                }
            }

            onClose { event, menu ->
                onClose(event.player as Player, menu)
            }
        }
    }

    private fun MenuBuilder.addPageChangers(config: Config) {
        val pageChangeSound = PlayableSound.create(config.getSubsection("page-change-sound"))

        if (config.getBool("forwards-arrow.enabled")) {
            addPageChanger(config, "forwards-arrow", PageChanger.Direction.FORWARDS, pageChangeSound)
        }

        if (config.getBool("backwards-arrow.enabled")) {
            addPageChanger(config, "backwards-arrow", PageChanger.Direction.BACKWARDS, pageChangeSound)
        }
    }
}
