package dev.kuruma.features.client;

import dev.kuruma.api.client.OverrideSlot;
import dev.kuruma.api.client.Overrides;
import java.util.HashMap;
import java.util.Map;

/** Overrides kept in a map, with a count of writes so tests can see needless replacements. */
final class FakeOverrides implements Overrides {

    private final Map<OverrideSlot<?>, Object> values = new HashMap<>();
    int writes;

    @Override
    public <T> void set(OverrideSlot<T> slot, T value) {
        values.put(slot, value);
        writes++;
    }

    @Override
    public void clear(OverrideSlot<?> slot) {
        values.remove(slot);
    }

    @Override
    public <T> T get(OverrideSlot<T> slot) {
        return slot.type().cast(values.get(slot));
    }
}
