package dev.kuruma.api.hud;

/**
 * The music element's view (ADR-0466): the info card's lines plus what the layouts' own players draw - the title and
 * the artist apart, the time as text and as a fraction, whether the track plays, and whether the player is shown
 * opened. Every string is built when the track or the shown second changes, never in the frame; a renderer that only
 * knows {@link InfoCardView} keeps drawing the shared card.
 *
 * <p>Like the info card, call {@link #frame} once per frame before reading the rest.
 */
public interface MusicView extends InfoCardView {

    /** The track's title, cut to a sane length; a placeholder while nothing plays. */
    String title();

    /** The artist, cut to a sane length; empty when the player names none. */
    String artist();

    /** {@code artist - title}, or the title alone: the one-line form of the bare-text layouts. */
    String line();

    /** The position as {@code m:ss}. */
    String elapsed();

    /** The length as {@code m:ss}; empty when the player does not know it (a stream). */
    String length();

    /** The time left as {@code -m:ss}; empty when the length is unknown. */
    String remaining();

    /** How far into the track, 0..1; 0 when the length is unknown. */
    float progress();

    /** Whether the track is playing (not paused). */
    boolean playing();

    /** Whether the layouts' players are shown opened - with controls and the time - rather than as a strip. */
    boolean expanded();

    /** Whether the bare-text layout leads the line with a note sign. */
    boolean notePrefix();
}
