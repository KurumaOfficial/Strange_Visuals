package dev.kuruma.hud.style4;

import dev.kuruma.render.Argb;
import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.ModulesListView;
import dev.kuruma.render.hud.WidestText;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The enabled features in style 4's way; the reference has none (ADR-0026). A panel 24 tall per
 * line, 3 apart, the widest (or the one with most settings) first, set against the screen side the
 * list sits on: the category's icon (13) and the name (13, white). A line slides to its new place
 * at 12 a second as the order changes, and comes and goes over the list's own tenth of a second,
 * its panel growing from 0.95. The element is as wide as the widest name it could show.
 *
 * <p>Every setting works here: the panels can be left out; an accent strip can stand on each
 * line's outer edge, still or flowing down the list; the names can take the accent, flowing; with
 * nothing on, the placeholder stands in a panel of its own; while the layout is edited and nothing
 * is on, the first few candidates stand in.
 */
final class ModulesListRenderer implements HudRenderer<ModulesListView> {

    private static final float HEIGHT = 24;
    private static final float STEP = 27;
    private static final float SIZE = 13;
    private static final float ICON = 13;
    private static final float STRIP = 2;
    private static final int PREVIEW = 5;
    private static final FeatureCategory[] PREVIEW_CATEGORIES = {
        FeatureCategory.VISUALS, FeatureCategory.CLIENT, FeatureCategory.WORLD, FeatureCategory.OTHER, FeatureCategory.HUD};

    private final Look look;
    private final WidestText widestName = new WidestText();
    private final Map<String, Float> places = new HashMap<>();
    /** The keys drawn this frame, kept between frames so a frame allocates nothing. */
    private final java.util.Set<String> seen = new java.util.HashSet<>();
    private int[] order = new int[16];
    private float[] widths = new float[16];
    private int[] counts = new int[16];
    private int count;
    private boolean preview;
    private boolean placeholder;
    private float boxWidth;
    private long last;

    ModulesListRenderer(Look look) {
        this.look = look;
    }

    private float lineWidth(ModulesListView view, String name) {
        return lineOf(view, look.width(SIZE, name));
    }

    /** What the category icon and the gap after it take in front of the name; none with the icons setting off (ADR-0356). */
    private static float lead(ModulesListView view) {
        return view.categoryIcons().shown(true) ? ICON + 6 : 0;
    }

    private static float lineOf(ModulesListView view, float nameWidth) {
        return 8 + lead(view) + nameWidth + 9 + (view.sideLine() ? STRIP + 3 : 0);
    }

    /**
     * The width of the line of the widest name the list could show. The names are measured again only when they, the
     * design that measures them or the text filter change, not every frame (ADR-0324). Every step of a line's width
     * is a rounding that keeps order, so the widest line is the line of the widest name: the number a measuring of
     * every line gives.
     */
    float widestLine(ModulesListView view) {
        if (view.candidates().isEmpty()) {
            return 0;
        }
        return lineOf(view, widestName.of(view.candidates(), look.measureKey(), name -> look.width(SIZE, name)));
    }

    @Override
    public void measure(ModulesListView view, HudBox box) {
        long now = System.currentTimeMillis();
        count = 0;
        for (int i = 0; i < view.size(); i++) {
            if (view.appear(i, now) >= 0.01f) {
                add(i, lineWidth(view, view.name(i)), view.settingCount(i));
            }
        }
        preview = count == 0 && box.editing();
        if (preview) {
            for (int i = 0; i < Math.min(PREVIEW, view.candidates().size()); i++) {
                add(i, lineWidth(view, view.candidates().get(i)), 0);
            }
        }
        float widest = widestLine(view);
        placeholder = count == 0 && !view.placeholder().isEmpty();
        if (placeholder) {
            boxWidth = Math.max(widest, 9 + look.width(SIZE, view.placeholder()) + 9);
            Look.size(box, boxWidth, HEIGHT);
            return;
        }
        boolean bySettings = !preview && view.sortMode() == ModulesListView.SortMode.SETTINGS_COUNT;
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
        for (int i = 0; i < count; i++) {
            widest = Math.max(widest, widths[i]);
        }
        boxWidth = widest;
        Look.size(box, boxWidth, count == 0 ? 0 : HEIGHT + (count - 1) * STEP);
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
        long nanos = System.nanoTime();
        float seconds = last == 0 ? 1 : Math.min(1, (nanos - last) / 1e9f);
        last = nanos;
        float slide = 1 - (float) Math.exp(-12 * seconds);
        long now = System.currentTimeMillis();
        look.begin(graphics, box);
        if (placeholder) {
            if (view.showBackground()) {
                look.panel(0, 0, boxWidth, HEIGHT, 8, 1);
            }
            look.text(SIZE, view.placeholder(), 9, Look.centered(SIZE, HEIGHT / 2), Look.NAME, 1);
            look.end();
            return;
        }
        float screenWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        boolean right = box.x() + box.width() / 2 > screenWidth / 2;
        int accent = look.accent();
        float lead = lead(view);
        seen.clear();
        for (int row = 0; row < count; row++) {
            int index = order[row];
            String key = preview ? "preview" + index : view.key(index);
            seen.add(key);
            float target = row * STEP;
            Float place = places.get(key);
            float y = place == null ? target : place + (target - place) * slide;
            if (Math.abs(target - y) < 0.05f) {
                y = target;
            }
            places.put(key, y);
            String name = preview ? view.candidates().get(index) : view.name(index);
            FeatureCategory category = preview ? PREVIEW_CATEGORIES[index % PREVIEW_CATEGORIES.length] : view.category(index);
            float shown = preview ? 1 : Math.max(0, Math.min(1, view.appear(index, now)));
            float width = widths[row];
            float x = right ? boxWidth - width : 0;
            float grow = 0.95f + 0.05f * shown;
            graphics.pose().pushMatrix();
            graphics.pose().translate(x + (right ? width : 0), y + HEIGHT / 2).scale(grow)
                .translate(-(x + (right ? width : 0)), -(y + HEIGHT / 2));
            if (view.showBackground()) {
                look.panel(x, y, width, HEIGHT, 8, shown);
            }
            int line = view.gradientSideLine() ? ColorCycles.accentFade(accent, row * 20, now) : accent;
            float content = x;
            if (view.sideLine()) {
                float stripX = right ? x + width - 3 - STRIP : x + 3;
                look.fill(stripX, y + 6, STRIP, HEIGHT - 12, STRIP / 2, Argb.fade(line | 0xFF000000, shown));
                content = right ? x : x + STRIP + 3;
            }
            int text = Look.WHITE;
            if (view.gradientText()) {
                int tint = view.gradientSideLine() ? line : ColorCycles.accentFade(accent, row * 70, now);
                text = tint | 0xFF000000;
            }
            float textY = Look.centered(SIZE, y + HEIGHT / 2);
            if (lead > 0) {
                look.icon(icon(category), content + 8, textY + 0.5f, ICON, look.iconColor(null, Look.WHITE, now), shown * 0.8f);
            }
            look.text(SIZE, name, content + 8 + lead, textY, text, shown);
            graphics.pose().popMatrix();
        }
        places.keySet().retainAll(seen);
        look.end();
    }

    private static dev.kuruma.render.GuiTexture icon(FeatureCategory category) {
        return Look.icon(switch (category) {
            case VISUALS -> "visuals";
            case WORLD -> "world";
            case PARTICLES -> "particles";
            case CLIENT -> "client";
            case OTHER -> "other";
            case HUD -> "hud";
            case MCTIERS -> "mctiers";
        });
    }
}
