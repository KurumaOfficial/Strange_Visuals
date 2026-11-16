package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

/**
 * Scales the volume of world sounds a feature turned up or down (the totem, attack sounds). Every
 * sound the level plays, local or sent by the server, is built here.
 */
@Mixin(ClientLevel.class)
abstract class ClientLevelMixin {

    @ModifyArgs(
        method = "playSound(DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZJ)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/resources/sounds/SimpleSoundInstance;<init>"
            + "(Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFLnet/minecraft/util/RandomSource;DDD)V")
    )
    private void kuruma$volume(Args args) {
        SoundEvent sound = args.get(0);
        float scale = RuntimeBridge.soundVolume(sound);
        if (scale != 1.0f) {
            args.set(2, (float) args.get(2) * scale);
        }
    }
}
