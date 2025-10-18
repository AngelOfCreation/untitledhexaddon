package io.github.angelofcreation.untitledhexaddon.networking.msg

import dev.architectury.networking.NetworkChannel
import dev.architectury.networking.NetworkManager.PacketContext
import io.github.angelofcreation.untitledhexaddon.Untitledhexaddon
import io.github.angelofcreation.untitledhexaddon.networking.UntitledhexaddonNetworking
import io.github.angelofcreation.untitledhexaddon.networking.handler.applyOnClient
import io.github.angelofcreation.untitledhexaddon.networking.handler.applyOnServer
import net.fabricmc.api.EnvType
import net.minecraft.network.FriendlyByteBuf
import net.minecraft.server.level.ServerPlayer
import java.util.function.Supplier

sealed interface UntitledhexaddonMessage

sealed interface UntitledhexaddonMessageC2S : UntitledhexaddonMessage {
    fun sendToServer() {
        UntitledhexaddonNetworking.CHANNEL.sendToServer(this)
    }
}

sealed interface UntitledhexaddonMessageS2C : UntitledhexaddonMessage {
    fun sendToPlayer(player: ServerPlayer) {
        UntitledhexaddonNetworking.CHANNEL.sendToPlayer(player, this)
    }

    fun sendToPlayers(players: Iterable<ServerPlayer>) {
        UntitledhexaddonNetworking.CHANNEL.sendToPlayers(players, this)
    }
}

sealed interface UntitledhexaddonMessageCompanion<T : UntitledhexaddonMessage> {
    val type: Class<T>

    fun decode(buf: FriendlyByteBuf): T

    fun T.encode(buf: FriendlyByteBuf)

    fun apply(msg: T, supplier: Supplier<PacketContext>) {
        val ctx = supplier.get()
        when (ctx.env) {
            EnvType.SERVER, null -> {
                Untitledhexaddon.LOGGER.debug("Server received packet from {}: {}", ctx.player.name.string, this)
                when (msg) {
                    is UntitledhexaddonMessageC2S -> msg.applyOnServer(ctx)
                    else -> Untitledhexaddon.LOGGER.warn("Message not handled on server: {}", msg::class)
                }
            }
            EnvType.CLIENT -> {
                Untitledhexaddon.LOGGER.debug("Client received packet: {}", this)
                when (msg) {
                    is UntitledhexaddonMessageS2C -> msg.applyOnClient(ctx)
                    else -> Untitledhexaddon.LOGGER.warn("Message not handled on client: {}", msg::class)
                }
            }
        }
    }

    fun register(channel: NetworkChannel) {
        channel.register(type, { msg, buf -> msg.encode(buf) }, ::decode, ::apply)
    }
}
