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
     * Style 2's marker, when the feature is set to it: then it is all the element draws, with
     * no arrow and no style 1 marker. {@code null} for style 1's look.
     */
    default Style2Marker style2Marker() {
        return null;
    }

    /**
     * Style 2's GPS marker this frame.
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
    record Style2Marker(float x, float y, boolean edge, float size, int color,
                         dev.kuruma.api.anim.Style2ShaderTheme theme, String label) {
    }

    /** Named points visible from the camera, independent of the single GPS target, farthest first. */
    default List<WaypointHint> waypoints() {
        return List.of();
    }

    /**
     * How named points show: {@code STYLE4} as arrows circling the crosshair; {@code STYLE6} as a
     * card standing over the point with its symbol, name and distance in words and a pointer under
     * it; {@code STYLE7} as a panel on the point with a symbol tile, the name, a cube glyph and the
     * distance, and a curved pointer under it. Each layout draws each look in its own design.
     */
    enum WaypointLook { STYLE4, STYLE6, STYLE7 }

    default WaypointLook waypointLook() {
        return WaypointLook.STYLE4;
    }

    /** The size of the card and panel looks, 1 for each look's own size. */
    default float waypointScale() {
        return 1;
    }

    /**
     * Where a named point shows this frame in the card and panel looks.
     *
     * @param out receives x and y in GUI units and, as z, the opacity the point is drawn at (0 to 1),
     *     faded near the player when that is chosen
     * @return {@code false} when the point is not drawn this frame: behind the camera or faded out
     */
    default boolean placeWaypoint(WaypointHint point, org.joml.Vector3f out) {
        return false;
    }

    /**
     * One named point, set each tick.
     *
     * @param heading the bearing in radians, for the compass
     * @param radius the compass radius in GUI units
     * @param arrowColor the point's colour, or the shared one when it has none
     * @param label the compass label: name and whole horizontal metres
     * @param icon the chosen symbol, or {@code null} for the look's plain marker
     * @param distance the card's distance in words, from the player to the card
     * @param meters the panel's whole metres, from the player to the point
     * @param position the point in the world
     */
    record WaypointHint(float heading, float radius, int arrowColor, int textColor, String label, boolean shaded,
                        String name, dev.kuruma.api.client.WaypointIcon icon, String distance, String meters,
                        net.minecraft.world.phys.Vec3 position) {
    }

    @Override
    default boolean hasContent() {
        return active() || !waypoints().isEmpty();
    }
}
