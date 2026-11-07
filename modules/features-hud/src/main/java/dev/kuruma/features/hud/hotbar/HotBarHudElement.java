package dev.kuruma.features.hud.hotbar;

import dev.kuruma.api.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Objects;

/**
 * Non-draggable, screen-centered HotBar element.
 *
 * <p>Position is derived from the current GUI size every frame, matching Soup's
 * {@code AbstractDraggable} override. The element is registered only while the feature is
 * enabled.</p>
 */
final class HotBarHudElement implements HudElement {
    static final String ID = "kuruma_features_hud:hotbar";

    private final HotBarState state;
    private final HotBarRenderer renderer;

    HotBarHudElement(HotBarState state, HotBarRenderer renderer) {
        this.state = Objects.requireNonNull(state, "state");
        this.renderer = Objects.requireNonNull(renderer, "renderer");
    }

    void tick() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null) {
            state.tick(minecraft.player);
        }
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public void render(GuiGraphics graphics, float partialTick) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) {
            return;
        }
        int x = HotBarGeometry.panelX(graphics.guiWidth());
        int y = HotBarGeometry.panelY(graphics.guiHeight());
        state.updateSelection(minecraft.player.getInventory().getSelectedSlot());
        renderer.render(graphics, minecraft.player, x, y);
    }
}
