package dev.kuruma.hooks;

import dev.kuruma.api.client.HitColor;

/** The optional hit colour attached to the base model's snapshot. */
public interface HitColorRenderState {

    /** The flash captured when Minecraft extracted this state, or null. */
    HitColor.Flash kuruma$hitColor();

    /** Attaches the flash for the living entity represented by this state. */
    void kuruma$hitColor(HitColor.Flash flash);
}
