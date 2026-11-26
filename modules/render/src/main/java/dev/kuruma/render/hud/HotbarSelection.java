package dev.kuruma.render.hud;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.runtime.KurumaRuntime;
import net.minecraft.world.entity.player.Player;

/** Supplies the visual selection position to vanilla and to every hotbar layout. */
public final class HotbarSelection {

    private HotbarSelection() {
    }

    public static float position(Player player, int selectedSlot, float fallback) {
        if (!KurumaRuntime.isReady()) {
            return fallback;
        }
        var motion = KurumaRuntime.services().require(Overrides.class).get(OverrideSlots.INTERFACE_MOTION);
        return motion == null ? fallback : motion.hotbarPosition(player, selectedSlot, fallback);
    }
}
