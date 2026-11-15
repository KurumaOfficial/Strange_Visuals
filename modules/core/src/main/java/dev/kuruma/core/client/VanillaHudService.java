package dev.kuruma.core.client;

import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.VanillaHudElement;
import java.util.concurrent.atomic.AtomicInteger;

/** The hidden-element bitmask: one atomic int, so a hook reads it in a single volatile load. */
public final class VanillaHudService implements VanillaHud {

    private final AtomicInteger hidden = new AtomicInteger();

    @Override
    public void hide(VanillaHudElement element) {
        hidden.getAndUpdate(mask -> mask | bit(element));
    }

    @Override
    public void show(VanillaHudElement element) {
        hidden.getAndUpdate(mask -> mask & ~bit(element));
    }

    @Override
    public boolean isHidden(VanillaHudElement element) {
        return (hidden.get() & bit(element)) != 0;
    }

    private static int bit(VanillaHudElement element) {
        return 1 << element.ordinal();
    }
}
