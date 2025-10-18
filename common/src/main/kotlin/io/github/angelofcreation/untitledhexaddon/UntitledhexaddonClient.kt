package io.github.angelofcreation.untitledhexaddon

import io.github.angelofcreation.untitledhexaddon.config.UntitledhexaddonClientConfig
import me.shedaniel.autoconfig.AutoConfig
import net.minecraft.client.gui.screens.Screen

object UntitledhexaddonClient {
    fun init() {
        UntitledhexaddonClientConfig.init()
    }

    fun getConfigScreen(parent: Screen): Screen {
        return AutoConfig.getConfigScreen(UntitledhexaddonClientConfig.GlobalConfig::class.java, parent).get()
    }
}
