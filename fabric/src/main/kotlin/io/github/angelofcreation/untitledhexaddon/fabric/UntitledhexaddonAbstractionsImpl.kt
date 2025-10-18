@file:JvmName("UntitledhexaddonAbstractionsImpl")

package io.github.angelofcreation.untitledhexaddon.fabric

import io.github.angelofcreation.untitledhexaddon.registry.UntitledhexaddonRegistrar
import net.minecraft.core.Registry

fun <T : Any> initRegistry(registrar: UntitledhexaddonRegistrar<T>) {
    val registry = registrar.registry
    registrar.init { id, value -> Registry.register(registry, id, value) }
}
