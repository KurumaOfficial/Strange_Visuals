package dev.kuruma.render.hud;

import dev.kuruma.api.hud.HotBarView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

/** Draws the hotbar status area and delegates the slot strip to the active style. */
public final class HotBarRenderer implements HudRenderer<HotBarView> {

    /** Draws the style-owned parts of the hotbar and custom status meters. */
    public interface Paint {
        void slots(GuiGraphics graphics, HotBarView view, HudBox box);
        void statusPanel(GuiGraphics graphics, float x, float y, float width, float height, float opacity);
        void statusValue(GuiGraphics graphics, String text, float centerX, float baseline, float opacity);
    }

    private static final float WIDTH = 182;
    private static final float HEIGHT = 22;
    private static final Identifier XP_BACKGROUND = Identifier.withDefaultNamespace("hud/experience_bar_background");
    private static final Identifier XP_PROGRESS = Identifier.withDefaultNamespace("hud/experience_bar_progress");
    private static final int LEVEL_COLOR = 0xFF80FF20;

    private final Paint paint;
    private long lastFrame;
    private float health = Float.NaN;
    private float absorption;
    private float armor;
    private float food;
    private float air;

    public HotBarRenderer(Paint paint) {
        this.paint = paint;
    }

    @Override
    public void measure(HotBarView view, HudBox box) {
        var window = Minecraft.getInstance().getWindow();
        box.size(WIDTH, HEIGHT);
        box.pin(window.getGuiScaledWidth() / 2 - 91, window.getGuiScaledHeight() - 22);
    }

    @Override
    public void draw(GuiGraphics graphics, HotBarView view, HudBox box) {
        Minecraft minecraft = Minecraft.getInstance();
        float opacity = box.opacity();
        int screenWidth = graphics.guiWidth();
        int screenHeight = graphics.guiHeight();
        int centerX = screenWidth / 2;
        if (view.showSlots()) {
            paint.slots(graphics, view, box);
        }

        boolean bars = view.statusMode() == HotBarView.StatusMode.BARS && view.survival();
        vanilla(graphics, view, minecraft.font, screenWidth, screenHeight, !(bars && view.experienceBar()));
        float frames = frames();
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
        health = ease(health, view.health(), 0.2f, frames);
        absorption = ease(absorption, view.absorption(), 0.2f, frames);
        armor = ease(armor, view.armor(), 0.2f, frames);
        food = ease(food, view.food(), 0.2f, frames);
        air = ease(air, view.air(), 0.2f, frames);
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

    /** Experience meter used with the custom status bars. */
    private void experience(GuiGraphics graphics, HotBarView view, int centerX, int screenHeight, float opacity) {
        float x = centerX - 91;
        float y = screenHeight - 29;
        paint.statusPanel(graphics, x, y, WIDTH, 5, opacity);
        float width = (WIDTH - 2) * Math.max(0, Math.min(1, view.experienceProgress()));
        if (width > 0.01f) {
            width = Math.max(width, 2);
            if (view.barsGlow()) {
                Draw.outerShadow(graphics, x + 1, y + 1, width, 3, 1.5f, 4, Argb.fade(0x3355FF55, opacity));
            }
            Draw.insetRect(graphics, x + 1, y + 1, width, 3, 1.5f, 1, Argb.fade(0xFF55FF55, opacity));
        }
    }

    private void bar(GuiGraphics graphics, float x, float y, float progress, boolean fromRight, int color, float opacity,
                     boolean glow) {
        paint.statusPanel(graphics, x, y, 81, 9, opacity);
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
                Draw.outerShadow(graphics, fillX, y + 1, width, 7, 2, 4,
                    Argb.fade(0x33000000 | color & 0xFFFFFF, opacity));
            }
            Draw.insetRect(graphics, fillX, y + 1, width, 7, 2, 1, Argb.fade(color, opacity));
        }
    }

    private void label(GuiGraphics graphics, boolean shown, String text, float x, float y, float opacity) {
        if (shown) {
            paint.statusValue(graphics, text, x + 81 / 2f, y + 6.5f, opacity);
        }
    }

    private float frames() {
        long now = System.nanoTime();
        float elapsed = lastFrame == 0 ? 1 : Math.min(60, (now - lastFrame) / (1_000_000_000f / 60f));
        lastFrame = now;
        return elapsed;
    }

    private static float ease(float from, float target, float perFrame, float frames) {
        float keep = (float) Math.pow(1 - perFrame, frames);
        return target + (from - target) * keep;
    }

    private static String oneDecimal(float value) {
        int tenths = Math.round(value * 10);
        return tenths / 10 + "." + Math.abs(tenths % 10);
    }

    /** The vanilla experience meter, held item name and action bar. */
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
