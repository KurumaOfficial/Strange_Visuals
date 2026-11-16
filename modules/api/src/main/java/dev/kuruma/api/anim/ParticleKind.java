package dev.kuruma.api.anim;

/**
 * The looks of the reference's flat (screen) particles, shared by every burst drawn in the GUI:
 * TargetHud's hit particles and the inventory Trinket's bounce particles. Most are glowing
 * textures; GLYPH and THINGS pick one of a set at random, CUBE and PYRAMID are spinning wireframes
 * and NETWORK2D points are invisible nodes joined by lines.
 */
public enum ParticleKind {
    STARS, HEARTS, BLOOM, GLYPH, THINGS, BLINK, CORON, DOLLAR, FLAME, GEOMETRIC, SNOWFLAKE, LOGO, VIRUS,
    SOUPAPI_OLD, SWORD, CUBE, PYRAMID, NETWORK2D
}
