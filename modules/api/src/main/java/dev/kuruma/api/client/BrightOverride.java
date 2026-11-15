package dev.kuruma.api.client;

/**
 * Strength of the lightmap brightness boost.
 *
 * <p>Vanilla's gamma option clamps at 1.0, so a stronger boost cannot be expressed through the
 * option itself. This contract carries the value to the lightmap hook, which applies it where
 * vanilla builds the brightness factor. Zero is vanilla, one is the maximum Bright offers.
 */
public interface BrightOverride {

    /** 0 = vanilla gamma, 1 = the maximum boost. */
    float brightness();

    void set(float brightness);
}
