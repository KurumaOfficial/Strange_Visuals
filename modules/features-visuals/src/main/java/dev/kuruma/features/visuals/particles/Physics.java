package dev.kuruma.features.visuals.particles;

/** How a particle moves once launched. */
public enum Physics {
    /** Sinks slowly, gravity unchecked. */
    FALL,
    /** Drifts, slowing in every direction, with a faint pull down. */
    FLY,
    /** Rises fast, then slows. */
    EMERGE
}
