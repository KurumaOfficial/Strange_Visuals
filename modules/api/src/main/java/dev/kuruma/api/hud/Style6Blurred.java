package dev.kuruma.api.hud;

/**
 * Optional background blur carried by a HUD card drawn by style 6's layout: the 2.0 reference's "background
 * blur", a setting of each of its cards (ADR-0382). Other layouts draw their cards with their own finish and leave it.
 */
public interface Style6Blurred {

    /** Whether the card blurs the frame under it. */
    default boolean style6Blur() {
        return false;
    }
}
