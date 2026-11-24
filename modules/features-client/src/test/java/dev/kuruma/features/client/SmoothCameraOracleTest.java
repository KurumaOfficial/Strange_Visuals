package dev.kuruma.features.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import java.util.SplittableRandom;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.junit.jupiter.api.Test;

/**
 * The oracle of the smooth camera (ADR-0131): the world and hand transforms after each of a few
 * thousand frames - slow and fast turns, wrap-around, large jumps, mode changes, "only third
 * person", every smoothness - recorded from the earlier code and compared bit for bit.
 */
final class SmoothCameraOracleTest {

    @Test
    void swaysAsTheEarlierCodeDid() {
        OracleTrace trace = new OracleTrace();
        SmoothCameraFeature feature = new SmoothCameraFeature();
        trace.settings(feature.settingList());
        TestServices services = new TestServices();
        FakeOverrides overrides = new FakeOverrides();
        services.put(Overrides.class, overrides);
        feature.onEnable(services);
        trace.line("installed", overrides.get(OverrideSlots.VIEW_SWAY) == feature);
        FloatSetting smoothness = (FloatSetting) feature.setting("smoothness").orElseThrow();
        BooleanSetting onlyThird = (BooleanSetting) feature.setting("onlyf5").orElseThrow();

        SplittableRandom random = new SplittableRandom(20261124L);
        float yaw = 10f;
        float pitch = 0f;
        float[] smoothnesses = {0.08f, 0.01f, 0.3f, 0.15f, 0.0137f};
        for (int frame = 0; frame < 3000; frame++) {
            if (frame % 600 == 0) {
                smoothness.set(smoothnesses[frame / 600]);
                onlyThird.set(frame / 600 % 2 == 1);
                trace.line("smoothness", smoothness.get(), "only third", onlyThird.get());
            }
            int kind = random.nextInt(20);
            if (kind < 12) {
                yaw += (float) random.nextDouble(-6, 6);
                pitch += (float) random.nextDouble(-4, 4);
            } else if (kind < 15) {
                yaw += (float) random.nextDouble(-40, 40);
                pitch += (float) random.nextDouble(-25, 25);
            } else if (kind < 16) {
                yaw += (float) random.nextDouble(-200, 200);
                pitch += (float) random.nextDouble(-60, 60);
            } else if (kind < 17) {
                yaw += 359.5f;
            }
            if (random.nextInt(50) == 0) {
                pitch = (float) random.nextDouble(-120, 120);
            }
            boolean third = random.nextInt(9) == 0;
            boolean mirrored = third && random.nextBoolean();
            boolean freeLook = random.nextInt(40) == 0;
            float partial = random.nextInt(7) == 0 ? (float) random.nextInt(2) : (float) random.nextDouble();
            feature.update(yaw, pitch, partial, third, mirrored, freeLook);
            Matrix4f world = new Matrix4f();
            feature.applyToWorld(world);
            PoseStack hand = new PoseStack();
            feature.applyToHand(hand);
            trace.line("frame", frame, yaw, pitch, partial, third, mirrored, freeLook);
            trace.line("world", matrix(world));
            trace.line("hand", matrix(hand.last().pose()), normal(hand.last().normal()));
        }
        Matrix4f start = new Matrix4f().rotateX(0.3f).translate(1, 2, 3);
        feature.applyToWorld(start);
        trace.line("onto a turned view", matrix(start));
        feature.onDisable(services);
        trace.line("removed", overrides.get(OverrideSlots.VIEW_SWAY) == null);
        Matrix4f after = new Matrix4f();
        feature.applyToWorld(after);
        trace.line("after disable", matrix(after));
        trace.verify("smooth-camera");
    }

    static float[] matrix(Matrix4f m) {
        float[] values = new float[16];
        m.get(values);
        return values;
    }

    static float[] normal(Matrix3f m) {
        float[] values = new float[9];
        m.get(values);
        return values;
    }
}
