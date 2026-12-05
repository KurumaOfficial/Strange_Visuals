package dev.kuruma.hud.style2;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.SaturationView;
import dev.kuruma.render.hud.CachedFormat;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

/**
 * The reference's Saturation HUD: a second row of vanilla food icons ten units above vanilla's,
 * one full icon per two points, and the saturation to one decimal in the game font above its right
 * end, in the chosen colour.
 *
 * <p>Over this style's status bars the reference's row would lie on the food bar; there the
 * saturation is a thin band of this style just above the food bar instead - a client rect with a
 * rounded fill of the number's colour, its length the saturation out of 20 from the right, as the
 * food bar fills - and the number in the style's font past the bar's right end (ADR-0026).
 */
final class SaturationRenderer implements HudRenderer<SaturationView> {
    /** The number, formatted only when it changes (P-10). */
    private static final CachedFormat NUMBER = new CachedFormat(Locale.ROOT, "%.1f");

    private static final Identifier EMPTY = Identifier.withDefaultNamespace("hud/food_empty");
    private static final Identifier HALF = Identifier.withDefaultNamespace("hud/food_half");
    private static final Identifier FULL = Identifier.withDefaultNamespace("hud/food_full");
    private static final Identifier EMPTY_HUNGER = Identifier.withDefaultNamespace("hud/food_empty_hunger");
    private static final Identifier HALF_HUNGER = Identifier.withDefaultNamespace("hud/food_half_hunger");
    private static final Identifier FULL_HUNGER = Identifier.withDefaultNamespace("hud/food_full_hunger");
    /** The food bar of this style's status bars: 81 wide, 43 units up from the bottom. */
    private static final float BAR_WIDTH = 81;
    private static final float BAR_TOP = 43;
    private static final float BAND = 4;
    private static final float BAND_GAP = 1.5f;
    private static final int NUMBER_SIZE = 5;

    private final Kit kit;

    SaturationRenderer(Kit kit) {
        this.kit = kit;
    }

    private static String number(SaturationView view) {
        return NUMBER.of(view.saturation());
    }

    @Override
    public void measure(SaturationView view, HudBox box) {
        var window = Minecraft.getInstance().getWindow();
        int screenHeight = window.getGuiScaledHeight();
        int right = window.getGuiScaledWidth() / 2 + 91;
        if (view.overStatusBars()) {
            float top = screenHeight - BAR_TOP - BAND_GAP - BAND;
            float extra = view.showNumber() ? 3 + kit.width(NUMBER_SIZE, number(view)) : 0;
            box.size(BAR_WIDTH + extra, BAND);
            box.pin(right - BAR_WIDTH, top);
            return;
        }
        int rowY = screenHeight - 39 - 10;
        int top = view.showNumber() ? rowY - 10 : rowY;
        box.size(81, rowY + 9 - top);
        box.pin(right - 81, top);
    }

    @Override
    public void draw(GuiGraphics graphics, SaturationView view, HudBox box) {
        float opacity = box.opacity();
        if (opacity < 0.016f) {
            return;
        }
        if (view.overStatusBars()) {
            band(graphics, view, box, opacity);
            return;
        }
        int white = Math.round(255 * opacity) << 24 | 0xFFFFFF;
        int right = graphics.guiWidth() / 2 + 91;
        int rowY = graphics.guiHeight() - 39 - 10;
        int filled = (int) Math.ceil(view.saturation());
        boolean empty = view.showEmpty();
        if (!empty && filled <= 0) {
            return;
        }
        // Under the Hunger effect vanilla draws its food icons greened; so does the row.
        boolean hunger = view.hunger();
        Identifier emptyIcon = hunger ? EMPTY_HUNGER : EMPTY;
        Identifier halfIcon = hunger ? HALF_HUNGER : HALF;
        Identifier fullIcon = hunger ? FULL_HUNGER : FULL;
        for (int i = 0; i < 10; i++) {
            int x = right - i * 8 - 9;
            int icon = i * 2 + 1;
            if (empty || icon <= filled) {
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, emptyIcon, x, rowY, 9, 9, white);
            }
            if (icon < filled) {
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, fullIcon, x, rowY, 9, 9, white);
            } else if (icon == filled) {
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, halfIcon, x, rowY, 9, 9, white);
            }
        }
        if (view.showNumber()) {
            var font = Minecraft.getInstance().font;
            String text = number(view);
            graphics.drawString(font, text, right - font.width(text), rowY - 10, Kit.fade(view.numberColor(), opacity), true);
        }
    }

    private void band(GuiGraphics graphics, SaturationView view, HudBox box, float opacity) {
        kit.update();
        float x = box.x();
        float y = box.y();
        if (!view.showEmpty() && view.saturation() <= 0) {
            return;
        }
        if (view.showEmpty()) {
            kit.clientRect(graphics, x, y, BAR_WIDTH, BAND, opacity);
        }
        float progress = Math.max(0, Math.min(1, view.saturation() / 20f));
        float width = (BAR_WIDTH - 2) * progress;
        int color = view.numberColor() | 0xFF000000;
        if (width > 0.01f) {
            width = Math.max(width, 2);
            Kit.round(graphics, x + BAR_WIDTH - 1 - width, y + 1, width, BAND - 2, (BAND - 2) / 2, Kit.fade(color, opacity));
        }
        if (view.showNumber()) {
            kit.text(graphics, NUMBER_SIZE, number(view), x + BAR_WIDTH + 3, y + BAND / 2 + 1.8f,
                Kit.fade(view.numberColor(), opacity));
        }
    }
}
