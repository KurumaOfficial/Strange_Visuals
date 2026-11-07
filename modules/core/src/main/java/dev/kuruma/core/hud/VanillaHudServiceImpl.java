package dev.kuruma.core.hud;

import dev.kuruma.api.hud.VanillaHudElement;
import dev.kuruma.api.hud.VanillaHudService;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Bit-mask implementation of {@link VanillaHudService}.
 *
 * <p>Reads are a single volatile load; writes are rare lifecycle transitions. The mask can be read
 * from the render thread while a feature toggles on the client thread.</p>
 */
public final class VanillaHudServiceImpl implements VanillaHudService {
    private final AtomicInteger hiddenMask = new AtomicInteger();

    @Override
    public void setHidden(VanillaHudElement element, boolean hidden) {
        Objects.requireNonNull(element, "element");
        int bit = 1 << element.ordinal();
        hiddenMask.updateAndGet(mask -> hidden ? mask | bit : mask & ~bit);
    }

    @Override
    public boolean isHidden(VanillaHudElement element) {
        Objects.requireNonNull(element, "element");
        return (hiddenMask.get() & (1 << element.ordinal())) != 0;
    }
}
