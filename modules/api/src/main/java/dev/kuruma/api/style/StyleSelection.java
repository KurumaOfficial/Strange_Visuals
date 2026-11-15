package dev.kuruma.api.style;

import dev.kuruma.api.setting.SelectOption;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * The styles installed for one surface and the one in use.
 *
 * <p>Code that draws every frame should keep the active style in a field and refresh it from a
 * listener instead of calling {@link #active()} per frame.
 *
 * @param <S> the style contract of the surface
 */
public interface StyleSelection<S extends Style> {

    /** Installed styles in registration order. Read-only. */
    List<S> available();

    /** The installed styles as picker options: option id is the style id. Read-only. */
    List<SelectOption> options();

    /** The style in use; empty only when no style module for the surface is installed. */
    Optional<S> active();

    /**
     * Makes the style with this id the active one.
     *
     * @return {@code false} if no such style is installed; the active style is then unchanged
     */
    boolean select(String id);

    /** Listeners hear about changes of the active style made after the client finished starting. */
    void addListener(Consumer<? super S> listener);

    void removeListener(Consumer<? super S> listener);
}
