package dev.kuruma.features.hud.targethud;

import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.hud.HudPositionService;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Objects;

/**
 * Draggable TargetHud element.
 *
 * <p>Soup's default position is {@code 10,40}; the persisted editor position overrides it. The
 * element owns no per-frame collections; target and particle state live in the renderer.</p>
 */
final class TargetHudHudElement implements HudElement {
    static final String ID = "kuruma_features_hud:targethud";
    static final int DEFAULT_X = 10;
    static final int DEFAULT_Y = 40;

    private final HudPositionService positions;
    private final TargetHudRenderer renderer;

    private int x = DEFAULT_X;
    private int y = DEFAULT_Y;

    TargetHudHudElement(HudPositionService positions, TargetHudRenderer renderer) {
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

    void tick() {
        renderer.tick();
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
        renderer.render(graphics, x, y, partialTick);
    }
}
