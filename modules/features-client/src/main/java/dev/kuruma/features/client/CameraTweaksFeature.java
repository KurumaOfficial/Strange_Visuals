package dev.kuruma.features.client;

import dev.kuruma.api.client.CameraPlacement;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import net.minecraft.client.Camera;
import net.minecraft.util.Mth;
import org.joml.Quaternionf;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3f;

/** Style 4's adjustable third-person view with time-based settling. */
public final class CameraTweaksFeature extends Feature implements CameraPlacement {

    private static final float VANILLA_DISTANCE = 4.0f;
    private static final double MAX_LAG = 2.0;

    private final BooleanSetting smooth = settings().bool("smoothtransition", true);
    private final FloatSetting speed = settings().when(smooth::get)
        .steppedFloat("transitionspeed", 0.1f, 0.1f, 3.0f, 0.05f);
    private final FloatSetting distance = settings().steppedFloat("distance", 4.0f, -1.0f, 10.0f, 0.5f);
    private final FloatSetting horizontal = settings().steppedFloat("offsetx", 0.0f, -5.0f, 5.0f, 0.1f);
    private final FloatSetting vertical = settings().steppedFloat("offsety", 0.0f, -5.0f, 5.0f, 0.1f);
    private final GroupSetting delays = settings().group("delays");
    private final FloatSetting delayX = smoothing("delayx", 0.04f);
    private final FloatSetting delayY = smoothing("delayy", 0.60f);
    private final FloatSetting delayZ = smoothing("delayz", 0.04f);
    private final FloatSetting turn = smoothing("rotationdelay", 1.0f);

    private final Vector3d anchor = new Vector3d();
    private final Vector3d wanted = new Vector3d();
    private final Vector3f offset = new Vector3f();
    private final Quaternionf rotation = new Quaternionf();
    private long updatedAt;
    private float back;
    private float yaw;
    private float pitch;

    public CameraTweaksFeature() {
        super("camtweaks", FeatureCategory.VISUALS);
    }

    private FloatSetting smoothing(String id, float initial) {
        return settings().in(delays).steppedFloat(id, initial, 0.0f, 1.0f, 0.01f);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        reset();
        services.require(Overrides.class).set(OverrideSlots.CAMERA_PLACEMENT, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Overrides.class).clear(OverrideSlots.CAMERA_PLACEMENT);
        reset();
    }

    @Override
    public void reset() {
        updatedAt = 0L;
    }

    @Override
    public void update(Camera camera, float vanillaDistance) {
        var eye = camera.position();
        long now = System.nanoTime();
        double seconds = (now - updatedAt) * 1.0e-9;
        if (updatedAt == 0L || seconds > 0.5 || anchor.distanceSquared(eye.x, eye.y, eye.z) > 16.0) {
            anchor.set(eye.x, eye.y, eye.z);
            yaw = camera.yRot();
            pitch = camera.xRot();
            back = 0.0f;
            seconds = 1.0 / 60.0;
        }
        updatedAt = now;

        anchor.set(Mth.lerp(frameWeight(delayX.get(), seconds), anchor.x, eye.x),
            Mth.lerp(frameWeight(delayY.get(), seconds), anchor.y, eye.y),
            Mth.lerp(frameWeight(delayZ.get(), seconds), anchor.z, eye.z));
        wanted.set(anchor).sub(eye.x, eye.y, eye.z);
        double lag = wanted.length();
        if (lag > MAX_LAG) {
            wanted.mul(MAX_LAG / lag);
            anchor.set(eye.x, eye.y, eye.z).add(wanted);
        }
        float turnWeight = frameWeight(turn.get(), seconds);
        yaw = Mth.rotLerp(turnWeight, yaw, camera.yRot());
        pitch = Mth.lerp(turnWeight, pitch, camera.xRot());

        float target = distance.get() * vanillaDistance / VANILLA_DISTANCE;
        back = smooth.get() ? soften(back, target, speed.get(), seconds) : target;
        rotation.rotationYXZ((float) Math.PI - (float) Math.toRadians(yaw), -(float) Math.toRadians(pitch), 0.0f);
        offset.set(horizontal.get(), vertical.get(), back).rotate(rotation);
        wanted.set(anchor).add(offset.x, offset.y, offset.z);
    }

    /** Converts the per-frame reference weight at 60 FPS to the elapsed time. */
    static float frameWeight(float weight, double elapsed) {
        return weight >= 1.0f ? 1.0f : (float) -Math.expm1(Math.log1p(-weight) * elapsed * 60.0);
    }

    static float soften(float from, float to, float speed, double elapsed) {
        float wa = (float) -Math.expm1(-3.0 * elapsed / speed);
        float next = Mth.lerp(wa, from, to);
        return Math.abs(to - next) < 0.001f ? to : next;
    }

    @Override
    public Vector3dc position() {
        return wanted;
    }

    @Override
    public float yaw() {
        return yaw;
    }

    @Override
    public float pitch() {
        return pitch;
    }
}
