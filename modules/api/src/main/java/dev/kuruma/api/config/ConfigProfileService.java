package dev.kuruma.api.config;

import java.util.List;

/**
 * Saved configuration profiles backed by {@code config/kuruma/profiles}.
 *
 * <p>A profile contains every feature setting, enable state, module bind and HUD position. Saving
 * snapshots the live client config; loading applies the profile immediately. Names are stable
 * user-facing identifiers limited to letters, digits, spaces, {@code _} and {@code -}. Implementations
 * are client-thread confined.</p>
 */
public interface ConfigProfileService {
    /** Maximum profile name length. */
    int MAX_NAME_LENGTH = 32;

    /**
     * Returns all profiles, active first and then alphabetically.
     *
     * @return immutable profile snapshot
     */
    List<ConfigProfile> profiles();

    /**
     * Returns the active profile name.
     *
     * @return active profile name, or an empty string when no profile exists
     */
    String activeProfile();

    /**
     * Saves the live config under the given profile name and makes it active.
     *
     * @param name profile name
     * @return {@code true} when the profile was written
     */
    boolean save(String name);

    /**
     * Applies a saved profile to the live config.
     *
     * @param name profile name
     * @return {@code true} when the profile was loaded
     */
    boolean load(String name);

    /**
     * Deletes a saved profile. Deleting the active profile loads the next available profile.
     *
     * @param name profile name
     * @return {@code true} when the profile was deleted
     */
    boolean delete(String name);

    /**
     * Renames a saved profile.
     *
     * @param oldName current profile name
     * @param newName new profile name
     * @return {@code true} when the profile was renamed
     */
    boolean rename(String oldName, String newName);
}
