package dev.kuruma.hooks;

import dev.kuruma.api.client.CameraPlacement;
import dev.kuruma.hooks.mixin.CameraAccessor;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

/** Applies the vanilla collision rays along the full third-person displacement. */
public final class CameraCollisions {

    private CameraCollisions() {
    }

    public static boolean localView(Entity entity) {
        return entity == Minecraft.getInstance().player && entity != null
            && !Minecraft.getInstance().player.isSleeping();
    }

    public static void apply(Camera camera, CameraPlacement placement, float vanillaDistance) {
        var access = (CameraAccessor) camera;
        placement.update(camera, vanillaDistance);
        var eye = camera.position();
        var target = placement.position();
        double dx = target.x() - eye.x;
        double dy = target.y() - eye.y;
        double dz = target.z() - eye.z;
        double horizontal = Math.hypot(dx, dz);
        float length = (float) Math.hypot(horizontal, dy);
        if (length > 0.001f) {
            // The solver clips backwards from the current orientation, so face away from the move.
            float clipYaw = (float) Math.toDegrees(Math.atan2(dx, -dz));
            float clipPitch = (float) Math.toDegrees(Math.atan2(dy, horizontal));
            access.kuruma$setRotation(clipYaw, clipPitch);
            double allowed = access.kuruma$maxZoom(length) / length;
            access.kuruma$setPosition(eye.x + dx * allowed, eye.y + dy * allowed, eye.z + dz * allowed);
        }
        access.kuruma$setRotation(placement.yaw(), placement.pitch());
    }
}
