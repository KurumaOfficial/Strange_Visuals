package dev.kuruma.hooks.gui;

import dev.kuruma.api.gui.CosmeticsView.Bounds;
import java.lang.ref.WeakReference;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;

/** Tags the one GUI avatar to which the cosmetics registry should send its doll render pass. */
public final class CosmeticDoll {

    private static boolean submitting;
    private static boolean turned;
    private static WeakReference<AvatarRenderState> avatar = new WeakReference<>(null);

    private CosmeticDoll() {}

    static void draw(GuiGraphics graphics, Bounds box, LocalPlayer player, int mouseX, int mouseY, boolean back) {
        int scale = Math.max(12, Math.min((box.height() - 22) / 3, (box.width() - 6) * 2 / 3));
        submitting = true;
        turned = back;
        try {
            InventoryScreen.renderEntityInInventoryFollowsMouse(graphics, box.x(), box.y(), box.right(), box.bottom(),
                scale, 0.08f, mouseX, mouseY, player);
        } finally {
            submitting = false;
        }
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
        if (submitting && turned && state instanceof AvatarRenderState player && isDoll(player)) {
            player.bodyRot += 180;
        }
    }
}
