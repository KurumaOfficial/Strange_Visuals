package dev.kuruma.features.client.hitbubbles;

import dev.kuruma.features.client.animation.ThreeStageAnimation;
import net.minecraft.world.phys.Vec3;

/**
 * One active hit bubble.
 */
final class HitBubble {
    private static final float FRAME_SECONDS = 1.0f / 60.0f;
    private static final float MAX_DELTA_SECONDS = 0.1f;

    private final Vec3 pos;
    private final float yaw;
    private final float pitch;
    private final long startMs;
    private final ThreeStageAnimation animation;
    private final float angularVelocity;
    private float rotationAngle;
    private long lastUpdateMs;

    HitBubble(
        Vec3 pos,
        float yaw,
        float pitch,
        long nowMs,
        ThreeStageAnimation animation,
        float angularVelocity
    ) {
        this.pos = pos;
        this.yaw = yaw;
        this.pitch = pitch;
        this.startMs = nowMs;
        this.lastUpdateMs = nowMs;
        this.animation = animation;
        this.angularVelocity = angularVelocity;
    }

    Vec3 pos() {
        return pos;
    }

    float yaw() {
        return yaw;
    }

    float pitch() {
        return pitch;
    }

    float rotationAngle() {
        return rotationAngle;
    }

    ThreeStageAnimation animation() {
        return animation;
    }

    double elapsedSeconds(long nowMs) {
        return (nowMs - startMs) / 1000.0;
    }

    boolean finished(long nowMs) {
        return animation.finished(elapsedSeconds(nowMs));
    }

    void update(long nowMs, float rotateSpeed) {
        double elapsed = elapsedSeconds(nowMs);
        float delta = Math.min(
            MAX_DELTA_SECONDS,
            Math.max(0.0f, (nowMs - lastUpdateMs) / 1000.0f)
        );
        lastUpdateMs = nowMs;
        float stageFactor = animation.stage(elapsed) == ThreeStageAnimation.Stage.DISAPPEAR
            ? (float) (1.0 - animation.disappearProgress(elapsed))
            : 1.0f;
        float normalizedDelta = delta / FRAME_SECONDS;
        rotationAngle -= angularVelocity * normalizedDelta * rotateSpeed * stageFactor;
    }
}
