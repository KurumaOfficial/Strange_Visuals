package dev.kuruma.api.client;

import java.util.List;
import net.minecraft.world.phys.Vec3;

/** Saved GPS points for the client's current world and dimension. Client thread only. */
public interface LocalWaypoints {

    record Scope(String world, String dimension) {
    }

    /**
     * A null colour inherits the GPS arrow colour. A null icon is a point without a chosen symbol,
     * as every point saved before icons existed: each look then shows its own plain marker.
     */
    record Entry(String name, Vec3 position, Integer color, boolean visible, WaypointIcon icon) {

        /** A point without a chosen symbol. */
        public Entry(String name, Vec3 position, Integer color, boolean visible) {
            this(name, position, color, visible, null);
        }
    }

    enum Result { SAVED, DUPLICATE, MISSING, INVALID, UNAVAILABLE }

    /** The current scope, or null outside a world. */
    Scope scope();

    /** An immutable snapshot, including hidden points, in creation order. */
    List<Entry> entries(Scope scope);

    /**
     * Creates a point if original is null. Otherwise replaces that exact entry, including
     * when its name changes. A stale entry or scope is rejected.
     */
    Result save(Scope scope, Entry original, Entry updated);

    /** Removes the exact entry in the current scope. */
    boolean remove(Scope scope, Entry entry);
}
