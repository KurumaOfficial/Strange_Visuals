package dev.kuruma.api.hud;

/**
 * A short notice with a title and a line under it that fades in and out on its own: the warning
 * that the server has stopped answering, or the greeting after joining. One view for both elements,
 * drawn by one renderer per layout. The fade runs in the frame: call {@link #frame} once per frame
 * before reading the rest.
 */
public interface BannerView extends HudView {

    /** Advances the fade to {@code nowMillis}; call once per frame. */
    void frame(long nowMillis);

    /** How far the notice has appeared, 0..1. */
    float appear();

    /** The first line. */
    String title();

    /** The line under it; empty when there is none. */
    String detail();

    /** How strongly the notice warns, 0..1: the title turns red as it grows. */
    float danger();

    @Override
    default boolean hasContent() {
        return appear() > 0;
    }
}
