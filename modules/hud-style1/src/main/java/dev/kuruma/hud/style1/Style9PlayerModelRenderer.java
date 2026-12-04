package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.PlayerModelView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;

/**
 * Style 9's own model (ADR-0437): the reference's "PlayerModel", the player standing in a box of 50 by 80 with no plate
 * behind it, the model's size 35 in it, facing front. The plate is the player's setting (the layout's flat square
 * panel), "follow" tips the head with the player's pitch, and the size setting scales the box and the model together.
 */
final class Style9PlayerModelRenderer implements HudRenderer<PlayerModelView> {

    private static final float BASE_WIDTH = 50;
    private static final float BASE_HEIGHT = 80;
    /** The reference's model size over the height of its box. */
    private static final float MODEL = 35f / BASE_HEIGHT;

    private final Style9Text text;

    Style9PlayerModelRenderer(ClientTheme theme) {
        this.text = new Style9Text(theme);
    }

    @Override
    public void measure(PlayerModelView view, HudBox box) {
        box.size(BASE_WIDTH * view.scale(), BASE_HEIGHT * view.scale());
        box.growLeftOnRightHalf();
        box.fitHorizontally();
    }

    @Override
    public void draw(GuiGraphics graphics, PlayerModelView view, HudBox box) {
        Style1Palette.use(text.theme());
        if (view.background()) {
            Style9Text.plate(graphics, box.x(), box.y(), box.width(), box.height(), box.opacity());
        }
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        int left = Math.round(box.x());
        int top = Math.round(box.y());
        int right = Math.round(box.x() + box.width());
        int bottom = Math.round(box.y() + box.height());
        float centreX = (left + right) / 2f;
        float centreY = (top + bottom) / 2f;
        // The inventory draw turns the model toward a point; the point straight ahead of the face keeps it frontal.
        float lookY = view.follow() ? centreY - 40 - (float) Math.tan(Math.toRadians(player.getXRot())) * 40 : centreY - 40;
        InventoryScreen.renderEntityInInventoryFollowsMouse(graphics, left, top, right, bottom,
            Math.round(box.height() * MODEL), 0.0625f, centreX, lookY, player);
    }
}
