package io.github.angelofcreation.untitledhexaddon.forge

import io.github.angelofcreation.untitledhexaddon.Untitledhexaddon
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent

object ForgeUntitledhexaddonServer {
    @Suppress("UNUSED_PARAMETER")
    fun init(event: FMLDedicatedServerSetupEvent) {
        Untitledhexaddon.initServer()
    }
}
