package dev.kuruma.api.hud;

import net.minecraft.world.BossEvent;

import java.util.Collection;

/**
 * Read-only access to the client's live boss-bar events.
 *
 * <p>The hooks mixin implements this interface on {@code BossHealthOverlay}; HUD features cast the
 * vanilla overlay to this type and iterate the live map view without copying it.</p>
 */
public interface BossBarSource {
    /**
     * Returns the live boss events in the overlay's iteration order.
     *
     * @return live boss events
     */
    Collection<? extends BossEvent> bossBars();
}
