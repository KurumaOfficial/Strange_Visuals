package dev.kuruma.api.social;

import java.util.List;
import java.util.UUID;

/**
 * Read-only friend lookup consumed by client features.
 *
 * <p>The default Kuruma implementation has no friend list yet and therefore reports every player
 * as a non-friend. A future friend-management feature can replace the service without touching
 * consumers.</p>
 */
public interface FriendService {
    /**
     * Returns whether the player with the given UUID is a friend.
     *
     * @param playerId player UUID
     * @return {@code true} when the player is on the friend list
     */
    boolean isFriend(UUID playerId);

    /**
     * Returns whether a player name is on the friend list.
     *
     * <p>Name lookup covers client-side players that are not present in the connection's tab list,
     * such as the fake-player dummy.</p>
     *
     * @param name player name
     * @return {@code true} when the name is on the friend list
     */
    default boolean isFriendName(String name) {
        return false;
    }

    /**
     * Returns the friend names available for text replacement.
     *
     * <p>The default is empty until friend management lands.</p>
     *
     * @return immutable friend-name list
     */
    default List<String> friendNames() {
        return List.of();
    }
}
