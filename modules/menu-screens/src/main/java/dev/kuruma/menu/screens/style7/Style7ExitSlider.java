package dev.kuruma.menu.screens.style7;

import dev.kuruma.render.Style7Anim;

/**
 * Style 7's "slide to exit" handle: dragged along its track from 0 to 1. Let go at nine tenths or
 * more it runs on to the end over 160 ms of style 7's standard deceleration and then asks to quit;
 * let go before, it slides back over 320 ms of its emphasized deceleration.
 */
final class Style7ExitSlider {

    static final float QUIT_AT = 0.9f;
    static final float FORWARD_MS = 160.0f;
    static final float BACK_MS = 320.0f;

    private float progress;
    private boolean held;
    private float grabOffset;
    private boolean animating;
    private float from;
    private float to;
    private float duration;
    private long startedAt;
    private boolean quitAfter;

    float progress() {
        return progress;
    }

    /** Whether the handle is held, or running on to quit. */
    boolean held() {
        return held || animating && to == 1.0f;
    }

    /** Takes the handle at {@code x}; its left edge is at {@code handleLeft}. */
    void grab(float x, float handleLeft) {
        held = true;
        animating = false;
        quitAfter = false;
        grabOffset = x - handleLeft;
    }

    /** Moves the held handle to the pointer at {@code x} on a track from {@code trackLeft}, {@code travel} long. */
    void drag(float x, float trackLeft, float travel) {
        progress = Math.clamp((x - grabOffset - trackLeft) / travel, 0.0f, 1.0f);
    }

    void release(long now) {
        held = false;
        if (progress >= QUIT_AT) {
            start(1.0f, FORWARD_MS, true, now);
        } else {
            start(0.0f, BACK_MS, false, now);
        }
    }

    private void start(float target, float millis, boolean quit, long now) {
        from = progress;
        to = target;
        startedAt = now;
        duration = millis;
        quitAfter = quit;
        animating = true;
    }

    /** Moves the animation on to {@code now}; {@code true} once, when the handle has reached the end to quit. */
    boolean update(long now) {
        if (!animating) {
            return false;
        }
        float t = Math.clamp((float) (now - startedAt) / duration, 0.0f, 1.0f);
        float eased = to > from ? Style7Anim.STANDARD_DECELERATE.apply(t) : Style7Anim.EMPHASIZED_DECELERATE.apply(t);
        progress = from + (to - from) * eased;
        if (t < 1.0f) {
            return false;
        }
        progress = to;
        animating = false;
        if (quitAfter) {
            quitAfter = false;
            return true;
        }
        return false;
    }
}
