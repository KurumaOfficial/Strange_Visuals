package dev.kuruma.hud.style1;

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
 * Style 2's Saturation HUD, which style 1 does not have: a second row of vanilla food icons
 * just above the food bar, one full icon per two saturation points, and the saturation to one
 * decimal above its right end. Without the empty icons only the filled ones are drawn. It looks like vanilla in every style, so this style draws it for
 * all of them. Over a style's status bars it moves up above the food bar.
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

    /** Above vanilla's food icons, or above the 9-unit status bars that start 43 units up. */
    private static int row(SaturationView view, int screenHeight) {
        return view.overStatusBars() ? screenHeight - 43 - 10 : screenHeight - 39 - 10;
    }

    @Override
    public void measure(SaturationView view, HudBox box) {
        var window = Minecraft.getInstance().getWindow();
        int right = window.getGuiScaledWidth() / 2 + 91;
        int rowY = row(view, window.getGuiScaledHeight());
        int top = view.showNumber() ? rowY - 10 : rowY;
        box.size(81, rowY + 9 - top);
        box.pin(right - 81, top);
    }

    @Override
    public void draw(GuiGraphics graphics, SaturationView view, HudBox box) {
        int alpha = Math.round(255 * box.opacity());
        if (alpha < 4) {
            return;
        }
        int white = alpha << 24 | 0xFFFFFF;
        int right = graphics.guiWidth() / 2 + 91;
        int rowY = row(view, graphics.guiHeight());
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
            String text = NUMBER.of(view.saturation());
            int color = view.numberColor();
            color = Math.round((color >>> 24) * box.opacity()) << 24 | color & 0xFFFFFF;
            graphics.drawString(font, text, right - font.width(text), rowY - 10, color, true);
        }
    }
}
