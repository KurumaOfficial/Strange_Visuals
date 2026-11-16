package dev.kuruma.api.hud;

/**
 * The watermark: a strip of client and system information.
 *
 * <p>Texts are prepared by the feature on the client tick, so a style reads them during a frame
 * without building strings. {@link #widestText} is what the panel is sized by: the same number of
 * digits, all eights, so the panel does not jitter while a number changes.
 */
public interface WatermarkView extends HudView {

    /** How the parts are laid out. */
    enum Layout {
        /** One panel with separators. */
        MONO,
        /** One panel per part. */
        SPLIT
    }

    /** The parts, in the order they are shown. */
    enum Part {
        ICON, CLIENT_NAME, ROLE, USER, FPS, SERVER_IP, PING, MEMORY, CPU, TIME
    }

    Layout layout();

    /** How the parts' icons are shown. */
    HudIconStyle icons();

    /** Whether the parts sit on a panel. */
    boolean background();

    /** Whether separators use the accent instead of the outline colour. */
    boolean coloredSeparators();

    /** Whether coloured separators fade through the accent colours. */
    boolean separatorGradient();

    /** Whether the user chose to show {@code part}. */
    boolean shows(Part part);

    /** The current text of {@code part}; empty for parts without text. */
    CharSequence text(Part part);

    /** The text {@code part} is sized by. */
    CharSequence widestText(Part part);
}
