package dev.kuruma.features.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.ViewSway;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.joml.Matrix4f;

/**
 * Strange Visuals' Smooth Camera: a visual inertia of the view. Turning pushes the world a little
 * sideways and rolls it against the turn, the hands more; both settle back at the chosen rate.
 * Where the player looks does not change. A jump of more than 45 degrees of yaw or 30 of pitch in
 * one frame, or a change of camera mode, starts over without sway.
 */
public final class SmoothCameraFeature extends Feature implements ViewSway {

    private final FloatSetting speed = settings().floating("smoothness", 0.08f, 0.01f, 0.3f);
    private final BooleanSetting onlyThirdPerson = settings().bool("onlyf5", false);
    private Overrides overrides;
    private float swayX;
    private float swayY;
    private float roll;
    private float lastYaw;
    private float lastPitch;
    private boolean primed;
    private boolean lastThirdPerson;
    private boolean lastMirrored;
    private boolean lastFreeLook;

    public SmoothCameraFeature() {
        super("smoothcamera", FeatureCategory.OTHER);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        reset();
        overrides.set(OverrideSlots.VIEW_SWAY, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.VIEW_SWAY);
        }
        overrides = null;
        reset();
    }

    private boolean affects(boolean thirdPerson) {
        return !onlyThirdPerson.get() || thirdPerson;
    }

    @Override
    public void update(float yaw, float pitch, float partialTick, boolean thirdPerson, boolean mirrored, boolean freeLook) {
        boolean modeChanged = thirdPerson != lastThirdPerson || mirrored != lastMirrored || freeLook != lastFreeLook;
        lastThirdPerson = thirdPerson;
        lastMirrored = mirrored;
        lastFreeLook = freeLook;
        if (!affects(thirdPerson)) {
            reset();
            return;
        }
        float clampedPitch = Math.max(-90, Math.min(90, pitch));
        if (!primed || modeChanged) {
            snap(yaw, clampedPitch);
            return;
        }
        float yawDelta = wrapDegrees(yaw - lastYaw);
        float pitchDelta = clampedPitch - lastPitch;
        if (Math.abs(yawDelta) > 45 || Math.abs(pitchDelta) > 30) {
            snap(yaw, clampedPitch);
            return;
        }
        swayX = clamp(swayX - yawDelta * 0.0022f, 0.048f);
        swayY = clamp(swayY + pitchDelta * 0.0018f, 0.038f);
        roll = clamp(roll - yawDelta * 0.26f, 3.25f);
        // The reference recovers by its smoothness per step, stretched by the partial tick.
        float recovery = 1 - (float) Math.pow(1 - Math.max(0.01f, speed.get()), Math.max(1, partialTick * 3.25f));
        swayX -= swayX * recovery;
        swayY -= swayY * recovery;
        roll -= roll * recovery;
        lastYaw = yaw;
        lastPitch = clampedPitch;
    }

    @Override
    public void applyToWorld(Matrix4f view) {
        if (affects(lastThirdPerson)) {
            view.translate(swayX, swayY, 0).rotateZ((float) Math.toRadians(roll));
        }
    }

    @Override
    public void applyToHand(PoseStack pose) {
        if (affects(lastThirdPerson)) {
            pose.translate(swayX * 1.85f, -swayY * 1.35f, 0);
            pose.mulPose(Axis.ZP.rotationDegrees(roll * 1.75f));
        }
    }

    private void snap(float yaw, float pitch) {
        lastYaw = yaw;
        lastPitch = pitch;
        swayX = 0;
        swayY = 0;
        roll = 0;
        primed = true;
    }

    private void reset() {
        primed = false;
        swayX = 0;
        swayY = 0;
        roll = 0;
        lastThirdPerson = false;
        lastMirrored = false;
        lastFreeLook = false;
    }

    private static float clamp(float value, float limit) {
        return Math.max(-limit, Math.min(limit, value));
    }

    private static float wrapDegrees(float degrees) {
        float wrapped = degrees % 360;
        if (wrapped >= 180) {
            wrapped -= 360;
        }
        if (wrapped < -180) {
            wrapped += 360;
        }
        return wrapped;
    }
}
