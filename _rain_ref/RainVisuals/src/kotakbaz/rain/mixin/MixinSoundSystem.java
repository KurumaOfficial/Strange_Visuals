package kotakbaz.rain.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import kotakbaz.rain.module.modules.player.SoundsControllerModule;

import net.minecraft.client.sound.Sound;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundSystem;
import net.minecraft.client.sound.SoundSystem.PlayResult;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SoundSystem.class)
public class MixinSoundSystem {
    @Inject(method = "getAdjustedVolume", at = @At("RETURN"), cancellable = true)
    private void rain$overrideSelectedSoundVolume(
            SoundInstance soundinstance, CallbackInfoReturnable<Float> callbackinforeturnable) {
        Float f =
                SoundsControllerModule.INSTANCE.getVolumeMultiplier(
                        soundinstance.getId(), rain$getSoundResourceId(soundinstance));
        if (f != null) {
            float f1 = (Float) callbackinforeturnable.getReturnValue();
            callbackinforeturnable.setReturnValue(MathHelper.clamp(f1 * f, 0.0F, 1.0F));
        }
    }

    @Inject(method = "play", at = @At("HEAD"), cancellable = true)
    private void rain$muteSelectedSoundPlayback(
            SoundInstance soundinstance,
            CallbackInfoReturnable<PlayResult> callbackinforeturnable) {
        if (SoundsControllerModule.INSTANCE.shouldMutePlayback(
                soundinstance.getId(), rain$getSoundResourceId(soundinstance))) {
            callbackinforeturnable.setReturnValue(PlayResult.STARTED_SILENTLY);
        }
    }

    @ModifyExpressionValue(
            method = "play",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/sound/SoundSystem;getAdjustedVolume(FLnet/minecraft/sound/SoundCategory;)F"))
    private float rain$adjustSelectedSoundStartVolume(float f, SoundInstance soundinstance) {
        Float f1 =
                SoundsControllerModule.INSTANCE.getVolumeMultiplier(
                        soundinstance.getId(), rain$getSoundResourceId(soundinstance));
        return f1 == null ? f : MathHelper.clamp(f * f1, 0.0F, 1.0F);
    }

    @Unique
    private static Identifier rain$getSoundResourceId(SoundInstance soundinstance) {
        Sound sound = soundinstance.getSound();
        return sound != null ? sound.getIdentifier() : null;
    }
}
