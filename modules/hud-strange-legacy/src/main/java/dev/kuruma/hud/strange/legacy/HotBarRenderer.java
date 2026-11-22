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
 *
 * <p>The hotbar element's "bars" mode hides vanilla's hearts and food; the reference had no such
 * mode, so this style draws the bars its own way: client rects with a rounded fill in the bar's
 * colour and the value in the middle - health and armour on the left, food and air on the right.
 */
final class HotBarRenderer implements HudRenderer<HotBarView> {

    private static final float WIDTH = 182;
    private static final float HEIGHT = 22;
    private static final float SLOT = 20;
    private static final Identifier XP_BACKGROUND = Identifier.withDefaultNamespace("hud/experience_bar_background");
    private static final Identifier XP_PROGRESS = Identifier.withDefaultNamespace("hud/experience_bar_progress");
    private static final int LEVEL_COLOR = 0xFF80FF20;

    private final Kit kit;
    private final Kit.Clock clock = new Kit.Clock();
    private float health = Float.NaN;
    private float absorption;
    private float armor;
    private float food;
    private float air;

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
        if (view.showSlots()) {
            float x = centerX - 91;
            float y = screenHeight - 22;
            kit.clientRect(graphics, x, y, WIDTH, HEIGHT, opacity);
            float selectedX = x + 1 + view.selectedSlot() * SLOT;
            Kit.round(graphics, selectedX - 1, y, SLOT + 2, 22, 3, Kit.fade(0xD8FFFFFF, opacity));
            Kit.round(graphics, selectedX - 0.5f, y + 0.5f, SLOT + 1, SLOT + 1, 2.5f, kit.main(185, opacity));
            Kit.round(graphics, selectedX, y + 1, SLOT, SLOT, 2, kit.main(95, opacity));
            for (int i = 0; i < 9; i++) {
                Kit.itemWithOverlay(graphics, view.slot(i), centerX - 90 + i * 20 + 2, screenHeight - 19);
                if (view.showBinds()) {
                    // The slot's key in the corner, as the hot bar element asks (ADR-0026).
                    String bind = view.bind(i);
                    if (!bind.isEmpty() && !bind.equalsIgnoreCase("NONE")) {
                        Kit.text(graphics, 4, bind.toUpperCase(java.util.Locale.ROOT), centerX - 90 + i * 20 + 2, y + 5.5f,
                            kit.text(190, opacity));
                    }
                }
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
        }

        boolean bars = view.statusMode() == HotBarView.StatusMode.BARS && view.survival();
        vanilla(graphics, view, minecraft.font, screenWidth, screenHeight, !(bars && view.experienceBar()));
        float frames = clock.frames();
        if (bars) {
            bars(graphics, view, centerX, screenHeight, opacity, frames);
            if (view.experienceBar()) {
                experience(graphics, view, centerX, screenHeight, opacity);
            }
        }
    }

    private void bars(GuiGraphics graphics, HotBarView view, int centerX, int screenHeight, float opacity, float frames) {
        if (Float.isNaN(health)) {
            health = view.health();
            absorption = view.absorption();
            armor = view.armor();
            food = view.food();
            air = view.air();
        }
        health = Kit.lerp(health, view.health(), 0.2f, frames);
        absorption = Kit.lerp(absorption, view.absorption(), 0.2f, frames);
        armor = Kit.lerp(armor, view.armor(), 0.2f, frames);
        food = Kit.lerp(food, view.food(), 0.2f, frames);
        air = Kit.lerp(air, view.air(), 0.2f, frames);
        float left = centerX - 91;
        float right = centerX + 91 - 81;
        float y = screenHeight - 43;
        boolean text = view.barsText();
        boolean glow = view.barsGlow();
        bar(graphics, left, y, Math.min(health / view.maxHealth(), 1), false, 0xFFFF5555, opacity, glow);
        if (absorption > 0) {
            float max = view.maxAbsorption() > 0 ? view.maxAbsorption() : 20;
            fill(graphics, left, y, Math.min(absorption / max, 1), false, 0xFFFFDD33, opacity, glow);
        }
        label(graphics, text, oneDecimal(view.health() + view.absorption()), left, y, opacity);
        if (view.armor() > 0) {
            bar(graphics, left, y - 15, Math.min(armor / 20, 1), false, 0xFF66AAFF, opacity, glow);
            label(graphics, text, Integer.toString(Math.round(view.armor())), left, y - 15, opacity);
        }
        bar(graphics, right, y, Math.min((food + view.saturation()) / 40, 1), true, 0xFFFFAA33, opacity, glow);
        label(graphics, text, Integer.toString(Math.round(view.food() + view.saturation())), right, y, opacity);
        if (view.air() < view.maxAir()) {
            bar(graphics, right, y - 15, Math.min(air / view.maxAir(), 1), true, 0xFF33CCFF, opacity, glow);
            label(graphics, text, Integer.toString(Math.round(view.air())), right, y - 15, opacity);
        }
    }

    /** The experience bar in this style, in place of vanilla's, when the element asks for its own. */
    private void experience(GuiGraphics graphics, HotBarView view, int centerX, int screenHeight, float opacity) {
        float x = centerX - 91;
        float y = screenHeight - 29;
        kit.clientRect(graphics, x, y, WIDTH, 5, opacity);
        float width = (WIDTH - 2) * Math.max(0, Math.min(1, view.experienceProgress()));
        if (width > 0.01f) {
            width = Math.max(width, 2);
            if (view.barsGlow()) {
                dev.kuruma.render.Draw.outerShadow(graphics, x + 1, y + 1, width, 3, 1.5f, 4, Kit.fade(0x3355FF55, opacity));
            }
            Kit.round(graphics, x + 1, y + 1, width, 3, 1.5f, Kit.fade(0xFF55FF55, opacity));
        }
    }

    private void bar(GuiGraphics graphics, float x, float y, float progress, boolean fromRight, int color, float opacity,
                     boolean glow) {
        kit.clientRect(graphics, x, y, 81, 9, opacity);
        fill(graphics, x, y, progress, fromRight, color, opacity, glow);
    }

    /** A bar's fill; with glow, a soft halo of its colour round it (ADR-0026). */
    private static void fill(GuiGraphics graphics, float x, float y, float progress, boolean fromRight, int color,
                             float opacity, boolean glow) {
        float width = 79 * Math.max(0, progress);
        if (width > 0.01f) {
            width = Math.max(width, 3);
            float fillX = fromRight ? x + 80 - width : x + 1;
            if (glow) {
                dev.kuruma.render.Draw.outerShadow(graphics, fillX, y + 1, width, 7, 2, 4,
                    Kit.fade(0x33000000 | color & 0xFFFFFF, opacity));
            }
            Kit.round(graphics, fillX, y + 1, width, 7, 2, Kit.fade(color, opacity));
        }
    }

    private void label(GuiGraphics graphics, boolean shown, String text, float x, float y, float opacity) {
        if (shown) {
            Kit.text(graphics, 5, text, x + 81 / 2f - Kit.width(5, text) / 2, y + 6.5f, kit.text(230, opacity));
        }
    }

    private static String oneDecimal(float value) {
        int tenths = Math.round(value * 10);
        return tenths / 10 + "." + Math.abs(tenths % 10);
    }

    /** The parts of vanilla's hotbar area the reference kept: experience, held item name, action bar. */
    private static void vanilla(GuiGraphics graphics, HotBarView view, Font font, int screenWidth, int screenHeight,
                                boolean experienceBar) {
        if (view.survival() && experienceBar) {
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
