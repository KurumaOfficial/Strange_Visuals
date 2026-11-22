package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kuruma.api.client.CameraPlacement;
import dev.kuruma.api.client.FreeLookCamera;
import dev.kuruma.api.client.InterfaceMotion;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.CameraCollisions;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Turns the camera on its own while free look holds it ({@link OverrideSlots#FREE_LOOK}). */
@Mixin(Camera.class)
abstract class CameraMixin {

    @WrapOperation(method = "setup", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;getViewYRot(F)F"))
    private float kuruma$yaw(Entity entity, float partialTick, Operation<Float> original) {
        FreeLookCamera free = RuntimeBridge.override(OverrideSlots.FREE_LOOK);
        return free != null && entity == Minecraft.getInstance().player ? free.yaw() : original.call(entity, partialTick);
    }

    @WrapOperation(method = "setup", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;getViewXRot(F)F"))
    private float kuruma$pitch(Entity entity, float partialTick, Operation<Float> original) {
        FreeLookCamera free = RuntimeBridge.override(OverrideSlots.FREE_LOOK);
        return free != null && entity == Minecraft.getInstance().player ? free.pitch() : original.call(entity, partialTick);
    }

    @Unique private float kuruma$vanillaDistance;

    @WrapOperation(method = "setup",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;getMaxZoom(F)F"))
    private float kuruma$distance(Camera camera, float distance, Operation<Float> vanilla) {
        CameraPlacement placement = RuntimeBridge.override(OverrideSlots.CAMERA_PLACEMENT);
        if (placement != null && CameraCollisions.localView(camera.entity())) {
            kuruma$vanillaDistance = distance;
            return 0.0f;
        }
        InterfaceMotion motion = RuntimeBridge.override(OverrideSlots.INTERFACE_MOTION);
        return vanilla.call(camera, motion == null ? distance : Math.max(0.05f, distance * motion.cameraDistance()));
    }

    @Inject(method = "setup", at = @At("TAIL"))
    private void kuruma$place(Level level, Entity entity, boolean detached, boolean mirrored, float tick, CallbackInfo ci) {
        CameraPlacement placement = RuntimeBridge.override(OverrideSlots.CAMERA_PLACEMENT);
        if (placement == null) {
            return;
        }
        if (detached && CameraCollisions.localView(entity)) {
            CameraCollisions.apply((Camera) (Object) this, placement, kuruma$vanillaDistance);
        } else {
            placement.reset();
        }
    }
}
