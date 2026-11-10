package dev.kuruma.api.social;

import java.util.List;

/**
 * Read-only lookup of players known to use the Kuruma client.
 *
 * <p>The default repository is a local names file; a future presence backend can replace the
 * service without touching the tab-list renderer.</p>
 */
public interface ClientUserService {
    /**
     * Returns whether a player name belongs to a Kuruma client user.
     *
     * @param name player name
     * @return {@code true} when the name is in the client-user list
     */
    boolean isClientUser(String name);

    /**
     * Returns the client-user names.
     *
     * @return immutable name snapshot
     */
    default List<String> clientUsers() {
        return List.of();
    }
}
