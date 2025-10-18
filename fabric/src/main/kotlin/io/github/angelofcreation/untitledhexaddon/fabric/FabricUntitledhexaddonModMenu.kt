package io.github.angelofcreation.untitledhexaddon.fabric

import com.terraformersmc.modmenu.api.ConfigScreenFactory
import com.terraformersmc.modmenu.api.ModMenuApi
import io.github.angelofcreation.untitledhexaddon.UntitledhexaddonClient

object FabricUntitledhexaddonModMenu : ModMenuApi {
    override fun getModConfigScreenFactory() = ConfigScreenFactory(UntitledhexaddonClient::getConfigScreen)
}
