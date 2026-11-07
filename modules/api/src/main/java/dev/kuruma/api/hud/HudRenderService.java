package dev.kuruma.api.hud;

import java.util.List;

/**
 * Registration sink for Kuruma HUD elements.
 *
 * <p>The hooks module owns the Fabric HUD bridge and calls the core renderer once per frame.
 * Features register an element in {@code onEnable} and unregister it in {@code onDisable}; a
 * disabled feature therefore costs zero per-frame work.</p>
 *
 * <p>Client-thread confined. Registration may happen while another element is rendering, so the
 * implementation publishes immutable snapshots.</p>
 */
public interface HudRenderService {
    /**
     * Registers an element.
     *
     * @param element HUD element
     * @throws IllegalArgumentException when the identifier is already registered
     */
    void register(HudElement element);

    /**
     * Unregisters an element.
     *
     * <p>Unknown identifiers are ignored so cleanup remains idempotent.</p>
     *
     * @param id stable element identifier
     */
    void unregister(String id);

    /**
     * Returns an immutable snapshot of the registered elements for diagnostics.
     *
     * @return immutable snapshot
     */
    List<HudElement> elements();
}
