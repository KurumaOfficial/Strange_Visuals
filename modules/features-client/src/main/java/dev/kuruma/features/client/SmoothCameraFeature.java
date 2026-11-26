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
import org.joml.Vector3f;

/** Adds temporary translation and tilt to the world and hand render transforms. */
public final class SmoothCameraFeature extends Feature implements ViewSway {
    private static final int THIRD_PERSON = 1;
    private static final int MIRRORED = 2;
    private static final int FREE_LOOK = 4;

    private final FloatSetting speed = settings().floating("smoothness", 0.08f, 0.01f, 0.3f);
    private final BooleanSetting onlyThirdPerson = settings().bool("onlyf5", false);

    private final Vector3f sway = new Vector3f();
    private Overrides overrides;
    private int viewMode;
    private boolean tracking;
    private float previousYaw;
    private float previousPitch;

    public SmoothCameraFeature() {
        super("smoothcamera", FeatureCategory.OTHER);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        clearView();
        overrides.set(OverrideSlots.VIEW_SWAY, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.VIEW_SWAY);
            overrides = null;
        }
        clearView();
    }

    @Override
    public void update(float yaw, float pitch, float partialTick, boolean thirdPerson, boolean mirrored, boolean freeLook) {
        if (onlyThirdPerson.get() && !thirdPerson) {
            clearView();
            return;
        }

        int mode = (thirdPerson ? THIRD_PERSON : 0) | (mirrored ? MIRRORED : 0) | (freeLook ? FREE_LOOK : 0);
        float tilt = Math.clamp(pitch, -90f, 90f);
        if (tracking && viewMode == mode) {
            turn(shortestTurn(yaw - previousYaw), tilt - previousPitch, partialTick);
        } else {
            sway.zero();
        }

        tracking = true;
        viewMode = mode;
        previousYaw = yaw;
        previousPitch = tilt;
    }

    private void turn(float yaw, float pitch, float partialTick) {
        if (Math.abs(yaw) > 45f || Math.abs(pitch) > 30f) {
            sway.zero();
            return;
        }

        float rate = Math.max(0.01f, speed.get());
        float steps = Math.max(1f, partialTick * 3.25f);
        float recovered = 1f - (float) Math.pow(1f - rate, steps);
        sway.set(
            decay(Math.clamp(sway.x - 0.0022f * yaw, -0.048f, 0.048f), recovered),
            decay(Math.clamp(sway.y + 0.0018f * pitch, -0.038f, 0.038f), recovered),
            decay(Math.clamp(sway.z - 0.26f * yaw, -3.25f, 3.25f), recovered));
    }

    private static float decay(float displacement, float recovered) {
        return displacement - displacement * recovered;
    }

    private static float shortestTurn(float difference) {
        float angle = difference % 360f;
        return angle >= 180f ? angle - 360f : angle < -180f ? angle + 360f : angle;
    }

    private void clearView() {
        tracking = false;
        viewMode = 0;
        sway.zero();
    }

    private boolean renderSway() {
        return !onlyThirdPerson.get() || (viewMode & THIRD_PERSON) != 0;
    }

    @Override
    public void applyToWorld(Matrix4f view) {
        if (renderSway()) {
            view.translate(sway.x, sway.y, 0).rotateZ((float) Math.toRadians(sway.z));
        }
    }

    @Override
    public void applyToHand(PoseStack pose) {
        if (renderSway()) {
            pose.translate(sway.x * 1.85f, -sway.y * 1.35f, 0);
            pose.mulPose(Axis.ZP.rotationDegrees(sway.z * 1.75f));
        }
    }
}
