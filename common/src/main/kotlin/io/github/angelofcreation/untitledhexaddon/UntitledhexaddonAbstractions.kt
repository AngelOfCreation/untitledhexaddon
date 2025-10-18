@file:JvmName("UntitledhexaddonAbstractions")

package io.github.angelofcreation.untitledhexaddon

import dev.architectury.injectables.annotations.ExpectPlatform
import io.github.angelofcreation.untitledhexaddon.registry.UntitledhexaddonRegistrar

fun initRegistries(vararg registries: UntitledhexaddonRegistrar<*>) {
    for (registry in registries) {
        initRegistry(registry)
    }
}

@ExpectPlatform
fun <T : Any> initRegistry(registrar: UntitledhexaddonRegistrar<T>) {
    throw AssertionError()
}
