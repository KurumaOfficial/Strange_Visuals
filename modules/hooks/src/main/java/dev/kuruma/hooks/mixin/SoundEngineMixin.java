package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SoundEngine.class)
abstract class SoundEngineMixin {

    @WrapOperation(
        method = {
            "play(Lnet/minecraft/client/resources/sounds/SoundInstance;)Lnet/minecraft/client/sounds/SoundEngine$PlayResult;",
            "calculateVolume(Lnet/minecraft/client/resources/sounds/SoundInstance;)F"
        },
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/resources/sounds/SoundInstance;getVolume()F")
    )
    private float kuruma$eventVolume(SoundInstance sound, Operation<Float> original) {
        return original.call(sound) * RuntimeBridge.soundVolume(sound.getIdentifier());
    }
}
