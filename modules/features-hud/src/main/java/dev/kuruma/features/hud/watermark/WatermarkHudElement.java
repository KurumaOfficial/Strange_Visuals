package dev.kuruma.features.hud.watermark;

import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.hud.HudPositionService;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Objects;

/**
 * Draggable Watermark HUD element.
 *
 * <p>The position is loaded when the feature is enabled and defaults to Soup's {@code 10,10}.
 * The renderer owns all hot-path state and does not allocate collections.</p>
 */
final class WatermarkHudElement implements HudElement {
    static final String ID = "kuruma_features_hud:watermark";
    private static final int DEFAULT_X = 10;
    private static final int DEFAULT_Y = 10;

    private final HudPositionService positions;
    private final WatermarkRenderer renderer;
    private final WatermarkState state;

    private int x = DEFAULT_X;
    private int y = DEFAULT_Y;

    WatermarkHudElement(
        HudPositionService positions,
        WatermarkRenderer renderer,
        WatermarkState state
    ) {
        this.positions = Objects.requireNonNull(positions, "positions");
        this.renderer = Objects.requireNonNull(renderer, "renderer");
        this.state = Objects.requireNonNull(state, "state");
    }

    void reloadPosition() {
        HudPosition position = positions.position(ID, DEFAULT_X, DEFAULT_Y);
        x = position.x();
        y = position.y();
    }

    void tick() {
        state.tick();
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
