package dev.kuruma.hud.style2;

import dev.kuruma.api.hud.HotBarView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.render.hud.HotBarRenderer;
import dev.kuruma.render.hud.HotbarHighlight;
import dev.kuruma.render.hud.HotbarSelection;
import net.minecraft.client.AttackIndicatorStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/** Slot plates and labels for the style 2 hotbar. */
final class Style2HotBarPaint implements HotBarRenderer.Paint {

    private static final float SLOT = 20;
    private final Kit kit;
    private final Kit.Clock clock = new Kit.Clock();
    private final float[] focus = new float[9];
    private float marker = Float.NaN;

    Style2HotBarPaint(Kit kit) {
        this.kit = kit;
    }

    @Override
    public void slots(GuiGraphics graphics, HotBarView view, HudBox box) {
        kit.update();
        Minecraft minecraft = Minecraft.getInstance();
        int centerX = graphics.guiWidth() / 2;
        int screenHeight = graphics.guiHeight();
        float opacity = box.opacity();
        float x = box.x();
        float y = box.y();
        kit.clientRect(graphics, x, y, box.width(), box.height(), opacity);
        int selected = view.selectedSlot();
        Style2HudLayout layout = kit.layout();
        float frames = layout == Style2HudLayout.MODERN ? clock.frames() : 0;
        if (layout == Style2HudLayout.MODERN) {
            marker = Float.isNaN(marker) ? selected : Kit.lerp(marker, selected, 0.42f, frames);
        }
        float fallback = layout == Style2HudLayout.MODERN ? marker : selected;
        float selectedX = x + 1 + HotbarSelection.position(minecraft.player, selected, fallback) * SLOT;
        if (layout == Style2HudLayout.LEGACY) {
            Kit.round(graphics, selectedX - 1, y, SLOT + 2, 22, 3, Kit.fade(0xD8FFFFFF, opacity));
            Kit.round(graphics, selectedX - 0.5f, y + 0.5f, SLOT + 1, SLOT + 1, 2.5f, kit.main(185, opacity));
            Kit.round(graphics, selectedX, y + 1, SLOT, SLOT, 2, kit.main(95, opacity));
        } else if (layout == Style2HudLayout.MODERN) {
            float indicator = selectedX + SLOT * 0.5f;
            Kit.round(graphics, indicator - 8.5f, y + 2, 17, box.height() - 4, 3, kit.text(33, opacity));
            Kit.round(graphics, indicator - 5, y + box.height() - 3, 10, 1, 0.5f, Kit.with(kit.accent(), 235, opacity));
        } else {
            Kit.round(graphics, selectedX + 1, y + 2, SLOT - 2, box.height() - 4, 1.5f, kit.main(180, opacity));
            Kit.border(graphics, selectedX + 1, y + 2, SLOT - 2, box.height() - 4, 1.5f, 0.65f, kit.text(126, opacity));
        }
        long millis = System.currentTimeMillis();
        for (int i = 0; i < 9; i++) {
            int lift = 0;
            if (layout == Style2HudLayout.MODERN) {
                focus[i] = Kit.lerp(focus[i], i == selected ? 1 : 0, 0.43f, frames);
                lift = Math.round(focus[i] * 4);
            } else if (layout == Style2HudLayout.CLASSIC && i > 0) {
                Kit.round(graphics, x + 1 + i * SLOT, y + 4, 0.65f, box.height() - 8, 0, kit.text(36, opacity));
            }
            var stack = view.slot(i);
            int itemX = centerX - 90 + i * 20 + 2;
            int itemY = screenHeight - 19 - lift;
            Kit.itemWithOverlay(graphics, stack, itemX, itemY);
            HotbarHighlight.draw(graphics, view, stack, itemX, itemY, millis);
            if (view.showBinds()) {
                // The slot's key in the corner, as the hot bar element asks (ADR-0026).
                String bind = view.bind(i);
                if (!bind.isEmpty() && !bind.equalsIgnoreCase("NONE")) {
                    kit.text(graphics, 4, bind.toUpperCase(java.util.Locale.ROOT), centerX - 90 + i * 20 + 2, y + 5.5f,
                        kit.text(190, opacity));
                }
            }
        }
        var offhand = view.offhand();
        if (!offhand.isEmpty()) {
            // The offhand sits on the side of the arm that does not hold the main hand.
            int itemX = view.rightHanded() ? centerX - 117 : centerX + 101;
            kit.clientRect(graphics, itemX - 3, y, 22, 22, opacity);
            Kit.itemWithOverlay(graphics, offhand, itemX, screenHeight - 19);
            HotbarHighlight.draw(graphics, view, offhand, itemX, screenHeight - 19, millis);
        }
        if (minecraft.player != null && minecraft.options.attackIndicator().get() == AttackIndicatorStatus.HOTBAR) {
            float cooldown = minecraft.player.getAttackStrengthScale(0);
            if (cooldown < 1) {
                int attackX = view.rightHanded() ? centerX + 97 : centerX - 113;
                int attackY = screenHeight - 20;
                Kit.round(graphics, attackX, attackY, 18, 18, 3, kit.background(220, opacity));
                int progress = Math.max(0, Math.min(18, (int) (cooldown * 19)));
                if (progress > 0) {
                    Kit.round(graphics, attackX + 4, attackY + 18 - progress, 10, progress, 2, kit.main(210, opacity));
                }
            }
        }
    }

    @Override
    public void statusPanel(GuiGraphics graphics, float x, float y, float width, float height, float opacity) {
        kit.update();
        kit.clientRect(graphics, x, y, width, height, opacity);
    }

    @Override
    public void statusValue(GuiGraphics graphics, String text, float centerX, float baseline, float opacity) {
        kit.text(graphics, 5, text, centerX - kit.width(5, text) / 2, baseline, kit.text(230, opacity));
    }
}
