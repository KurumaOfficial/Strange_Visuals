package dev.kuruma.api.client;

/** A held optical zoom shared by the world, hand and screen projection. */
public interface ZoomCamera {

    /** Advances the transition once at the beginning of the level render. */
    void prepareFrame();

    /** The multiplier for the current frame, including the release transition. */
    float factor();

    /** Handles a vertical scroll while the zoom key controls the view. */
    boolean scroll(double delta);
}
