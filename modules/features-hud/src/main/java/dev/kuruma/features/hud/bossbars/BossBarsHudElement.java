package dev.kuruma.features.hud.bossbars;

import dev.kuruma.api.hud.HudElement;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Objects;

/**
 * Screen-anchored BossBars HUD element.
 *
 * <p>Soup does not allow dragging this element: it is always centred at the top of the screen.</p>
 */
final class BossBarsHudElement implements HudElement {
    static final String ID = "kuruma_features_hud:bossbars";

    private final BossBarsRenderer renderer;

    BossBarsHudElement(BossBarsRenderer renderer) {
        this.renderer = Objects.requireNonNull(renderer, "renderer");
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public void render(GuiGraphics graphics, float partialTick) {
        renderer.render(graphics);
    }
}
