package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.Shadow;

/**
 * Scales the volume of world sounds a feature turned up or down (the totem, attack sounds). Every
 * sound the level plays, local or sent by the server, is built here. Also tells a crystal look
 * when an end crystal leaves the world.
 */
@Mixin(ClientLevel.class)
abstract class ClientLevelMixin {

    @Shadow
    public abstract net.minecraft.world.entity.Entity getEntity(int id);

    @WrapOperation(method = "tickTime", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/multiplayer/ClientLevel$ClientLevelData;getDayTime()J"))
    private long kuruma$tickStoredDayTime(ClientLevel.ClientLevelData data, Operation<Long> original) {
        return RuntimeBridge.override(OverrideSlots.DAY_TIME) == null
            ? original.call(data) : ((ClientLevelDataAccessor) data).kuruma$storedDayTime();
    }

    @Inject(method = "removeEntity", at = @At("HEAD"))
    private void kuruma$removed(int id, net.minecraft.world.entity.Entity.RemovalReason reason, CallbackInfo callbackInfo) {
        net.minecraft.world.entity.Entity entity = getEntity(id);
        if (entity instanceof net.minecraft.world.entity.boss.enderdragon.EndCrystal) {
            RuntimeBridge.crystalRemoved(entity);
        }
    }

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
