package dev.kuruma.features.hud.gps;

import dev.kuruma.api.hud.HudElement;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Objects;

/**
 * Full-screen GPS overlay element.
 */
final class GpsHudElement implements HudElement {
    static final String ID = "kuruma_features_hud:gps";

    private final GpsRenderer renderer;

    GpsHudElement(GpsRenderer renderer) {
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
