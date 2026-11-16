package dev.kuruma.hud.strange.legacy;

import dev.kuruma.api.hud.HotBarView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import net.minecraft.client.AttackIndicatorStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

/**
 * The reference's hotbar: vanilla's bar swapped for a client rect where vanilla's stands, the
 * selected slot framed in white over the theme's main colour, the offhand in its own small rect and
 * the attack indicator as a filling block beside it.
 *
 * <p>The reference left everything else of vanilla's hotbar area alone, and so does this style: the
 * hotbar element takes over the experience bar and level, the held item's name and the action bar,
 * so they are drawn here as vanilla draws them.
 */
final class HotBarRenderer implements HudRenderer<HotBarView> {

    private static final float WIDTH = 182;
    private static final float HEIGHT = 22;
    private static final float SLOT = 20;
    private static final Identifier XP_BACKGROUND = Identifier.withDefaultNamespace("hud/experience_bar_background");
    private static final Identifier XP_PROGRESS = Identifier.withDefaultNamespace("hud/experience_bar_progress");
    private static final int LEVEL_COLOR = 0xFF80FF20;

    private final Kit kit;

    HotBarRenderer(Kit kit) {
        this.kit = kit;
    }

    @Override
    public void measure(HotBarView view, HudBox box) {
        var window = Minecraft.getInstance().getWindow();
        box.size(WIDTH, HEIGHT);
        box.pin(window.getGuiScaledWidth() / 2 - 91, window.getGuiScaledHeight() - 22);
    }

    @Override
    public void draw(GuiGraphics graphics, HotBarView view, HudBox box) {
        kit.update();
        Minecraft minecraft = Minecraft.getInstance();
        float opacity = box.opacity();
        int screenWidth = graphics.guiWidth();
        int screenHeight = graphics.guiHeight();
        int centerX = screenWidth / 2;
        float x = centerX - 91;
        float y = screenHeight - 22;
        kit.clientRect(graphics, x, y, WIDTH, HEIGHT, opacity);
        float selectedX = x + 1 + view.selectedSlot() * SLOT;
        Kit.round(graphics, selectedX - 1, y, SLOT + 2, 22, 3, Kit.fade(0xD8FFFFFF, opacity));
        Kit.round(graphics, selectedX - 0.5f, y + 0.5f, SLOT + 1, SLOT + 1, 2.5f, kit.main(185, opacity));
        Kit.round(graphics, selectedX, y + 1, SLOT, SLOT, 2, kit.main(95, opacity));
        for (int i = 0; i < 9; i++) {
            Kit.itemWithOverlay(graphics, view.slot(i), centerX - 90 + i * 20 + 2, screenHeight - 19);
        }
        if (!view.offhand().isEmpty()) {
            // The offhand sits on the side of the arm that does not hold the main hand.
            int itemX = view.rightHanded() ? centerX - 117 : centerX + 101;
            kit.clientRect(graphics, itemX - 3, y, 22, 22, opacity);
            Kit.itemWithOverlay(graphics, view.offhand(), itemX, screenHeight - 19);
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
        vanilla(graphics, view, minecraft.font, screenWidth, screenHeight);
    }

    /** The parts of vanilla's hotbar area the reference kept: experience, held item name, action bar. */
    private static void vanilla(GuiGraphics graphics, HotBarView view, Font font, int screenWidth, int screenHeight) {
        if (view.survival()) {
            int left = (screenWidth - 182) / 2;
            int top = screenHeight - 24 - 5;
            graphics.blitSprite(RenderPipelines.GUI_TEXTURED, XP_BACKGROUND, left, top, 182, 5);
            int filled = (int) (view.experienceProgress() * 183.0f);
            if (filled > 0) {
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, XP_PROGRESS, 182, 5, 0, 0, left, top, filled, 5);
            }
            if (view.experienceLevel() > 0) {
                Component level = Component.translatable("gui.experience.level", view.experienceLevel());
                int levelX = (screenWidth - font.width(level)) / 2;
                int levelY = screenHeight - 24 - 9 - 2;
                graphics.drawString(font, level, levelX + 1, levelY, 0xFF000000, false);
                graphics.drawString(font, level, levelX - 1, levelY, 0xFF000000, false);
                graphics.drawString(font, level, levelX, levelY + 1, 0xFF000000, false);
                graphics.drawString(font, level, levelX, levelY - 1, 0xFF000000, false);
                graphics.drawString(font, level, levelX, levelY, LEVEL_COLOR, false);
            }
        }
        Component held = view.heldName();
        int heldAlpha = Math.min(255, Math.round(view.heldNameAlpha() * 255));
        if (held != null && heldAlpha > 0) {
            int width = font.width(held);
            int heldY = screenHeight - 59 + (view.survival() ? 0 : 14);
            graphics.drawStringWithBackdrop(font, held, (screenWidth - width) / 2, heldY, width, heldAlpha << 24 | 0xFFFFFF);
        }
        Component message = view.actionBar();
        int messageAlpha = Math.min(255, Math.round(view.actionBarAlpha() * 255));
        if (message != null && messageAlpha > 8) {
            int width = font.width(message);
            graphics.drawStringWithBackdrop(font, message, screenWidth / 2 - width / 2, screenHeight - 68 - 4, width,
                messageAlpha << 24 | 0xFFFFFF);
        }
    }
}
