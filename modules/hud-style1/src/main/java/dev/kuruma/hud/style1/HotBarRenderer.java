package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HotBarView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.hud.CachedFormat;
import dev.kuruma.render.hud.HotbarSelection;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

/**
 * The reference's HotBar: a blurred bar with an accent ring gliding to the selected slot, the
 * offhand in its own box, the experience level above, the held item's name and the action bar in
 * pills, and, in the Bars mode, health and armour on the left and food and air on the right.
 */
final class HotBarRenderer implements HudRenderer<HotBarView> {
    /** The bar numbers, formatted only when they change (P-10). */
    private static final CachedFormat HEALTH_TEXT = new CachedFormat(Locale.ROOT, "%.1f");
    private static final CachedFormat ARMOR_TEXT = new CachedFormat(Locale.ROOT, "%.0f");
    private static final CachedFormat FOOD_TEXT = new CachedFormat(Locale.ROOT, "%.0f");
    private static final CachedFormat AIR_TEXT = new CachedFormat(Locale.ROOT, "%.0f");

    private static final float WIDTH = 182;
    private static final GuiTexture HEALTH = GuiTexture.classpath("/assets/kuruma/textures/hud/hotbar/hp.png");
    private static final GuiTexture ARMOR = GuiTexture.classpath("/assets/kuruma/textures/hud/hotbar/armor.png");
    private static final GuiTexture FOOD = GuiTexture.classpath("/assets/kuruma/textures/hud/hotbar/food.png");
    private static final GuiTexture AIR = GuiTexture.classpath("/assets/kuruma/textures/hud/hotbar/air.png");
    private static final int GREEN = 0xFF00FF00;

    private final ClientTheme theme;
    private final boolean style5;
    private float selected = Float.NaN;
    private long lastFrame;
    private float health = Float.NaN;
    private float absorption;
    private float armor;
    private float food;
    private float air;

    HotBarRenderer(ClientTheme theme, boolean style5) {
        this.theme = theme;
        this.style5 = style5;
    }

    @Override
    public void measure(HotBarView view, HudBox box) {
        var window = Minecraft.getInstance().getWindow();
        box.size(WIDTH, 22);
        box.pin((int) ((window.getGuiScaledWidth() - WIDTH) / 2), window.getGuiScaledHeight() - 27);
    }

    @Override
    public void draw(GuiGraphics graphics, HotBarView view, HudBox box) {
        Style1Palette.use(theme);
        long now = System.nanoTime();
        float frameTicks = lastFrame == 0 ? 1 : Math.min(20, (now - lastFrame) / 50_000_000f);
        lastFrame = now;
        float x = box.x();
        float y = box.y();
        Minecraft minecraft = Minecraft.getInstance();
        if (view.showSlots()) {
            long millis = System.currentTimeMillis();
            int slot = view.selectedSlot();
            float target = slot;
            selected = Float.isNaN(selected) ? target : selected + (target - selected) * Math.min(1, frameTicks);

            int radius = style5 ? 8 : 3;
            float slotX = x + HotbarSelection.position(minecraft.player, slot, selected) * 20;
            int accent = Style1Palette.accent(theme);
            HudKit.panel(graphics, x - 0.5f, y - 0.5f, WIDTH + 1, 23, radius, radius, radius, radius,
                Style1Palette.rect(0.7f), 1);
            if (style5) {
                Draw.roundRect(graphics, slotX + 2, y + 1, 18, 20, 5, Argb.fade(accent, 0.2f));
            } else {
                Draw.bordered(graphics, slotX + 1, y + 1, 20, 20, 2.25f, 3, 0, 0, accent);
            }
            for (int i = 0; i < 9; i++) {
                float itemX = x + i * 20 + 2;
                var stack = view.slot(i);
                HudKit.highlightedItem(graphics, view, stack, itemX, y + 2, 1, true, 1, millis);
                if (view.showBinds()) {
                    String bind = view.bind(i);
                    if (!bind.isEmpty() && !bind.equalsIgnoreCase("NONE")) {
                        Draw.text(graphics, FontFamily.INTER_BOLD, 6, bind.toUpperCase(Locale.ROOT), itemX + 1, y + 2 + 2 - 3,
                            Style1Palette.description());
                    }
                }
            }
            if (style5) {
                Draw.roundRect(graphics, slotX + 6, y + 19, 10, 1.5f, 0.75f, accent);
            }
            var offhand = view.offhand();
            if (!offhand.isEmpty()) {
                float offX = x + (view.rightHanded() ? -28 : 198);
                HudKit.panel(graphics, offX - 2.5f, y - 0.5f, 23, 23, radius, radius, radius, radius,
                    Style1Palette.rect(0.7f), 1);
                HudKit.highlightedItem(graphics, view, offhand, offX, y + 2, 1, true, 1, millis);
            }
        }

        int screenWidth = minecraft.getWindow().getGuiScaledWidth();
        int screenHeight = minecraft.getWindow().getGuiScaledHeight();
        if (view.survival()) {
            String level = Integer.toString(view.experienceLevel());
            Draw.centeredText(graphics, FontFamily.INTER_BOLD, 8, level, screenWidth / 2f, y - 9.5f - 3, GREEN);
        }
        overlay(graphics, view.heldName(), view.heldNameAlpha(), screenWidth, screenHeight - 75f, 0);
        overlay(graphics, view.actionBar(), view.actionBarAlpha(), screenWidth, screenHeight - 75f, 17);
        if (view.statusMode() == HotBarView.StatusMode.BARS && view.survival()) {
            bars(graphics, view, screenWidth, screenHeight);
        }
    }

    /** A pill with a message above the hotbar, {@code lift} units higher for the action bar. */
    private static void overlay(GuiGraphics graphics, Component text, float alpha, int screenWidth, float top, float lift) {
        if (text == null || alpha <= 0) {
            return;
        }
        float width = Fonts.width(FontFamily.INTER, 7, text.getVisualOrderText());
        int x = (int) (screenWidth / 2f - width / 2);
        float height = Fonts.lineHeight(FontFamily.INTER, 7) * 2 / 2.15f + 6;
        Draw.frosted(graphics, x - 4, top - 3 - lift, width + 8, height, 2.5f, Argb.fade(Style1Palette.rect(0.7f), alpha));
        Draw.text(graphics, FontFamily.INTER, 7, text.getVisualOrderText(), x, top + 2.5f - lift + (lift > 0 ? 0.5f : 0) - 3,
            Argb.fade(Style1Palette.text(1), alpha));
    }

    private void bars(GuiGraphics graphics, HotBarView view, int screenWidth, int screenHeight) {
        if (Float.isNaN(health)) {
            health = view.health();
            absorption = view.absorption();
            armor = view.armor();
            food = view.food();
            air = view.air();
        }
        health += (view.health() - health) * 0.2f;
        absorption += (view.absorption() - absorption) * 0.2f;
        armor += (view.armor() - armor) * 0.2f;
        food += (view.food() - food) * 0.2f;
        air += (view.air() - air) * 0.2f;
        int width = 81;
        int height = 9;
        int centerX = screenWidth / 2;
        int left = centerX - 91;
        int right = centerX + 91 - width;
        int barY = screenHeight - 55 + 12;
        boolean glow = view.barsGlow();
        boolean text = view.barsText();

        bar(graphics, left, barY, width, height, Math.min(health / view.maxHealth(), 1), false, 0xFFFF3333, 0xFFFF5555, glow);
        if (absorption > 0) {
            float max = view.maxAbsorption() > 0 ? view.maxAbsorption() : 20;
            bar(graphics, left, barY, width, height, Math.min(absorption / max, 1), false, 0xFFFFAA00, 0xFFFFDD33, glow, false);
        }
        label(graphics, text, HEALTH_TEXT.of(view.health() + view.absorption()), left, barY, width, height, 5);
        Draw.sprite(graphics, HEALTH, left + 2, barY + 1.5f, 6, 6, Style1Palette.text(1));
        if (view.armor() > 0) {
            int armorY = barY - 15;
            bar(graphics, left, armorY, width, height, Math.min(armor / 20, 1), false, 0xFF4488FF, 0xFF66AAFF, glow);
            label(graphics, text, ARMOR_TEXT.of(view.armor()), left, armorY, width, height, 4.5f);
            Draw.sprite(graphics, ARMOR, left + 2, armorY + 1.5f, 6, 6, Style1Palette.text(1));
        }
        float totalFood = view.food() + view.saturation();
        bar(graphics, right, barY, width, height, Math.min((food + view.saturation()) / 40, 1), true, 0xFFFF8800, 0xFFFFAA33, glow);
        label(graphics, text, FOOD_TEXT.of(totalFood), right, barY, width, height, 5);
        Draw.sprite(graphics, FOOD, right + width - 8, barY + 1.5f, 6, 6, Style1Palette.text(1));
        if (view.air() < view.maxAir()) {
            int airY = barY - 15;
            bar(graphics, right, airY, width, height, Math.min(air / view.maxAir(), 1), true, 0xFF00AAFF, 0xFF33CCFF, glow);
            label(graphics, text, AIR_TEXT.of(view.air()), right, airY, width, height, 4.5f);
            Draw.sprite(graphics, AIR, right + width - 8, airY + 1.5f, 6, 6, Style1Palette.text(1));
        }
        if (view.experienceBar()) {
            float progress = Math.min(view.experienceProgress(), 1);
            int filled = (int) (182 * progress);
            int expX = centerX - 91;
            int expY = screenHeight - 33;
            if (filled > 0) {
                if (glow) {
                    Draw.shadow(graphics, expX, expY, filled, 4, 2, 3 * pixel(), Argb.fade(0xFF55FF55, 0.2f));
                }
                int start = dark(0xFF00FF00);
                Draw.gradientRect(graphics, expX + 1, expY + 1, filled - 2, 2, 1.5f, 0xFF55FF55, start, 0xFF55FF55, start);
            }
        }
    }

    private static float pixel() {
        return (float) (1.0 / Minecraft.getInstance().getWindow().getGuiScale());
    }

    /** {@code color} with its channels scaled by 0.6, as the reference darkens bar starts. */
    private static int dark(int color) {
        return color & 0xFF000000 | Math.round((color >> 16 & 0xFF) * 0.6f) << 16
            | Math.round((color >> 8 & 0xFF) * 0.6f) << 8 | Math.round((color & 0xFF) * 0.6f);
    }

    private static void bar(GuiGraphics graphics, float x, float y, int width, int height, float progress,
                            boolean fromRight, int start, int end, boolean glow) {
        bar(graphics, x, y, width, height, progress, fromRight, start, end, glow, true);
    }

    private static void bar(GuiGraphics graphics, float x, float y, int width, int height, float progress,
                            boolean fromRight, int start, int end, boolean glow, boolean background) {
        if (background) {
            HudKit.panel(graphics, x, y, width, height, 2, 2, 2, 2, Style1Palette.rect(0.7f), 1);
        }
        int filled = (int) (width * progress);
        if (filled <= 0) {
            return;
        }
        float barX = fromRight ? x + width - filled : x;
        if (glow) {
            Draw.shadow(graphics, barX, y, filled, height, 2, Math.min(8, 10 * pixel()), Argb.fade(end, 0.2f));
        }
        int darkStart = dark(start);
        if (fromRight) {
            Draw.gradientRect(graphics, barX + 1, y + 1, filled - 2, height - 2, 1.5f, darkStart, end, darkStart, end);
        } else {
            Draw.gradientRect(graphics, barX + 1, y + 1, filled - 2, height - 2, 1.5f, end, darkStart, end, darkStart);
        }
    }

    private static void label(GuiGraphics graphics, boolean show, String text, float x, float y, int width, int height,
                              float lift) {
        if (show) {
            Draw.centeredText(graphics, FontFamily.INTER_BOLD, 6, text, x + width / 2f, y + (height - 12) / 2f + lift - 3,
                Style1Palette.text(1));
        }
    }
}
