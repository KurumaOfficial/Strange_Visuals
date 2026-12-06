package dev.kuruma.hooks;

/**
 * Whether a player's render snapshot is drawn as a character in place of its model (ADR-0482). Decided when the state
 * is extracted, where the cosmetics doll is still known, and read when the body, armour and cape are submitted.
 */
public interface CharacterRenderState {

    boolean kuruma$character();

    void kuruma$character(boolean character);
}
