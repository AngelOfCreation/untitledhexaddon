package io.github.angelofcreation.untitledhexaddon.networking.msg

import io.github.angelofcreation.untitledhexaddon.config.UntitledhexaddonServerConfig
import net.minecraft.network.FriendlyByteBuf

data class MsgSyncConfigS2C(val serverConfig: UntitledhexaddonServerConfig.ServerConfig) : UntitledhexaddonMessageS2C {
    companion object : UntitledhexaddonMessageCompanion<MsgSyncConfigS2C> {
        override val type = MsgSyncConfigS2C::class.java

        override fun decode(buf: FriendlyByteBuf) = MsgSyncConfigS2C(
            serverConfig = UntitledhexaddonServerConfig.ServerConfig().decode(buf),
        )

        override fun MsgSyncConfigS2C.encode(buf: FriendlyByteBuf) {
            serverConfig.encode(buf)
        }
    }
}
