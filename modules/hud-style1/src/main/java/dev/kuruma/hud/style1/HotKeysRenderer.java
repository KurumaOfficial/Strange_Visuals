package dev.kuruma.hud.style1;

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
 * feature; in the All mode switched-on features are bold, in the Active mode lines grow in and out. With the category
 * icons setting on, each line starts with its category's icon (ADR-0356).
 */
final class HotKeysRenderer implements HudRenderer<HotKeysView> {

    private static final GuiTexture ICON = GuiTexture.classpath("/assets/kuruma/textures/hud/keys.png");
    private static final float HEADER = 16;
    private static final float PADDING = 5;
    private static final float LINE = 11;
    private static final float TITLE_SIZE = 15;
    private static final float LINE_SIZE = 13;

    private final ClientTheme theme;
    private final boolean style5;

    HotKeysRenderer(ClientTheme theme, boolean style5) {
        this.theme = theme;
        this.style5 = style5;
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
        float lineHeight = style5 ? 13 : LINE;
        float lead = CategoryIcons.lead(CategoryIcons.shown(view.categoryIcons()) && view.icons().visible());
        float width = 80;
        float height = view.showHeader() ? HEADER + 7 : 7;
        for (int i = 0; i < view.size(); i++) {
            if (style5) {
                float line = nameWidth(view, i) + HudKit.width(LINE_SIZE, view.key(i));
                width = Math.max(width, (float) Math.ceil(line + 27 + lead));
            } else {
                String tail = " - " + view.key(i);
                float line = bold(view, i) ? HudKit.boldWidth(LINE_SIZE, view.name(i) + tail)
                    : HudKit.width(LINE_SIZE, view.name(i) + tail);
                width = Math.max(width, (int) (line + 15 + lead));
            }
            float rowHeight = view.activeOnly() ? lineHeight * view.appear(i, now) : lineHeight;
            height += style5 ? (int) rowHeight : rowHeight;
        }
        box.size(width, (int) height);
    }

    @Override
    public void draw(GuiGraphics graphics, HotKeysView view, HudBox box) {
        Style1Palette.use(theme);
        long now = System.currentTimeMillis();
        float x = box.x();
        float y = box.y();
        float width = box.width();
        float height = box.height();
        float opacity = box.opacity();
        int text = Argb.fade(Style1Palette.text(1), opacity);
        if (view.showHeader()) {
            HudKit.headed(graphics, x, y, width, HEADER, height, view.darkenHeader(), opacity);
            HudKit.text(graphics, TITLE_SIZE, "HotKeys", (int) (x + PADDING), (int) (y + 6.5f), text);
            if (view.icons().visible()) {
                Draw.sprite(graphics, ICON, x + width - 12, y + 4, 8, 8,
                    Argb.fade(HudKit.iconColor(view.icons(), theme, now), opacity));
            }
        } else {
            HudKit.panel(graphics, x, y, width, height, 4, 4, 4, 4, Style1Palette.rect(0.7f), opacity);
        }
        float centerX = x + width / 2;
        // The category icon in front of the name, when the setting asks for it and the HUD's icons are on (ADR-0356).
        boolean categories = CategoryIcons.shown(view.categoryIcons()) && view.icons().visible();
        float lead = CategoryIcons.lead(categories);
        float lineHeight = style5 ? 13 : LINE;
        float offset = view.showHeader() ? (int) (HEADER + 7) : 7;
        for (int i = 0; i < view.size(); i++) {
            float lineY = y + offset;
            float scale = view.activeOnly() ? view.appear(i, now) : 1;
            graphics.pose().pushMatrix();
            graphics.pose().translate(centerX, lineY);
            graphics.pose().scale(1, scale);
            graphics.pose().translate(-centerX, -lineY);
            if (categories) {
                CategoryIcons.draw(graphics, view.category(i), x + 6, lineY - 0.5f,
                    Argb.fade(HudKit.iconColor(view.icons(), theme, now), opacity));
            }
            if (bold(view, i)) {
                HudKit.boldText(graphics, LINE_SIZE, view.name(i), x + 6 + lead, lineY + 1, text);
            } else {
                HudKit.text(graphics, LINE_SIZE, view.name(i), x + 6 + lead, lineY + 1, text);
            }
            if (style5) {
                String key = view.key(i);
                float keyWidth = HudKit.width(LINE_SIZE, key);
                float edge = x + width - 6;
                Draw.roundRect(graphics, edge - keyWidth - 8, lineY - 5, keyWidth + 8, 11, 3,
                    Argb.fade(Style1Palette.outline(0.6f, 1), opacity));
                HudKit.text(graphics, LINE_SIZE, key, edge - keyWidth - 4, lineY + 1, text);
            } else {
                HudKit.text(graphics, LINE_SIZE, " - " + view.key(i), x + 6 + lead + nameWidth(view, i), lineY + 1, text);
            }
            graphics.pose().popMatrix();
            offset += view.activeOnly() ? (int) (scale * lineHeight) : lineHeight;
        }
    }
}
