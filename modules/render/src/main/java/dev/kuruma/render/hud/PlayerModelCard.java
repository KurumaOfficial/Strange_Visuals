package dev.kuruma.render.hud;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.PlayerModelView;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;

/**
 * The player's model card of every layout (ADR-0230): the plate of the layout's design and the
 * model as the inventory screen draws it, facing the viewer. With "follow" the head tips with the
 * player's pitch.
 */
public final class PlayerModelCard implements HudRenderer<PlayerModelView> {

    private static final float BASE_WIDTH = 50;
    private static final float BASE_HEIGHT = 80;

    private final InfoPaint paint;

    /** @param nativeLook the layout's own design, used when the user keeps it */
    public PlayerModelCard(ClientTheme theme, SurfaceLook nativeLook) {
        this.paint = new InfoPaint(theme, nativeLook);
    }

    @Override
    public void measure(PlayerModelView view, HudBox box) {
        paint.resolve();
        box.size(BASE_WIDTH * view.scale(), BASE_HEIGHT * view.scale());
        box.growLeftOnRightHalf();
        box.fitHorizontally();
    }

    @Override
    public void draw(GuiGraphics graphics, PlayerModelView view, HudBox box) {
        paint.resolve();
        float alpha = box.opacity();
        if (view.background()) {
            paint.panel(graphics, box.x(), box.y(), box.width(), box.height(), alpha);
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
        int size = Math.round(box.height() * 0.4f);
        InventoryScreen.renderEntityInInventoryFollowsMouse(graphics, left, top, right, bottom, size, 0.0625f,
            centreX, lookY, player);
    }
}
