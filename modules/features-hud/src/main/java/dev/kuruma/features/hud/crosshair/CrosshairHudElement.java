package dev.kuruma.features.hud.crosshair;

import dev.kuruma.api.hud.HudElement;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Objects;

/**
 * Screen-centered crosshair element.
 *
 * <p>Position is either the GUI center or the dynamic drift state; the element has no persisted
 * position and is non-draggable.</p>
 */
final class CrosshairHudElement implements HudElement {
    static final String ID = "kuruma_features_hud:crosshair";

    private final CrosshairRenderer renderer;

    CrosshairHudElement(CrosshairRenderer renderer) {
        this.renderer = Objects.requireNonNull(renderer, "renderer");
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public void render(GuiGraphics graphics, float partialTick) {
        renderer.render(graphics, partialTick);
    }
}
