package dev.kuruma.core.social;

import dev.kuruma.api.social.FriendService;

import java.util.Objects;
import java.util.UUID;

/**
 * Empty friend list used until friend management lands.
 */
public final class EmptyFriendService implements FriendService {
    @Override
    public boolean isFriend(UUID playerId) {
        Objects.requireNonNull(playerId, "playerId");
        return false;
    }
}
