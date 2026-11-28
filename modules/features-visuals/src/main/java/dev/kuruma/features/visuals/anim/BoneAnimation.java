package dev.kuruma.features.visuals.anim;

/**
 * A clip of bone keyframes, read from any of the model formats the visuals use, as its player
 * sees it: how long it is and whether it starts again at the end. Its time unit is the format's
 * own (ticks for the emote rigs, seconds for the model cosmetics).
 */
public interface BoneAnimation {

    /** The clip's length, in its own time unit. */
    float length();

    /** Whether the clip starts again at its end. */
    boolean loop();

    /** Where the clip is {@code elapsed} after it started: wrapped when it loops, held at its end otherwise. */
    default float time(float elapsed) {
        return loop() && length() > 0.0f ? elapsed % length() : Math.min(elapsed, length());
    }
}
