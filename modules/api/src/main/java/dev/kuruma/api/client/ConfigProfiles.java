package dev.kuruma.api.client;

import java.util.List;

/**
 * Named sets of feature settings the player switches between, as the reference's configs. One
 * profile is always active: it follows every change to the features and is saved with the config.
 * Loading another keeps the active one first. There is always at least one profile ("default" on a
 * first start). Names are 1 to {@value #MAX_NAME} letters, digits, {@code _} or {@code -}, unique
 * whatever their case. Client thread.
 */
public interface ConfigProfiles {

    int MAX_NAME = 16;

    /** Every profile, sorted by name whatever its case. */
    List<String> names();

    String active();

    boolean exists(String name);

    /** Whether {@code name} may name a profile. */
    boolean valid(String name);

    /** Saves the current settings as a new profile and makes it active; {@code false} if the name is taken or not valid. */
    boolean create(String name);

    /** Keeps the active profile, then applies {@code name} and makes it active. */
    boolean load(String name);

    /** Deletes a profile, never the last one; deleting the active one loads the first of the others. */
    boolean delete(String name);

    boolean rename(String from, String to);

    /** Called after the list or the active profile changed. */
    void addListener(Runnable listener);

    void removeListener(Runnable listener);
}
