package dev.kuruma.hud.style2;

import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.ModulesListView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's module list: one client rect per enabled feature with its category's icon and
 * name, the widest first, aligned to the screen side the list sits on. While the layout is edited
 * and nothing is on, a few features stand in, as the reference's preview rows.
 *
 * <p>A line switched off fades over the modules list's own tenth of a second; the reference drops
 * it at once.
 *
 * <p>Every modules list setting works here too (ADR-0026): the order can be by settings count, the
 * backing can be left out, an accent strip can sit on the card's outer edge (still or running), the
 * names can take the accent, and with nothing on the list shows the feature's placeholder line in a
 * card of its own - the reference showed nothing.
 */
final class ModulesListRenderer implements HudRenderer<ModulesListView> {

    private static final float ITEM_HEIGHT = 12.8f;
    private static final float ITEM_STEP = 13.6f;
    private static final float ICON = 7.5f;
    private static final int SIZE = 5;
    private static final float MIN_WIDTH = 60;
    private static final int PREVIEW = 5;
    /** The side strip: its width, and the room it takes on the card's outer edge. */
    private static final float STRIP = 1.5f;
    private static final float STRIP_ROOM = 3;
    /** The icons of the reference's preview rows, by row. */
    private static final FeatureCategory[] PREVIEW_ICONS = {
        FeatureCategory.VISUALS, FeatureCategory.CLIENT, FeatureCategory.WORLD, FeatureCategory.OTHER, FeatureCategory.HUD};

    private final Kit kit;
    private int[] order = new int[16];
    private float[] widths = new float[16];
    private int[] counts = new int[16];
    private int count;
    private boolean preview;
    private boolean placeholder;
    /** Whether the lines carry their category's icon (the layout's own look, unless the setting says otherwise; ADR-0356). */
    private boolean icons = true;

    ModulesListRenderer(Kit kit) {
        this.kit = kit;
    }

    /** What the category icon takes in front of the name: 10 of the 24 units a card adds to its name's width. */
    private static final float ICON_LEAD = 10;

    private float cardWidth(String name) {
        return kit.width(SIZE, name) + (icons ? 24 : 24 - ICON_LEAD);
    }

    @Override
    public void measure(ModulesListView view, HudBox box) {
        long now = System.currentTimeMillis();
        icons = view.categoryIcons().shown(true);
        float strip = view.sideLine() ? STRIP_ROOM : 0;
        count = 0;
        for (int i = 0; i < view.size(); i++) {
            if (view.appear(i, now) >= 0.01f) {
                add(i, cardWidth(view.name(i)) + strip, view.settingCount(i));
            }
        }
        preview = count == 0 && box.editing();
        if (preview) {
            for (int i = 0; i < Math.min(PREVIEW, view.candidates().size()); i++) {
                add(i, cardWidth(view.candidates().get(i)) + strip, 0);
            }
        }
        placeholder = count == 0 && !view.placeholder().isEmpty();
        if (placeholder) {
            float width = kit.width(SIZE, view.placeholder()) + 12;
            box.size(width, ITEM_HEIGHT);
            return;
        }
        boolean bySettings = !preview && view.sortMode() == ModulesListView.SortMode.SETTINGS_COUNT;
        // Widest (or most settings) first; an insertion sort allocates nothing.
        for (int i = 1; i < count; i++) {
            int index = order[i];
            float width = widths[i];
            int settings = counts[i];
            int j = i - 1;
            while (j >= 0 && (bySettings ? counts[j] < settings || counts[j] == settings && widths[j] < width
                : widths[j] < width)) {
                order[j + 1] = order[j];
                widths[j + 1] = widths[j];
                counts[j + 1] = counts[j];
                j--;
            }
            order[j + 1] = index;
            widths[j + 1] = width;
            counts[j + 1] = settings;
        }
        float widest = MIN_WIDTH;
        for (int i = 0; i < count; i++) {
            widest = Math.max(widest, widths[i]);
        }
        box.size(widest, count == 0 ? 0 : ITEM_HEIGHT + (count - 1) * ITEM_STEP);
    }

    private void add(int index, float width, int settings) {
        if (count == order.length) {
            order = java.util.Arrays.copyOf(order, count * 2);
            widths = java.util.Arrays.copyOf(widths, count * 2);
            counts = java.util.Arrays.copyOf(counts, count * 2);
        }
        order[count] = index;
        widths[count] = width;
        counts[count] = settings;
        count++;
    }

    @Override
    public void draw(GuiGraphics graphics, ModulesListView view, HudBox box) {
        kit.update();
        long now = System.currentTimeMillis();
        float screenWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        boolean right = box.x() + box.width() / 2 > screenWidth / 2;
        float y = box.y();
        if (placeholder) {
            if (view.showBackground()) {
                kit.clientRect(graphics, box.x(), y, box.width(), ITEM_HEIGHT, box.opacity());
            }
            kit.text(graphics, SIZE, view.placeholder(), box.x() + 6, y + 8.65f, kit.text(220, box.opacity()));
            return;
        }
        boolean strip = view.sideLine();
        int accent = kit.accent();
        for (int row = 0; row < count; row++) {
            int index = order[row];
            String name = preview ? view.candidates().get(index) : view.name(index);
            FeatureCategory category = preview ? PREVIEW_ICONS[index] : view.category(index);
            float opacity = box.opacity() * (preview ? 1 : view.appear(index, now));
            float width = widths[row];
            float x = right ? box.x() + box.width() - width : box.x();
            if (view.showBackground()) {
                kit.clientRect(graphics, x, y, width, ITEM_HEIGHT, opacity);
            }
            int line = view.gradientSideLine() ? ColorCycles.accentFade(accent, row * 20, now) : accent;
            float content = x;
            if (strip) {
                // On the edge facing the screen side, inside the card's rounding.
                float stripX = right ? x + width - STRIP_ROOM : x + STRIP_ROOM - STRIP;
                Kit.round(graphics, stripX, y + 2.4f, STRIP, ITEM_HEIGHT - 4.8f, STRIP / 2, Kit.with(line, 230, opacity));
                content = right ? x : x + STRIP_ROOM;
            }
            int textColor = kit.text(220, opacity);
            if (view.gradientText()) {
                int tint = view.gradientSideLine() ? line : ColorCycles.accentFade(accent, row * 70, now);
                textColor = Kit.with(tint, 230, opacity);
            }
            if (icons) {
                Kit.image(graphics, Kit.icon(category), content + 4.5f, y + 2.7f, ICON, ICON, kit.text(210, opacity));
            }
            kit.text(graphics, SIZE, name, content + (icons ? 14.5f : 4.5f), y + 8.65f, textColor);
            y += ITEM_STEP;
        }
    }
}
