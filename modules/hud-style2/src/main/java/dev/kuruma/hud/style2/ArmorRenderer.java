package dev.kuruma.hud.style2;

import dev.kuruma.api.hud.ArmorView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.hud.ArmorStart;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * The reference's armour panel: the four pieces from head to feet, 19 units apart, each damageable
 * one with a thin durability bar under it, light blue when whole, then yellow to green above half
 * and red to yellow below. The plate is placed anywhere; until the user moves it, it starts beside the
 * hotbar on the side of the main hand (ADR-0333). The layout always draws its own plate, so the choice
 * between the client's hotbar and the vanilla one ({@link ArmorView#styledHotbar()}) changes nothing here.
 */
final class ArmorRenderer implements HudRenderer<ArmorView> {

    private static final float WIDTH = 80;
    private static final float HEIGHT = 22;

    private final Kit kit;

    ArmorRenderer(Kit kit) {
        this.kit = kit;
    }

    @Override
    public void measure(ArmorView view, HudBox box) {
        // Upright, the same plate stands on its end.
        box.size(view.vertical() ? HEIGHT : WIDTH, view.vertical() ? WIDTH : HEIGHT);
        var window = Minecraft.getInstance().getWindow();
        start(view, box, window.getGuiScaledWidth(), window.getGuiScaledHeight());
    }

    /** Where the plate starts, once measured: beside the hotbar on the side of the main hand (ADR-0333). */
    void start(ArmorView view, HudBox box, int screenWidth, int screenHeight) {
        box.startAt(ArmorStart.x(screenWidth, view.rightHanded(), box.width()), ArmorStart.y(screenHeight, box.height()));
    }

    @Override
    public void draw(GuiGraphics graphics, ArmorView view, HudBox box) {
        kit.update();
        float opacity = box.opacity();
        boolean column = view.vertical();
        if (view.background()) {
            kit.clientRect(graphics, box.x(), box.y(), column ? HEIGHT : WIDTH, column ? WIDTH : HEIGHT, opacity);
        }
        float itemX = box.x() + 3;
        float itemY = box.y() + 3;
        for (int slot = 0; slot < ArmorView.SLOTS; slot++) {
            // Head first, as the reference; the view counts from the boots.
            ItemStack stack = view.stack(ArmorView.SLOTS - 1 - slot);
            if (!stack.isEmpty()) {
                graphics.renderItem(stack, (int) itemX, (int) itemY);
                if (stack.isDamageableItem()) {
                    int max = stack.getMaxDamage();
                    int percent = max > 0 ? (max - stack.getDamageValue()) * 100 / max : 100;
                    float barY = itemY + 16.5f;
                    Kit.round(graphics, itemX, barY, 16, 1.5f, 0.5f, Kit.fade(0x40000000, opacity));
                    Kit.round(graphics, itemX, barY, 16 * (percent / 100f), 1.5f, 0.5f,
                        Kit.fade(durability(percent), opacity));
                }
            }
            if (column) {
                itemY += 19;
            } else {
                itemX += 19;
            }
        }
    }

    private static int durability(int percent) {
        int clamped = Math.max(0, Math.min(100, percent));
        if (clamped >= 100) {
            return 0xFF8EEAFF;
        }
        if (clamped >= 50) {
            return interpolate(0xFFFFFF55, 0xFF55FF55, (clamped - 50) / 50f);
        }
        return interpolate(0xFFFF5555, 0xFFFFFF55, clamped / 50f);
    }

    /** The reference's interpolate: each channel moved from the first colour towards the second. */
    private static int interpolate(int from, int to, float t) {
        return Kit.mix(from, to, t);
    }
}
