package io.github.angelofcreation.untitledhexaddon.mixin;

import io.github.angelofcreation.untitledhexaddon.Untitledhexaddon;
import org.spongepowered.asm.mixin.Mixin;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;

// scuffed workaround for https://github.com/architectury/architectury-loom/issues/189
@Mixin({
    net.minecraft.data.Main.class,
    net.minecraft.server.Main.class,
})
public abstract class MixinDatagenMain {
    @WrapMethod(method = "main", remap = false)
    private static void untitledhexaddon$systemExitAfterDatagenFinishes(String[] strings, Operation<Void> original) {
        try {
            original.call((Object) strings);
        } catch (Throwable throwable) {
            Untitledhexaddon.LOGGER.error("Datagen failed!", throwable);
            System.exit(1);
        }
        Untitledhexaddon.LOGGER.info("Datagen succeeded, terminating.");
        System.exit(0);
    }
}
