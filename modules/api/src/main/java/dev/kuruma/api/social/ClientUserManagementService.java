package dev.kuruma.api.social;

import java.util.List;

/**
 * Mutable client-user list exposed to the client command bridge.
 */
public interface ClientUserManagementService {
    /**
     * Adds a client-user name.
     *
     * @param name player name
     * @return {@code true} when the name was added
     */
    boolean addClientUser(String name);

    /**
     * Removes a client-user name.
     *
     * @param name player name
     * @return {@code true} when the name was removed
     */
    boolean removeClientUser(String name);

    /**
     * Removes every client user.
     */
    void clearClientUsers();

    /**
     * Returns an immutable snapshot of the client-user names.
     *
     * @return names in insertion order
     */
    List<String> clientUsers();
}
