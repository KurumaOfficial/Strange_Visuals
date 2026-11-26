package dev.kuruma.hooks;

/** Render snapshot marker for a living model whose visible parts glow. */
public interface BodyGlowRenderState {

    boolean kuruma$bodyGlow();

    void kuruma$bodyGlow(boolean glow);
}
