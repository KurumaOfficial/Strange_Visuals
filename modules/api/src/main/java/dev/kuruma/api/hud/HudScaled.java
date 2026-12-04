package dev.kuruma.api.hud;

/**
 * Implemented by the view of a HUD element that the user may draw larger or smaller (the reference's ScoreBoard size,
 * ADR-0433). The host applies the factor to every layout alike: the element's box is measured and placed unscaled, and
 * what its renderer draws is scaled about the box's centre height and the edge of the box that is nearer the side of the
 * screen, so the element stays where it was put.
 */
public interface HudScaled {

    /** The factor to draw at; 1 draws as the layout does. A factor that is not positive is taken as 1. */
    float scale();
}
