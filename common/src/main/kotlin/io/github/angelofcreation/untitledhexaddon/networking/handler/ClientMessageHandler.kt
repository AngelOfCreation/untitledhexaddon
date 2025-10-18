package io.github.angelofcreation.untitledhexaddon.networking.handler

import dev.architectury.networking.NetworkManager.PacketContext
import io.github.angelofcreation.untitledhexaddon.config.UntitledhexaddonServerConfig
import io.github.angelofcreation.untitledhexaddon.networking.msg.*

fun UntitledhexaddonMessageS2C.applyOnClient(ctx: PacketContext) = ctx.queue {
    when (this) {
        is MsgSyncConfigS2C -> {
            UntitledhexaddonServerConfig.onSyncConfig(serverConfig)
        }

        // add more client-side message handlers here
    }
}
