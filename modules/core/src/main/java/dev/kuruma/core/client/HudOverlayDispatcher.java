package dev.kuruma.core.client;

import dev.kuruma.api.client.HudOverlays;
import dev.kuruma.core.feature.FeatureFailures;
import net.minecraft.client.gui.GuiGraphics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Draws the features' HUD overlays in the order they were added; a failing one is dropped and its feature reported. */
public final class HudOverlayDispatcher implements HudOverlays {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/hud-overlays");

    private final OwnedListeners<Overlay> overlays;

    public HudOverlayDispatcher(FeatureFailures failures) {
        this.overlays = new OwnedListeners<>(failures, "HUD overlay", LOGGER);
    }

    @Override
    public void add(Overlay overlay) {
        overlays.add(overlay);
    }

    @Override
    public void remove(Overlay overlay) {
        overlays.remove(overlay);
    }

    @Override
    public void render(GuiGraphics graphics) {
        for (Overlay overlay : overlays) {
            long started = dev.kuruma.core.perf.Timings.start();
            try {
                overlay.render(graphics);
            } catch (RuntimeException e) {
                overlays.fail(overlay, e);
            }
            dev.kuruma.core.perf.Timings.end("hud/overlays", started);
        }
    }
}
