package io.github.angelofcreation.untitledhexaddon.forge

import io.github.angelofcreation.untitledhexaddon.UntitledhexaddonClient
import net.minecraftforge.client.ConfigScreenHandler.ConfigScreenFactory
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent
import thedarkcolour.kotlinforforge.forge.LOADING_CONTEXT

object ForgeUntitledhexaddonClient {
    @Suppress("UNUSED_PARAMETER")
    fun init(event: FMLClientSetupEvent) {
        UntitledhexaddonClient.init()
        LOADING_CONTEXT.registerExtensionPoint(ConfigScreenFactory::class.java) {
            ConfigScreenFactory { _, parent -> UntitledhexaddonClient.getConfigScreen(parent) }
        }
    }
}
