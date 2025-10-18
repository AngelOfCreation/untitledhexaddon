package io.github.angelofcreation.untitledhexaddon.fabric.datagen

import io.github.angelofcreation.untitledhexaddon.datagen.UntitledhexaddonActionTags
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator

object FabricUntitledhexaddonDatagen : DataGeneratorEntrypoint {
    override fun onInitializeDataGenerator(gen: FabricDataGenerator) {
        val pack = gen.createPack()

        pack.addProvider(::UntitledhexaddonActionTags)
    }
}
