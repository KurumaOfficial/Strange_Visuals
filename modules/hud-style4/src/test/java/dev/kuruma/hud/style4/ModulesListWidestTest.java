package dev.kuruma.hud.style4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.ModulesListView;
import dev.kuruma.render.Fonts;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.UnaryOperator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

/** The width of the style 4 modules list is the widest line of all names, measured once and not every frame (ADR-0324). */
class ModulesListWidestTest {

    private static final com.sun.management.ThreadMXBean THREADS =
        (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();

    @AfterEach
    void restoreFilter() {
        Fonts.textFilter(UnaryOperator.identity());
        Fonts.textFilterState(() -> null);
    }

    private static final class View implements ModulesListView {
        final List<String> names = new ArrayList<>();
        boolean side;

        @Override public SortMode sortMode() { return SortMode.LENGTH; }
        @Override public boolean showBackground() { return true; }
        @Override public boolean gradientText() { return false; }
        @Override public boolean sideLine() { return side; }
        @Override public boolean gradientSideLine() { return false; }
        @Override public dev.kuruma.api.hud.CategoryIconMode categoryIcons() { return dev.kuruma.api.hud.CategoryIconMode.STYLE; }
        @Override public int size() { return 0; }
        @Override public String key(int index) { return names.get(index); }
        @Override public String name(int index) { return names.get(index); }
        @Override public FeatureCategory category(int index) { return FeatureCategory.VISUALS; }
        @Override public int settingCount(int index) { return 0; }
        @Override public float appear(int index, long nowMillis) { return 1; }
        @Override public List<String> candidates() { return names; }
        @Override public String placeholder() { return ""; }
    }

    private static View view(int count) {
        View view = new View();
        for (int i = 0; i < count; i++) {
            view.names.add("Module " + "x".repeat(i % 7) + i + " Effect");
        }
        return view;
    }

    /** What the renderer did before: every candidate measured in every frame. */
    private static float before(Look look, ModulesListView view) {
        float widest = 0;
        for (String candidate : view.candidates()) {
            widest = Math.max(widest,
                8 + 13 + 6 + look.width(13, candidate) + 9 + (view.sideLine() ? 2 + 3 : 0));
        }
        return widest;
    }

    @Test
    void sameWidthAsMeasuringEveryLine() {
        Look look = new Look(null, null);
        ModulesListRenderer renderer = new ModulesListRenderer(look);
        for (boolean side : new boolean[] {false, true}) {
            for (int count : new int[] {0, 1, 7, 250}) {
                View view = view(count);
                view.side = side;
                assertEquals(before(look, view), renderer.widestLine(view), 0.0f, "side " + side + ", " + count + " names");
            }
        }
    }

    @Test
    void followsTheNamesAndTheTextFilter() {
        Look look = new Look(null, null);
        ModulesListRenderer renderer = new ModulesListRenderer(look);
        View view = view(30);
        float first = renderer.widestLine(view);
        view.names.set(4, "A name that is far longer than all the others in the list put together");
        float longer = renderer.widestLine(view);
        assertTrue(longer > first);
        assertEquals(before(look, view), longer, 0.0f);

        // A filter that widens the names (a hidden word shown longer), and its state: the width follows it.
        Object state = new Object();
        Fonts.textFilter(text -> text.toString().toUpperCase(Locale.ROOT).replace("A", "WWWW"));
        Fonts.textFilterState(() -> state);
        float filtered = renderer.widestLine(view);
        assertTrue(filtered > longer);
        assertEquals(before(look, view), filtered, 0.0f);
        Fonts.textFilter(UnaryOperator.identity());
        Fonts.textFilterState(() -> new Object());
        assertEquals(longer, renderer.widestLine(view), 0.0f);
    }

    @Test
    void measuresInAMicrosecondOrSoWhereItTookTensOfThem() {
        Look look = new Look(null, null);
        ModulesListRenderer renderer = new ModulesListRenderer(look);
        View view = view(250);
        float sink = 0;
        for (int i = 0; i < 20_000; i++) {
            sink += before(look, view) + renderer.widestLine(view);
        }
        int frames = 20_000;
        long cpu = THREADS.getCurrentThreadCpuTime();
        for (int i = 0; i < frames; i++) {
            sink += before(look, view);
        }
        long then = (THREADS.getCurrentThreadCpuTime() - cpu) / frames;
        cpu = THREADS.getCurrentThreadCpuTime();
        for (int i = 0; i < frames; i++) {
            sink += renderer.widestLine(view);
        }
        long now = (THREADS.getCurrentThreadCpuTime() - cpu) / frames;
        System.out.println("style4 modules list widest, 250 names: before " + then + " ns/frame, after " + now
            + " ns/frame (" + sink + ")");
        assertTrue(now * 5 < then, "before " + then + " ns, after " + now + " ns per frame");
    }
}
