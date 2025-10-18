package io.github.angelofcreation.untitledhexaddon.forge

import dev.architectury.platform.forge.EventBuses
import io.github.angelofcreation.untitledhexaddon.Untitledhexaddon
import io.github.angelofcreation.untitledhexaddon.forge.datagen.ForgeUntitledhexaddonDatagen
import net.minecraftforge.fml.common.Mod
import thedarkcolour.kotlinforforge.forge.MOD_BUS

@Mod(Untitledhexaddon.MODID)
class ForgeUntitledhexaddon {
    init {
        MOD_BUS.apply {
            EventBuses.registerModEventBus(Untitledhexaddon.MODID, this)
            addListener(ForgeUntitledhexaddonClient::init)
            addListener(ForgeUntitledhexaddonDatagen::init)
            addListener(ForgeUntitledhexaddonServer::init)
        }
        Untitledhexaddon.init()
    }
}
