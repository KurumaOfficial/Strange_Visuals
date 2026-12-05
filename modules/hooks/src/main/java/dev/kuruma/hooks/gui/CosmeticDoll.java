package dev.kuruma.hooks.gui;

import dev.kuruma.api.gui.CosmeticsView.Bounds;
import java.lang.ref.WeakReference;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;

/**
 * Draws the player as the cosmetics doll and tags its render state, to which the cosmetics registry sends its doll
 * pass (worn items and the one tried on). The doll faces the viewer, turned by a yaw the menu chooses (ADR-0476).
 */
public final class CosmeticDoll {

    private static boolean submitting;
    private static float yaw;
    private static WeakReference<AvatarRenderState> avatar = new WeakReference<>(null);

    private CosmeticDoll() {}

    /**
     * Draws the player into {@code box}, turned {@code turn} degrees from facing the viewer and {@code zoom} times its
     * fitted size; the box clips it.
     */
    static void draw(GuiGraphics graphics, Bounds box, LocalPlayer player, float turn, float zoom) {
        int fitted = Math.max(12, Math.min((box.height() - 10) * 10 / 27, (box.width() - 6) * 2 / 3));
        int scale = Math.max(8, Math.round(fitted * zoom));
        int centreX = box.x() + box.width() / 2;
        int centreY = box.y() + box.height() / 2;
        submitting = true;
        yaw = turn;
        try {
            // The mouse is put at the box's centre, so the game turns nothing itself; the yaw is added below.
            InventoryScreen.renderEntityInInventoryFollowsMouse(graphics, box.x(), box.y(), box.right(), box.bottom(),
                scale, 0.08f, centreX, centreY, player);
        } finally {
            submitting = false;
        }
    }

    /** Whether the doll is being drawn: the render state made now is the doll's. */
    public static boolean drawing() {
        return submitting;
    }

    public static void capture(EntityRenderState state) {
        if (submitting && state instanceof AvatarRenderState player) {
            avatar = new WeakReference<>(player);
        }
    }

    public static boolean isDoll(AvatarRenderState state) {
        return avatar.get() == state;
    }

    public static void orient(EntityRenderState state) {
        if (submitting && yaw != 0.0f && state instanceof AvatarRenderState player && isDoll(player)) {
            player.bodyRot += yaw;
        }
    }
}
