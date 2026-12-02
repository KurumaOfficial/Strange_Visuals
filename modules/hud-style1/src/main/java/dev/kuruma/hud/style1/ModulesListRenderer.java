package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.ModulesListView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.hud.WidestText;
import java.util.HashMap;
import java.util.Map;
import java.util.function.ToDoubleFunction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's ModulesList: a pill per line, longest first, sliding in from the near edge as
 * it fades in and gliding to its new row when the order changes, with an accent strip along the
 * edge of the screen it is closer to. With the category icons setting on, each line starts with its category's icon
 * (ADR-0356).
 *
 * <p>In style 9 ({@code reference}) the lines read as the reference's bare text (ADR-0398): without a gradient the text
 * has the colour the theme gives the style's HUD text, with a soft shadow under it.
 */
final class ModulesListRenderer implements HudRenderer<ModulesListView> {

    private static final float SIZE = 15;
    private static final float LINE = 12;
    private static final float PADDING = 4;
    private static final float STRIP = 2.5f;

    private static final ToDoubleFunction<String> WIDTH = name -> HudKit.boldWidth(SIZE, name);

    private final ClientTheme theme;
    /** Where each line is, in units from the element's top: the row it glides to, by the line's key. */
    private Map<String, float[]> rows = new HashMap<>();
    private Map<String, float[]> following = new HashMap<>();
    private final WidestText widest = new WidestText();
    private int[] order = new int[16];
    private float[] widths = new float[16];
    private long lastFrame;

    private final boolean reference;

    ModulesListRenderer(ClientTheme theme) {
        this(theme, false);
    }

    ModulesListRenderer(ClientTheme theme, boolean reference) {
        this.theme = theme;
        this.reference = reference;
    }

    @Override
    public void measure(ModulesListView view, HudBox box) {
        long now = System.currentTimeMillis();
        int visible = 0;
        for (int i = 0; i < view.size(); i++) {
            if (view.appear(i, now) >= 0.01f) {
                visible++;
            }
        }
        if (visible == 0) {
            box.size(HudKit.boldWidth(SIZE, view.placeholder()) + 10, 16);
        } else {
            box.size(widest.of(view.candidates(), Style1Palette.look(), WIDTH) + PADDING * 2 + (view.sideLine() ? STRIP : 0)
                + CategoryIcons.lead(CategoryIcons.shown(view.categoryIcons())), visible * LINE);
        }
    }

    /**
     * Puts the lines that show (appear 0.01 or more) into {@link #order}, longest first or with most settings first,
     * lines as long as each other keeping the order they have; their widths go to {@link #widths} in the same places.
     * An insertion sort on the arrays, so a frame measures each name once and allocates nothing (ADR-0322).
     *
     * @return how many lines show
     */
    int arrange(ModulesListView view, long now) {
        int count = 0;
        for (int i = 0; i < view.size(); i++) {
            if (view.appear(i, now) >= 0.01f) {
                if (count == order.length) {
                    order = java.util.Arrays.copyOf(order, count * 2);
                    widths = java.util.Arrays.copyOf(widths, count * 2);
                }
                order[count] = i;
                widths[count] = HudKit.boldWidth(SIZE, view.name(i));
                count++;
            }
        }
        boolean bySettings = view.sortMode() != ModulesListView.SortMode.LENGTH;
        for (int i = 1; i < count; i++) {
            int index = order[i];
            float width = widths[i];
            int settings = bySettings ? view.settingCount(index) : 0;
            int j = i - 1;
            while (j >= 0 && (bySettings ? view.settingCount(order[j]) < settings : widths[j] < width)) {
                order[j + 1] = order[j];
                widths[j + 1] = widths[j];
                j--;
            }
            order[j + 1] = index;
            widths[j + 1] = width;
        }
        return count;
    }

    int[] order() {
        return order;
    }

    float[] widths() {
        return widths;
    }

    @Override
    public void draw(GuiGraphics graphics, ModulesListView view, HudBox box) {
        Style1Palette.use(theme);
        long now = System.currentTimeMillis();
        long nanos = System.nanoTime();
        float frameTicks = lastFrame == 0 ? 1 : Math.min(20, (nanos - lastFrame) / 50_000_000f);
        lastFrame = nanos;
        float opacity = box.opacity();

        int count = arrange(view, now);
        if (count == 0) {
            rows.clear();
            String text = view.placeholder();
            if (view.showBackground()) {
                HudKit.panel(graphics, box.x(), box.y(), HudKit.boldWidth(SIZE, text) + 10, 16, 3, 3, 3, 3,
                    Style1Palette.rect(0.7f), opacity);
            }
            HudKit.boldText(graphics, SIZE, text, box.x() + 5, box.y() + 5.5f, Argb.fade(Style1Palette.text(1), opacity));
            return;
        }
        float step = 1 - (float) Math.pow(0.7, frameTicks);
        following.clear();
        for (int row = 0; row < count; row++) {
            String key = view.key(order[row]);
            float[] y = rows.get(key);
            if (y == null) {
                y = new float[1];
            }
            y[0] = y[0] + (row * LINE - y[0]) * step;
            following.put(key, y);
        }
        Map<String, float[]> placed = rows;
        rows = following;
        following = placed;

        int screenWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        boolean right = box.x() > screenWidth / 2f;
        boolean strip = view.sideLine();
        // The category icon in front of the name, when the setting asks for it (ADR-0356).
        float lead = CategoryIcons.lead(CategoryIcons.shown(view.categoryIcons()));
        float total = box.width();
        int accent = Style1Palette.accent(theme);
        for (int row = 0; row < count; row++) {
            int index = order[row];
            String name = view.name(index);
            float progress = view.appear(index, now);
            float alpha = progress * opacity;
            float textWidth = widths[row];
            float background = textWidth + PADDING * 2 + lead;
            float lineWidth = background + (strip ? STRIP : 0);
            float y = box.y() + rows.get(view.key(index))[0];
            float backgroundX;
            float stripX;
            if (right) {
                backgroundX = box.x() + total - lineWidth + (strip ? STRIP - 0.4f : 0);
                stripX = box.x() + total - STRIP;
            } else {
                backgroundX = box.x() + (strip ? STRIP - 2.1f : 0);
                stripX = box.x();
            }
            float slide = (1 - progress) * 20 * (right ? 1 : -1);
            graphics.pose().pushMatrix();
            graphics.pose().translate(slide, 0);
            if (view.showBackground()) {
                HudKit.panel(graphics, backgroundX, y, background, LINE, 3, 3, 3, 3, Style1Palette.rect(0.7f), alpha);
            }
            int lineColor = accent;
            if (strip) {
                lineColor = view.gradientSideLine() ? HudKit.fade(accent, now, row * 20) : accent;
                Draw.rect(graphics, stripX, y, STRIP, LINE + 0.45f, Argb.fade(lineColor, alpha));
            }
            int textColor;
            if (view.gradientText()) {
                textColor = view.gradientSideLine() ? lineColor : HudKit.fade(accent, now, row * 70);
            } else {
                textColor = reference ? theme.style9Colors().hudText() : Style1Palette.text(1);
            }
            if (lead > 0) {
                CategoryIcons.draw(graphics, view.category(index), backgroundX + PADDING, y + (LINE - CategoryIcons.SIZE) / 2,
                    Argb.fade(textColor, alpha));
            }
            if (reference) {
                HudKit.boldText(graphics, SIZE, name, backgroundX + PADDING + lead + 0.5f, y + 4.5f,
                    Argb.fade(0xFF000000, alpha * 0.6f));
            }
            HudKit.boldText(graphics, SIZE, name, backgroundX + PADDING + lead, y + 4, Argb.fade(textColor, alpha));
            graphics.pose().popMatrix();
        }
    }
}
