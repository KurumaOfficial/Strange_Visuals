package dev.kuruma.api.social;

import java.util.List;

/**
 * Mutable friend list exposed to the client command bridge.
 *
 * <p>The read-only {@link FriendService} stays the consumer contract; this interface is only used
 * by the friend-management surface. Implementations are client-thread confined and persist every
 * mutation.</p>
 */
public interface FriendManagementService {
    /**
     * Adds a friend name.
     *
     * @param name player name
     * @return {@code true} when the name was added, {@code false} when it already exists
     */
    boolean addFriend(String name);

    /**
     * Removes a friend name.
     *
     * @param name player name
     * @return {@code true} when the name was removed
     */
    boolean removeFriend(String name);

    /**
     * Removes every friend.
     */
    void clearFriends();

    /**
     * Returns an immutable snapshot of the friend names.
     *
     * @return friend names in insertion order
     */
    List<String> friendNames();
}
