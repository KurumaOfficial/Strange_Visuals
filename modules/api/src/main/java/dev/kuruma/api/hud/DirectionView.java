package dev.kuruma.api.hud;

/**
 * Where the player faces: the compass name of the heading and the numbers behind it, as one
 * small card. Both parts are built on the client tick.
 */
public interface DirectionView extends HudView {

    /** The compass name, such as "South"; empty when the user turned the name off. */
    String heading();

    /** The angle and the world axis the player looks along, such as "0, +Z". */
    String detail();
}
