package dev.kuruma.api.hud;

/**
 * The way to a waypoint: an arrow turning towards it (at a point above the crosshair, or circling
 * the crosshair) and a marker where it lies on screen, each with the distance if wanted.
 */
public interface GpsView extends HudView {

    enum Anchor { POINT, CROSSHAIR }

    enum DistanceAt { ARROW, LOCATION_ICON }

    enum TextPlace { ABOVE, FOLLOW, BOTTOM }

    /** Whether there is a waypoint. */
    boolean active();

    /** Whether the arrow shows (first person only). */
    boolean arrowShown();

    Anchor anchor();

    boolean outlineArrow();

    float arrowSize();

    /** The arrow's distance from the crosshair in crosshair mode, already including the sprint swell. */
    float radius();

    /** Degrees to turn the arrow clockwise from straight up. */
    float arrowAngle();

    boolean markerShown();

    float markerSize();

    /** The waypoint on screen, in GUI units, when it is in front of the camera; else NaN. */
    float markerX();

    float markerY();

    boolean distanceShown();

    DistanceAt distanceAt();

    TextPlace textPlace();

    int distanceColor();

    /** Horizontal distance to the waypoint in blocks. */
    float distance();

    @Override
    default boolean hasContent() {
        return active();
    }
}
