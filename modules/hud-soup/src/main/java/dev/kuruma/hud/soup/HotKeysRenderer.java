package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HotKeysView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's HotKeys: a header with the title and a key icon, then "name - key" per bound
 * feature; in the All mode switched-on features are bold, in the Active mode lines grow in and out.
 */
final class HotKeysRenderer implements HudRenderer<HotKeysView> {

    private static final GuiTexture ICON = GuiTexture.classpath("/assets/kuruma/textures/hud/keys.png");
    private static final float HEADER = 16;
    private static final float PADDING = 5;
    private static final float LINE = 11;
    private static final float TITLE_SIZE = 15;
    private static final float LINE_SIZE = 13;

    private final ClientTheme theme;

    HotKeysRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    private static boolean bold(HotKeysView view, int index) {
        return !view.activeOnly() && view.active(index);
    }

    private static float nameWidth(HotKeysView view, int index) {
        return bold(view, index) ? HudKit.boldWidth(LINE_SIZE, view.name(index)) : HudKit.width(LINE_SIZE, view.name(index));
    }

    @Override
    public void measure(HotKeysView view, HudBox box) {
        long now = System.currentTimeMillis();
        float width = 80;
        float height = view.showHeader() ? HEADER + 7 : 7;
        for (int i = 0; i < view.size(); i++) {
            String tail = " - " + view.key(i);
            float line = bold(view, i) ? HudKit.boldWidth(LINE_SIZE, view.name(i) + tail)
                : HudKit.width(LINE_SIZE, view.name(i) + tail);
            width = Math.max(width, (int) (line + 15));
            height += view.activeOnly() ? LINE * view.appear(i, now) : LINE;
        }
        box.size(width, (int) height);
    }

    @Override
    public void draw(GuiGraphics graphics, HotKeysView view, HudBox box) {
        SoupPalette.use(theme.palette());
        long now = System.currentTimeMillis();
        float x = box.x();
        float y = box.y();
        float width = box.width();
        float height = box.height();
        float opacity = box.opacity();
        int text = Argb.fade(SoupPalette.text(1), opacity);
        if (view.showHeader()) {
            int tint = view.darkenHeader() ? SoupPalette.rectDarker(0.9f) : SoupPalette.rect(0.7f);
            HudKit.panel(graphics, x, y, width, HEADER, 4, 4, 0, 0, tint, opacity);
            HudKit.panel(graphics, x, y + HEADER, width, height - HEADER, 0, 0, 4, 4, SoupPalette.rect(0.7f), opacity);
            HudKit.text(graphics, TITLE_SIZE, "HotKeys", (int) (x + PADDING), (int) (y + 6.5f), text);
            if (view.icons().visible()) {
                Draw.sprite(graphics, ICON, x + width - 12, y + 4, 8, 8,
                    Argb.fade(HudKit.iconColor(view.icons(), theme, now), opacity));
            }
        } else {
            HudKit.panel(graphics, x, y, width, height, 4, 4, 4, 4, SoupPalette.rect(0.7f), opacity);
        }
        float centerX = x + width / 2;
        float offset = view.showHeader() ? (int) (HEADER + 7) : 7;
        for (int i = 0; i < view.size(); i++) {
            float lineY = y + offset;
            float scale = view.activeOnly() ? view.appear(i, now) : 1;
            graphics.pose().pushMatrix();
            graphics.pose().translate(centerX, lineY);
            graphics.pose().scale(1, scale);
            graphics.pose().translate(-centerX, -lineY);
            if (bold(view, i)) {
                HudKit.boldText(graphics, LINE_SIZE, view.name(i), x + 6, lineY + 1, text);
            } else {
                HudKit.text(graphics, LINE_SIZE, view.name(i), x + 6, lineY + 1, text);
            }
            HudKit.text(graphics, LINE_SIZE, " - " + view.key(i), x + 6 + nameWidth(view, i), lineY + 1, text);
            graphics.pose().popMatrix();
            offset += view.activeOnly() ? (int) (scale * LINE) : LINE;
        }
    }
}
