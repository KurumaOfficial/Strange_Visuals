package dev.kuruma.features.hud.moduleslist;

import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.hud.HudPositionService;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Objects;

/**
 * Draggable ModulesList HUD element.
 *
 * <p>Soup initializes its default X from the current scaled GUI width on the first frame. Kuruma
 * stores the same intent as an anchored negative X: no persisted position means
 * {@code guiWidth - 105}, while a stored position from the HUD editor is used verbatim.</p>
 */
final class ModulesListHudElement implements HudElement {
    static final String ID = "kuruma_features_hud:moduleslist";
    static final int DEFAULT_X = -1;
    static final int DEFAULT_Y = 3;

    private final HudPositionService positions;
    private final ModulesListRenderer renderer;

    private int x = DEFAULT_X;
    private int y = DEFAULT_Y;
    private boolean anchoredRight = true;

    ModulesListHudElement(HudPositionService positions, ModulesListRenderer renderer) {
        this.positions = Objects.requireNonNull(positions, "positions");
        this.renderer = Objects.requireNonNull(renderer, "renderer");
    }

    void reloadPosition() {
        HudPosition position = positions.position(ID, DEFAULT_X, DEFAULT_Y);
        x = position.x();
        y = position.y();
        anchoredRight = x < 0;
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

    boolean anchoredRight() {
        return anchoredRight;
    }

    static int defaultX(int guiWidth) {
        return guiWidth - ModulesListRenderer.DEFAULT_RIGHT_OFFSET;
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public void render(GuiGraphics graphics, float partialTick) {
        int renderX = anchoredRight ? defaultX(graphics.guiWidth()) : x;
        renderer.render(graphics, renderX, y);
    }
}
