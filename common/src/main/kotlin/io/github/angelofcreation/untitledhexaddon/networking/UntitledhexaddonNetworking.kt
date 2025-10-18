package io.github.angelofcreation.untitledhexaddon.networking

import dev.architectury.networking.NetworkChannel
import io.github.angelofcreation.untitledhexaddon.Untitledhexaddon
import io.github.angelofcreation.untitledhexaddon.networking.msg.UntitledhexaddonMessageCompanion

object UntitledhexaddonNetworking {
    val CHANNEL: NetworkChannel = NetworkChannel.create(Untitledhexaddon.id("networking_channel"))

    fun init() {
        for (subclass in UntitledhexaddonMessageCompanion::class.sealedSubclasses) {
            subclass.objectInstance?.register(CHANNEL)
        }
    }
}
