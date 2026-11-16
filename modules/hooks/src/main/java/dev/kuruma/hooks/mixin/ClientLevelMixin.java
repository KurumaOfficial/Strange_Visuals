package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Scales the totem's sound by the overriding volume; it is played locally when a totem pops. */
@Mixin(ClientLevel.class)
abstract class ClientLevelMixin {

    @Unique
    private boolean kuruma$replaying;

    @Shadow
    public abstract void playLocalSound(double x, double y, double z, SoundEvent sound, SoundSource source,
                                        float volume, float pitch, boolean distanceDelay);

    @Inject(method = "playLocalSound(DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V",
        at = @At("HEAD"), cancellable = true)
    private void kuruma$totemVolume(double x, double y, double z, SoundEvent sound, SoundSource source, float volume,
                                    float pitch, boolean distanceDelay, CallbackInfo callbackInfo) {
        if (kuruma$replaying || sound != SoundEvents.TOTEM_USE) {
            return;
        }
        Float scale = RuntimeBridge.override(OverrideSlots.TOTEM_VOLUME);
        if (scale == null) {
            return;
        }
        callbackInfo.cancel();
        kuruma$replaying = true;
        try {
            playLocalSound(x, y, z, sound, source, volume * scale, pitch, distanceDelay);
        } finally {
            kuruma$replaying = false;
        }
    }
}
