package dev.kuruma.api.hud;

import java.util.List;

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

    /**
     * Strange Visuals' marker, when the feature is set to it: then it is all the element draws, with
     * no arrow and no SOUP marker. {@code null} for SOUP's look.
     */
    default StrangeMarker strangeMarker() {
        return null;
    }

    /**
     * Strange Visuals' GPS marker this frame.
     *
     * @param x the marker's centre in GUI units, already kept inside the screen
     * @param y as {@code x}
     * @param edge whether the waypoint is out of view: the marker is then a small card with the
     *             distance on the screen's edge, in the waypoint's direction
     * @param size the marker's size in GUI units while in view
     * @param color its colour (ARGB) when not painted with a theme
     * @param theme the shader theme it is painted with, or {@code null} for the plain colour
     * @param label the distance to show, in whole blocks
     */
    record StrangeMarker(float x, float y, boolean edge, float size, int color,
                         dev.kuruma.api.anim.StrangeShaderTheme theme, String label) {
    }

    /** Named points visible from the camera, independent of the single GPS target. */
    default List<WaypointHint> waypoints() {
        return List.of();
    }

    /** The point's heading in radians, radius in GUI units and appearance in the compass. */
    record WaypointHint(float heading, float radius, int arrowColor, int textColor, String label, boolean shaded) {
    }

    @Override
    default boolean hasContent() {
        return active() || !waypoints().isEmpty();
    }
}
