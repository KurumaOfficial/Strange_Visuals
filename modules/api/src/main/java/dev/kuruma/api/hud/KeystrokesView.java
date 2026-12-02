package dev.kuruma.api.hud;

/**
 * The movement keys, jump and the two mouse buttons as they are held: W, A, S and D in two rows, the
 * mouse buttons under them with their clicks per second, the space bar at the bottom.
 *
 * <p>The animations run in the frame: call {@link #frame} once per frame before reading the rest.
 */
public interface KeystrokesView extends HudView, Style6Blurred {

    /** The keys shown, each in its place on a grid three cells wide. */
    enum Key {
        FORWARD(1, 0, 1), LEFT(0, 1, 1), BACK(1, 1, 1), RIGHT(2, 1, 1),
        /** The left mouse button, half the row. */
        ATTACK(0, 2, 1.5f),
        /** The right mouse button, half the row. */
        USE(1.5f, 2, 1.5f),
        /** The space bar, the whole row. */
        JUMP(0, 3, 3);

        /** Column of the left edge and row, in cells; width in cells. */
        public final float column;
        public final int row;
        public final float span;

        Key(float column, int row, float span) {
            this.column = column;
            this.row = row;
            this.span = span;
        }

        /** Whether this is one of the mouse buttons. */
        public boolean mouse() {
            return this == ATTACK || this == USE;
        }
    }

    /** Advances the animations to {@code nowMillis}; call once per frame. */
    void frame(long nowMillis);

    /** How far {@code key} is pressed, 0..1, easing in on a press and out on release. */
    float pressed(Key key);

    /** The short name of the key bound to {@code key}, such as "W"; empty for the space bar. */
    String label(Key key);

    /** Whether the row of mouse buttons shows. */
    boolean mouseButtons();

    /** Whether the mouse buttons show their clicks per second; only with {@link #mouseButtons}. */
    boolean showCps();

    /** Whether the space bar shows. */
    boolean space();

    /** Clicks of a mouse button in the last second, made with no screen open; 0 for the keys. */
    int cps(Key key);

    /** Size of the element, 0.8..2.0. */
    float scale();

    /** Whether {@code key} is shown under the current settings. */
    default boolean shown(Key key) {
        return key.mouse() ? mouseButtons() : key != Key.JUMP || space();
    }

    /** Rows shown: the two of keys, then the mouse buttons and the space bar if they show. */
    default int rows() {
        return 2 + (mouseButtons() ? 1 : 0) + (space() ? 1 : 0);
    }
}
