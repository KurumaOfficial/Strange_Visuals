package dev.kuruma.core.client;

import dev.kuruma.api.client.OverrideSlot;
import dev.kuruma.api.client.Overrides;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;

/** The overrides of the running client: one value per slot. Client thread only. */
public final class OverrideRegistry implements Overrides {

    private final Map<OverrideSlot<?>, Object> values = new IdentityHashMap<>();

    @Override
    public <T> void set(OverrideSlot<T> slot, T value) {
        Objects.requireNonNull(slot, "slot");
        values.put(slot, slot.type().cast(Objects.requireNonNull(value, "value")));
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
