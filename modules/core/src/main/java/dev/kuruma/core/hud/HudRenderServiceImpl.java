package dev.kuruma.core.hud;

import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.hud.HudRenderService;
import net.minecraft.client.gui.GuiGraphics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Snapshot-based HUD element registry owned by the core composition root.
 *
 * <p>Registration and removal are synchronized; rendering reads one volatile array without locks or
 * iterators. An element that throws three times consecutively is removed after an explicit error so
 * a broken feature cannot spam the log or the frame.</p>
 */
public final class HudRenderServiceImpl implements HudRenderService {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/hud");
    private static final int MAX_CONSECUTIVE_FAILURES = 3;

    private final Map<String, HudElement> elements = new LinkedHashMap<>();
    private final Map<String, Integer> failures = new ConcurrentHashMap<>();
    private volatile HudElement[] snapshot = new HudElement[0];

    @Override
    public synchronized void register(HudElement element) {
        Objects.requireNonNull(element, "element");
        String id = Objects.requireNonNull(element.id(), "element.id()");
        if (id.isBlank()) {
            throw new IllegalArgumentException("HUD element id must not be blank");
        }
        if (elements.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate HUD element id: " + id);
        }
        elements.put(id, element);
        failures.remove(id);
        publishSnapshot();
    }

    @Override
    public synchronized void unregister(String id) {
        Objects.requireNonNull(id, "id");
        if (elements.remove(id) != null) {
            failures.remove(id);
            publishSnapshot();
        }
    }

    @Override
    public List<HudElement> elements() {
        return List.of(snapshot);
    }

    /**
     * Renders all registered elements in registration order.
     *
     * <p>Allocation-free in the normal path: no iterator, lambda or boxing is used.</p>
     *
     * @param graphics    current GUI graphics
     * @param partialTick game-time partial tick
     */
    public void renderAll(GuiGraphics graphics, float partialTick) {
        HudElement[] current = snapshot;
        for (int i = 0; i < current.length; i++) {
            HudElement element = current[i];
            try {
                element.render(graphics, partialTick);
                failures.remove(element.id());
            } catch (RuntimeException exception) {
                String id = element.id();
                int count = failures.merge(id, 1, Integer::sum);
                LOGGER.error(
                    "HUD element '{}' failed ({}/{})",
                    id,
                    count,
                    MAX_CONSECUTIVE_FAILURES,
                    exception
                );
                if (count >= MAX_CONSECUTIVE_FAILURES) {
                    LOGGER.error("Removing HUD element '{}' after repeated failures", id);
                    unregister(id);
                }
            }
        }
    }

    private void publishSnapshot() {
        snapshot = elements.values().toArray(new HudElement[0]);
    }
}
