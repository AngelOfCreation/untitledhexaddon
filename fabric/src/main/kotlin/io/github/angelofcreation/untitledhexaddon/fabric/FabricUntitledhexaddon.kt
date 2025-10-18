package io.github.angelofcreation.untitledhexaddon.fabric

import io.github.angelofcreation.untitledhexaddon.Untitledhexaddon
import net.fabricmc.api.ModInitializer

object FabricUntitledhexaddon : ModInitializer {
    override fun onInitialize() {
        Untitledhexaddon.init()
    }
}
