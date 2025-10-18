package io.github.angelofcreation.untitledhexaddon.fabric

import io.github.angelofcreation.untitledhexaddon.Untitledhexaddon
import net.fabricmc.api.DedicatedServerModInitializer

object FabricUntitledhexaddonServer : DedicatedServerModInitializer {
    override fun onInitializeServer() {
        Untitledhexaddon.initServer()
    }
}
