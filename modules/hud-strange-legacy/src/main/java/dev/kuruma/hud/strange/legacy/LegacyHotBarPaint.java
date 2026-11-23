package dev.kuruma.hud.strange.legacy;

import dev.kuruma.api.hud.HotBarView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.render.hud.HotBarRenderer;
import dev.kuruma.render.hud.HotbarHighlight;
import net.minecraft.client.AttackIndicatorStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/** Slot plates and labels for the Strange Legacy hotbar. */
final class LegacyHotBarPaint implements HotBarRenderer.Paint {

    private static final float SLOT = 20;
    private final Kit kit;
    private final Kit.Clock clock = new Kit.Clock();
    private final float[] focus = new float[9];
    private float marker = Float.NaN;

    LegacyHotBarPaint(Kit kit) {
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
        StrangeHudLayout layout = kit.layout();
        float frames = layout == StrangeHudLayout.MODERN ? clock.frames() : 0;
        if (layout == StrangeHudLayout.LEGACY) {
            float selectedX = x + 1 + selected * SLOT;
            Kit.round(graphics, selectedX - 1, y, SLOT + 2, 22, 3, Kit.fade(0xD8FFFFFF, opacity));
            Kit.round(graphics, selectedX - 0.5f, y + 0.5f, SLOT + 1, SLOT + 1, 2.5f, kit.main(185, opacity));
            Kit.round(graphics, selectedX, y + 1, SLOT, SLOT, 2, kit.main(95, opacity));
        } else if (layout == StrangeHudLayout.MODERN) {
            marker = Float.isNaN(marker) ? selected : Kit.lerp(marker, selected, 0.42f, frames);
            float indicator = x + 1 + (marker + 0.5f) * SLOT;
            Kit.round(graphics, indicator - 8.5f, y + 2, 17, box.height() - 4, 3, kit.text(33, opacity));
            Kit.round(graphics, indicator - 5, y + box.height() - 3, 10, 1, 0.5f, Kit.with(kit.accent(), 235, opacity));
        } else {
            float selectedX = x + 1 + selected * SLOT;
            Kit.round(graphics, selectedX + 1, y + 2, SLOT - 2, box.height() - 4, 1.5f, kit.main(180, opacity));
            Kit.border(graphics, selectedX + 1, y + 2, SLOT - 2, box.height() - 4, 1.5f, 0.65f, kit.text(126, opacity));
        }
        for (int i = 0; i < 9; i++) {
            int lift = 0;
            if (layout == StrangeHudLayout.MODERN) {
                focus[i] = Kit.lerp(focus[i], i == selected ? 1 : 0, 0.43f, frames);
                lift = Math.round(focus[i] * 4);
            } else if (layout == StrangeHudLayout.CLASSIC && i > 0) {
                Kit.round(graphics, x + 1 + i * SLOT, y + 4, 0.65f, box.height() - 8, 0, kit.text(36, opacity));
            }
            Kit.itemWithOverlay(graphics, view.slot(i), centerX - 90 + i * 20 + 2, screenHeight - 19 - lift);
            if (view.highlightItems()) {
                HotbarHighlight.draw(graphics, view.slot(i), centerX - 90 + i * 20 + 2, screenHeight - 19 - lift,
                    System.currentTimeMillis());
            }
            if (view.showBinds()) {
                // The slot's key in the corner, as the hot bar element asks (ADR-0026).
                String bind = view.bind(i);
                if (!bind.isEmpty() && !bind.equalsIgnoreCase("NONE")) {
                    kit.text(graphics, 4, bind.toUpperCase(java.util.Locale.ROOT), centerX - 90 + i * 20 + 2, y + 5.5f,
                        kit.text(190, opacity));
                }
            }
        }
        if (!view.offhand().isEmpty()) {
            // The offhand sits on the side of the arm that does not hold the main hand.
            int itemX = view.rightHanded() ? centerX - 117 : centerX + 101;
            kit.clientRect(graphics, itemX - 3, y, 22, 22, opacity);
            Kit.itemWithOverlay(graphics, view.offhand(), itemX, screenHeight - 19);
            if (view.highlightItems()) {
                HotbarHighlight.draw(graphics, view.offhand(), itemX, screenHeight - 19, System.currentTimeMillis());
            }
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
