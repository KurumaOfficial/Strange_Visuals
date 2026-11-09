package dev.kuruma.features.hud.hotkeys;

import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.hud.HudPositionService;
import net.minecraft.client.gui.GuiGraphics;

import java.util.List;
import java.util.Objects;

/**
 * Draggable HotKeys panel.
 */
final class HotKeysHudElement implements HudElement {
    static final String ID = "kuruma_features_hud:hotkeys";
    static final int DEFAULT_X = 300;
    static final int DEFAULT_Y = 10;

    private final HudPositionService positions;
    private final HotKeysRenderer renderer;
    private final List<HotKeysEntry> entries;
    private int x = DEFAULT_X;
    private int y = DEFAULT_Y;

    HotKeysHudElement(
        HudPositionService positions,
        HotKeysRenderer renderer,
        List<HotKeysEntry> entries
    ) {
        this.positions = Objects.requireNonNull(positions, "positions");
        this.renderer = Objects.requireNonNull(renderer, "renderer");
        this.entries = Objects.requireNonNull(entries, "entries");
    }

    void reloadPosition() {
        HudPosition position = positions.position(ID, DEFAULT_X, DEFAULT_Y);
        x = position.x();
        y = position.y();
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
        renderer.render(graphics, x, y, entries);
    }
}
