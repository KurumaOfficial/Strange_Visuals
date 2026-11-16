package dev.kuruma.core.client;

import dev.kuruma.api.client.InventoryOverlays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gui.GuiGraphics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Runs the inventory overlays in order; one that fails is reported and removed. */
public final class InventoryOverlayDispatcher implements InventoryOverlays {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/inventory-overlays");

    private final List<Overlay> overlays = new CopyOnWriteArrayList<>();

    @Override
    public void add(Overlay overlay) {
        overlays.add(Objects.requireNonNull(overlay, "overlay"));
    }

    @Override
    public void remove(Overlay overlay) {
        overlays.remove(overlay);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, List<Solid> solids) {
        List<Solid> fixed = List.copyOf(solids);
        for (Overlay overlay : overlays) {
            long started = dev.kuruma.core.perf.Timings.start();
            try {
                overlay.render(graphics, mouseX, mouseY, fixed);
            } catch (RuntimeException e) {
                fail(overlay, e);
            }
            dev.kuruma.core.perf.Timings.end("gui/inventory-overlays", started);
        }
    }

    @Override
    public boolean press(double mouseX, double mouseY, int button) {
        boolean taken = false;
        for (Overlay overlay : overlays) {
            try {
                taken |= overlay.press(mouseX, mouseY, button);
            } catch (RuntimeException e) {
                fail(overlay, e);
            }
        }
        return taken;
    }

    @Override
    public void release(double mouseX, double mouseY, int button) {
        for (Overlay overlay : overlays) {
            try {
                overlay.release(mouseX, mouseY, button);
            } catch (RuntimeException e) {
                fail(overlay, e);
            }
        }
    }

    @Override
    public void drag(double mouseX, double mouseY, int button) {
        for (Overlay overlay : overlays) {
            try {
                overlay.drag(mouseX, mouseY, button);
            } catch (RuntimeException e) {
                fail(overlay, e);
            }
        }
    }

    private void fail(Overlay overlay, RuntimeException e) {
        LOGGER.error("An inventory overlay failed and is removed", e);
        overlays.remove(overlay);
    }
}
