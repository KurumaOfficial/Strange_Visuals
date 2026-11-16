package dev.kuruma.api.client;

import java.util.List;
import net.minecraft.world.entity.Entity;

/**
 * The player's friends, by player name, kept in the config. As in the reference a name is matched
 * exactly and removed ignoring case. Client thread; listeners are told after every change.
 */
public interface Friends {

    /** The names in the order they were added. Read-only. */
    List<String> names();

    boolean isFriend(String name);

    /** Whether {@code entity} is a player whose name is a friend's. */
    boolean isFriend(Entity entity);

    /** @return {@code false} when the name is blank or already a friend */
    boolean add(String name);

    /** @return {@code false} when no friend has that name */
    boolean remove(String name);

    void clear();

    void addListener(Runnable listener);

    void removeListener(Runnable listener);
}
