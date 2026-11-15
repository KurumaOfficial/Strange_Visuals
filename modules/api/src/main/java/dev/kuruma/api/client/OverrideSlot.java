package dev.kuruma.api.client;

import java.util.Objects;

/**
 * A vanilla value a feature can take over, and the type of the value it is replaced with.
 *
 * <p>A feature writes the slot through {@link Overrides}; the hook that reads the vanilla value reads
 * the slot instead and falls back to vanilla while it is empty. One mechanism serves every
 * override, so a new feature adds a slot here and a hook, never a service of its own (R-05).
 *
 * @param <T> the value type; immutable, so a hook can read it on any frame without copying
 */
public final class OverrideSlot<T> {

    private final String id;
    private final Class<T> type;

    public OverrideSlot(String id, Class<T> type) {
        this.id = Objects.requireNonNull(id, "id");
        this.type = Objects.requireNonNull(type, "type");
    }

    public String id() {
        return id;
    }

    public Class<T> type() {
        return type;
    }

    @Override
    public String toString() {
        return "OverrideSlot[" + id + ']';
    }
}
