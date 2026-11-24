package dev.kuruma.render;

import dev.kuruma.api.anim.Style4Curves;
import dev.kuruma.api.client.OverrideSlots.FogValue;
import org.joml.Vector4f;

/** Fades style 4's atmospheric fog in and out over the live vanilla fog. */
public final class AtmosphericFogBlend {

    private static final float TRANSITION_NANOS = 800_000_000.0f;
    private FogValue target;
    private long lastFrame;
    private float progress;
    private float start;
    private float end;

    /** Whether there is an active or fading colour and distance override. */
    public boolean active() {
        return target != null;
    }

    /** Drops the transition across worlds or when an effect or fluid supplies the fog. */
    public void reset() {
        target = null;
        lastFrame = 0L;
        progress = 0.0f;
    }

    /** Updates the output and the vanilla colour in place. Returns false once the blend is empty. */
    public boolean apply(FogValue requested, long now, Vector4f color, float environmentalStart,
                         float environmentalEnd, float renderStart, float renderEnd) {
        if (requested == null && target == null) {
            return false;
        }
        float dt = target == null ? 0.0f : (now - lastFrame) / TRANSITION_NANOS;
        lastFrame = now;
        if (requested != null) {
            target = requested;
            progress = Math.min(1.0f, progress + dt);
        } else {
            progress = Math.max(0.0f, progress - dt);
        }
        if (progress <= 0.0f) {
            if (requested == null) {
                reset();
            }
            return false;
        }

        float mix = Style4Curves.easeInOutCubic(progress);
        float baseEnd = Math.min(environmentalEnd, renderEnd);
        float baseStart = Math.min(Math.min(environmentalStart, renderStart), baseEnd);
        float targetEnd = Math.min(baseEnd, target.distance());
        float targetStart = Math.min(Math.min(target.start(), baseStart), targetEnd);
        start = lerp(baseStart, targetStart, mix);
        end = lerp(baseEnd, targetEnd, mix);
        int argb = target.color();
        float tint = (argb >>> 24) / 255.0f * mix;
        color.set(lerp(color.x, (argb >> 16 & 255) / 255.0f, tint),
            lerp(color.y, (argb >> 8 & 255) / 255.0f, tint),
            lerp(color.z, (argb & 255) / 255.0f, tint), color.w);
        return true;
    }

    /** The blended spherical start distance, in blocks. */
    public float start() {
        return start;
    }

    /** The blended spherical end distance, in blocks. */
    public float end() {
        return end;
    }

    private static float lerp(float from, float to, float t) {
        return t == 1.0f ? to : from + (to - from) * t;
    }
}
