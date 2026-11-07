package dev.kuruma.features.hud.targethud;

/**
 * Particle modes in Soup order.
 *
 * <p>Soup's public option name {@code Holo Old} is represented as {@link #LEGACY_LOGO} so no legacy
 * product name enters the Kuruma codebase. Only {@link #STARS} has a ported texture in this task;
 * the remaining modes are selectable but their textures/geometry are separate parity items.</p>
 */
enum TargetHudParticleMode {
    STARS,
    HEARTS,
    BLOOM,
    GLYPH,
    THINGS,
    BLINK,
    CORON,
    DOLLAR,
    FLAME,
    GEOMETRIC,
    SNOWFLAKE,
    LOGO,
    VIRUS,
    LEGACY_LOGO,
    SWORD,
    CUBE,
    PYRAMID,
    NETWORK_2D
}
