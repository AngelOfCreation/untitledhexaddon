package io.github.angelofcreation.untitledhexaddon

import net.minecraft.resources.ResourceLocation
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger
import io.github.angelofcreation.untitledhexaddon.config.UntitledhexaddonServerConfig
import io.github.angelofcreation.untitledhexaddon.networking.UntitledhexaddonNetworking
import io.github.angelofcreation.untitledhexaddon.registry.UntitledhexaddonActions

object Untitledhexaddon {
    const val MODID = "untitledhexaddon"

    @JvmField
    val LOGGER: Logger = LogManager.getLogger(MODID)

    @JvmStatic
    fun id(path: String) = ResourceLocation(MODID, path)

    fun init() {
        UntitledhexaddonServerConfig.init()
        initRegistries(
            UntitledhexaddonActions,
        )
        UntitledhexaddonNetworking.init()
    }

    fun initServer() {
        UntitledhexaddonServerConfig.initServer()
    }
}
