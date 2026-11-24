package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.VisualWeather;
import dev.kuruma.hooks.RuntimeBridge;
import dev.kuruma.hooks.VisualWeatherEnvironment;
import java.util.function.BooleanSupplier;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.attribute.EnvironmentAttributeSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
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
abstract class ClientLevelMixin implements VisualWeatherEnvironment.Provider {

    @Unique
    private VisualWeatherEnvironment kuruma$weatherEnvironment;

    @Shadow
    public abstract net.minecraft.world.entity.Entity getEntity(int id);

    @Shadow
    private EnvironmentAttributeSystem.Builder addEnvironmentAttributeLayers(EnvironmentAttributeSystem.Builder builder) {
        throw new AssertionError();
    }

    @Override
    public EnvironmentAttributeSystem kuruma$visualWeatherAttributes(VisualWeather weather) {
        if (kuruma$weatherEnvironment == null) {
            kuruma$weatherEnvironment = new VisualWeatherEnvironment(weather, this::addEnvironmentAttributeLayers);
        }
        return kuruma$weatherEnvironment.attributes(weather);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void kuruma$tickWeatherEnvironment(BooleanSupplier hasTime, CallbackInfo callbackInfo) {
        if (kuruma$weatherEnvironment != null) {
            if (VisualWeatherEnvironment.selected() == null) {
                kuruma$weatherEnvironment = null;
            } else {
                kuruma$weatherEnvironment.invalidateTickCache();
            }
        }
    }

    @WrapOperation(method = "tickTime", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/multiplayer/ClientLevel$ClientLevelData;getDayTime()J"))
    private long kuruma$tickStoredDayTime(ClientLevel.ClientLevelData data, Operation<Long> original) {
        return RuntimeBridge.override(OverrideSlots.DAY_TIME) == null
            ? original.call(data) : ((ClientLevelDataAccessor) data).kuruma$storedDayTime();
    }

    @Inject(method = "setSkyFlashTime", at = @At("HEAD"), cancellable = true)
    private void kuruma$noSkyFlash(int ticks, CallbackInfo callbackInfo) {
        if (ticks > 0 && RuntimeBridge.hideVanillaOverlay(OverrideSlots.OverlayEffect.WEATHER)) {
            callbackInfo.cancel();
        }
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
