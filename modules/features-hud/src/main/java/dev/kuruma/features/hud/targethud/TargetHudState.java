package dev.kuruma.features.hud.targethud;

import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.List;

/**
 * Mutable TargetHud state.
 *
 * <p>Client-thread confined. The scale animation runs on wall-clock time; target retention,
 * health interpolation and particles advance once per client tick to match Soup's draggable tick
 * cadence.</p>
 */
final class TargetHudState {
    private static final long HEALTH_ANIMATION_MS = 150L;
    private static final float HEALTH_BAR_WIDTH = 61.0f;

    private Player targetEntity;
    private Player lastTarget;
    private long lastTargetTime;
    private float health;
    private float targetHealth;
    private float animatedHealth;
    private long healthAnimationStart;
    private boolean healthAnimationInitialized;

    private boolean animationInitialized;
    private TargetHudAnimationType animationType = TargetHudAnimationType.DECELERATE;
    private int animationDurationMs = 200;
    private long animationStartMs;
    private float animationFrom;
    private float animationTo;

    private int lastHurtTime;
    private boolean sentParticles;
    private final List<TargetHudParticle> particles = new ArrayList<>();

    Player targetEntity() {
        return targetEntity;
    }

    void targetEntity(Player value) {
        targetEntity = value;
    }

    Player lastTarget() {
        return lastTarget;
    }

    void lastTarget(Player value) {
        lastTarget = value;
    }

    long lastTargetTime() {
        return lastTargetTime;
    }

    void lastTargetTime(long value) {
        lastTargetTime = value;
    }

    float health() {
        return health;
    }

    float targetHealth() {
        return targetHealth;
    }

    float animatedHealth() {
        return animatedHealth;
    }

    int lastHurtTime() {
        return lastHurtTime;
    }

    void lastHurtTime(int value) {
        lastHurtTime = value;
    }

    boolean sentParticles() {
        return sentParticles;
    }

    void sentParticles(boolean value) {
        sentParticles = value;
    }

    List<TargetHudParticle> particles() {
        return particles;
    }

    void resetHealth() {
        health = 0.0f;
        targetHealth = 0.0f;
        animatedHealth = 0.0f;
        healthAnimationInitialized = false;
    }

    /**
     * Clears all target, animation and particle state after a disable/enable cycle.
     */
    void reset() {
        targetEntity = null;
        lastTarget = null;
        lastTargetTime = 0L;
        resetHealth();
        animationInitialized = false;
        animationFrom = 0.0f;
        animationTo = 0.0f;
        animationStartMs = 0L;
        lastHurtTime = 0;
        sentParticles = false;
        particles.clear();
    }

    /**
     * Updates the target health bar source and starts the 150 ms Decelerate transition.
     *
     * @param hp      displayed health including absorption
     * @param maxHp   target maximum health
     * @param nowMs   current wall-clock milliseconds
     */
    void updateHealth(float hp, float maxHp, long nowMs) {
        float next = maxHp <= 0.0f ? 0.0f : hp / maxHp * HEALTH_BAR_WIDTH;
        if (health == 0.0f) {
            health = next;
            targetHealth = next;
            animatedHealth = next;
            return;
        }
        if (Math.abs(targetHealth - next) > 0.1f) {
            targetHealth = next;
            healthAnimationStart = nowMs;
            healthAnimationInitialized = true;
        }
    }

    void tickHealth(long nowMs) {
        if (targetHealth > 0.0f && healthAnimationInitialized) {
            float progress = (nowMs - healthAnimationStart) / (float) HEALTH_ANIMATION_MS;
            float eased = curve(TargetHudAnimationType.DECELERATE, progress);
            animatedHealth = health + (targetHealth - health) * eased;
            animatedHealth = Math.max(2.0f, Math.min(HEALTH_BAR_WIDTH, animatedHealth));
            if (progress >= 1.0f) {
                health = targetHealth;
                healthAnimationInitialized = false;
            }
        } else if (targetHealth <= 0.0f) {
            animatedHealth = health;
        }
    }

    void updateAnimation(
        boolean visible,
        TargetHudAnimationType type,
        int durationMs,
        long nowMs
    ) {
        float next = visible ? 1.0f : 0.0f;
        if (!animationInitialized) {
            animationInitialized = true;
            animationType = type;
            animationDurationMs = Math.max(1, durationMs);
            animationFrom = 0.0f;
            animationTo = next;
            animationStartMs = nowMs;
            return;
        }
        if (type != animationType || durationMs != animationDurationMs) {
            animationFrom = value(nowMs);
            animationType = type;
            animationDurationMs = Math.max(1, durationMs);
            animationStartMs = nowMs;
            animationTo = next;
            return;
        }
        if (next != animationTo) {
            animationFrom = value(nowMs);
            animationTo = next;
            animationStartMs = nowMs;
        }
    }

    /**
     * Returns the current scale/fade animation output.
     *
     * @param nowMs current wall-clock milliseconds
     * @return output in {@code [0, 1]}
     */
    float value(long nowMs) {
        if (!animationInitialized) {
            return 0.0f;
        }
        float progress = (nowMs - animationStartMs) / (float) animationDurationMs;
        float eased = curve(animationType, progress);
        return animationFrom + (animationTo - animationFrom) * eased;
    }

    private static float curve(TargetHudAnimationType type, float progress) {
        float x = Math.max(0.0f, Math.min(1.0f, progress));
        return switch (type) {
            case LINEAR -> x;
            case DECELERATE -> 1.0f - (x - 1.0f) * (x - 1.0f);
            case EASE_IN_OUT -> {
                if (x < 0.5f) {
                    yield 4.0f * x * x * x;
                }
                float f = 2.0f * x - 2.0f;
                yield 1.0f - f * f * f / 2.0f;
            }
        };
    }
}
