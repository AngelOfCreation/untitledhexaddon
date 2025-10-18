package io.github.angelofcreation.untitledhexaddon.fabric

import io.github.angelofcreation.untitledhexaddon.UntitledhexaddonClient
import net.fabricmc.api.ClientModInitializer

object FabricUntitledhexaddonClient : ClientModInitializer {
    override fun onInitializeClient() {
        UntitledhexaddonClient.init()
    }
}
