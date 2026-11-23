package dev.kuruma.features.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

/** A brief first-person dip and recovery driven by the last airborne tick. */
final class HandLandingMotion {

    private static final double MIN_IMPACT_SPEED = 0.13;
    private static final double FULL_IMPACT_SPEED = 0.58;
    private static final long DIP_NANOS = 75_000_000L;
    private static final long REBOUND_NANOS = 160_000_000L;
    private static final long END_NANOS = 235_000_000L;
    private static final float REBOUND = -0.12f;

    private double descentSpeed;
    private long impactTime;
    private float strength;
    private float frameOffset;

    void reset() {
        descentSpeed = 0;
        strength = 0;
        frameOffset = 0;
    }

    void observeTick(long now, boolean grounded, double verticalSpeed) {
        if (!grounded) {
            descentSpeed = Math.max(0.0, -verticalSpeed);
            strength = 0;
            frameOffset = 0;
            return;
        }
        // Ground collision can zero vertical velocity before the tick reaches this observer.
        if (descentSpeed > MIN_IMPACT_SPEED) {
            strength = (float) Math.min(1.0, (descentSpeed - MIN_IMPACT_SPEED) / (FULL_IMPACT_SPEED - MIN_IMPACT_SPEED));
            impactTime = now;
        }
        descentSpeed = 0;
    }

    void sampleFrame(long now) {
        frameOffset = 0;
        if (strength == 0) {
            return;
        }
        long age = now - impactTime;
        if (age >= END_NANOS) {
            strength = 0;
            return;
        }
        frameOffset = strength * envelope(age);
    }

    void apply(PoseStack pose, float equipProgress) {
        if (frameOffset == 0 || equipProgress >= 1) {
            return;
        }
        float amount = frameOffset * (1.0f - smooth(Math.max(0, equipProgress)));
        pose.translate(0, -0.06f * amount, 0);
        pose.mulPose(Axis.XP.rotationDegrees(-3.5f * amount));
    }

    private static float envelope(long age) {
        if (age <= DIP_NANOS) {
            return smooth(Math.max(0, age) / (float) DIP_NANOS);
        }
        if (age <= REBOUND_NANOS) {
            return 1.0f + (REBOUND - 1.0f) * smooth((age - DIP_NANOS) / (float) (REBOUND_NANOS - DIP_NANOS));
        }
        return REBOUND * (1.0f - smooth((age - REBOUND_NANOS) / (float) (END_NANOS - REBOUND_NANOS)));
    }

    private static float smooth(float progress) {
        return progress * progress * (3.0f - 2.0f * progress);
    }
}
