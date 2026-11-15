package dev.kuruma.core.config;

import com.google.gson.JsonObject;

/**
 * A top-level block of the config file owned by a core service rather than by a feature, such as
 * the HUD layout. Registered with {@link ConfigService#addSection} before the file is loaded.
 */
public interface ConfigSection {

    /** Name of the block in the file; must not clash with {@code features} or {@code styles}. */
    String key();

    /** Applies the stored block; {@code stored} is empty when the file has none. */
    void read(JsonObject stored);

    /** Writes the current state into {@code block}, which still holds what was read. */
    void write(JsonObject block);

    /** Remembers {@code changed}, to be called whenever the state changes and must be saved. */
    void listen(Runnable changed);
}
