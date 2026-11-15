package dev.kuruma.core.client;

import dev.kuruma.api.client.HudElement;
import dev.kuruma.api.client.HudRenderer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.gui.GuiGraphics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** The HUD draw list: array iteration per frame, no allocation, failures contained per element. */
public final class HudRendererService implements HudRenderer {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/hud");

    private final List<HudElement> elements = new ArrayList<>();
    private HudElement[] cache = new HudElement[0];

    @Override
    public synchronized void add(HudElement element) {
        Objects.requireNonNull(element, "element");
        if (elements.contains(element)) {
            return;
        }
        elements.add(element);
        rebuild();
    }

    @Override
    public synchronized void remove(HudElement element) {
        if (elements.remove(element)) {
            rebuild();
        }
    }

    @Override
    public void render(GuiGraphics graphics) {
        for (HudElement element : cache) {
            try {
                element.render(graphics);
            } catch (RuntimeException e) {
                LOGGER.error("HUD element '{}' failed to draw", element.id(), e);
            }
        }
    }

    private void rebuild() {
        cache = elements.toArray(new HudElement[0]);
        LOGGER.info("HUD elements: {}", cache.length);
    }
}
