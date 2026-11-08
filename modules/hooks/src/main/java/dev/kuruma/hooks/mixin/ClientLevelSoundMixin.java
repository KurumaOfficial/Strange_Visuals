package dev.kuruma.hooks.mixin;

import dev.kuruma.api.sound.HitSoundService;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Applies the HitSounds sweep/crit/knockback volume multipliers to vanilla attack sounds.
 */
@Mixin(ClientLevel.class)
public abstract class ClientLevelSoundMixin {
    @ModifyVariable(
        method = "playSound(DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZJ)V",
        at = @At("HEAD"),
        argsOnly = true,
        ordinal = 0
    )
    private float kuruma$attackSoundVolume(
        float volume,
        double x,
        double y,
        double z,
        SoundEvent event
    ) {
        HitSoundService service = KurumaCore.hitSoundService();
        if (service == null || !service.active()) {
            return volume;
        }
        if (event == SoundEvents.PLAYER_ATTACK_SWEEP) {
            return volume * service.sweepVolume();
        }
        if (event == SoundEvents.PLAYER_ATTACK_CRIT) {
            return volume * service.critVolume();
        }
        if (event == SoundEvents.PLAYER_ATTACK_KNOCKBACK) {
            return volume * service.knockbackVolume();
        }
        return volume;
    }
}
