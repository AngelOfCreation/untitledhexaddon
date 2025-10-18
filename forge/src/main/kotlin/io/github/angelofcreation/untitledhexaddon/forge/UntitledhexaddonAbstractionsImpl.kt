@file:JvmName("UntitledhexaddonAbstractionsImpl")

package io.github.angelofcreation.untitledhexaddon.forge

import io.github.angelofcreation.untitledhexaddon.registry.UntitledhexaddonRegistrar
import net.minecraftforge.registries.RegisterEvent
import thedarkcolour.kotlinforforge.forge.MOD_BUS

fun <T : Any> initRegistry(registrar: UntitledhexaddonRegistrar<T>) {
    MOD_BUS.addListener { event: RegisterEvent ->
        event.register(registrar.registryKey) { helper ->
            registrar.init(helper::register)
        }
    }
}
