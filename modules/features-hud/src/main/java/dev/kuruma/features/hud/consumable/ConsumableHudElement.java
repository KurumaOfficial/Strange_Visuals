package dev.kuruma.features.hud.consumable;

import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.hud.HudPositionService;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Objects;

/**
 * Draggable Consumable HUD element.
 *
 * <p>Soup's default position is {@code 400,200}; the persisted editor position overrides it.</p>
 */
final class ConsumableHudElement implements HudElement {
    static final String ID = "kuruma_features_hud:consumable";
    static final int DEFAULT_X = 400;
    static final int DEFAULT_Y = 200;

    private final HudPositionService positions;
    private final ConsumableRenderer renderer;

    private int x = DEFAULT_X;
    private int y = DEFAULT_Y;

    ConsumableHudElement(HudPositionService positions, ConsumableRenderer renderer) {
        this.positions = Objects.requireNonNull(positions, "positions");
        this.renderer = Objects.requireNonNull(renderer, "renderer");
    }

    void reloadPosition() {
        HudPosition position = positions.position(ID, DEFAULT_X, DEFAULT_Y);
        x = position.x();
        y = position.y();
    }

    void reset() {
        renderer.reset();
    }

    int x() {
        return x;
    }

    int y() {
        return y;
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public void render(GuiGraphics graphics, float partialTick) {
        renderer.render(graphics, x, y);
    }
}
