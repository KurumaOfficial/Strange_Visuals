package dev.kuruma.features.hud.playerinfo;

import dev.kuruma.api.hud.HudElement;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Objects;

/**
 * Screen-anchored PlayerInfo HUD element.
 *
 * <p>Soup does not allow dragging this element: X is fixed at 3 and Y is recomputed from the screen
 * height every frame.</p>
 */
final class PlayerInfoHudElement implements HudElement {
    static final String ID = "kuruma_features_hud:playerinfo";

    private final PlayerInfoRenderer renderer;

    PlayerInfoHudElement(PlayerInfoRenderer renderer) {
        this.renderer = Objects.requireNonNull(renderer, "renderer");
    }

    void reset() {
        renderer.reset();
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
