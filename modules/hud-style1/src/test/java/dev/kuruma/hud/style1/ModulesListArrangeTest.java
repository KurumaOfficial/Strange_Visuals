package dev.kuruma.hud.style1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.ModulesListView;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The order and the widths of the modules list lines (ADR-0322), against the sort the renderer made before. */
class ModulesListArrangeTest {

    private static final com.sun.management.ThreadMXBean THREADS =
        (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();

    private static final class View implements ModulesListView {
        final List<String> names = new ArrayList<>();
        final List<Integer> settings = new ArrayList<>();
        final List<Float> appear = new ArrayList<>();
        SortMode mode = SortMode.LENGTH;

        void add(String name, int settingCount, float visible) {
            names.add(name);
            settings.add(settingCount);
            appear.add(visible);
        }

        @Override public SortMode sortMode() { return mode; }
        @Override public boolean showBackground() { return true; }
        @Override public boolean gradientText() { return false; }
        @Override public boolean sideLine() { return false; }
        @Override public boolean gradientSideLine() { return false; }
        @Override public dev.kuruma.api.hud.CategoryIconMode categoryIcons() { return dev.kuruma.api.hud.CategoryIconMode.STYLE; }
        @Override public int size() { return names.size(); }
        @Override public String key(int index) { return "k" + index; }
        @Override public String name(int index) { return names.get(index); }
        @Override public FeatureCategory category(int index) { return FeatureCategory.VISUALS; }
        @Override public int settingCount(int index) { return settings.get(index); }
        @Override public float appear(int index, long nowMillis) { return appear.get(index); }
        @Override public List<String> candidates() { return names; }
        @Override public String placeholder() { return ""; }
    }

    private static View random(long seed, int lines) {
        Random random = new Random(seed);
        View view = new View();
        String[] words = {"Fly", "Zoom", "Fog Blur", "Trails", "Kill Effect", "Hit Particles", "Sky", "Hands Shader", "HUD", "W"};
        for (int i = 0; i < lines; i++) {
            // Few distinct names and counts, so that lines as long as each other are common.
            view.add(words[random.nextInt(words.length)], random.nextInt(4), random.nextInt(5) == 0 ? 0.0f : 1.0f);
        }
        return view;
    }

    /** What the renderer did before: boxed indices, a comparator that measures the names again for every comparison. */
    private static List<Integer> oracle(View view) {
        List<Integer> order = new ArrayList<>();
        for (int i = 0; i < view.size(); i++) {
            if (view.appear(i, 0) >= 0.01f) {
                order.add(i);
            }
        }
        Comparator<Integer> longest = view.sortMode() == ModulesListView.SortMode.LENGTH
            ? Comparator.comparingDouble(i -> -HudKit.boldWidth(15, view.name(i)))
            : Comparator.comparingInt(i -> -view.settingCount(i));
        order.sort(longest);
        return order;
    }

    @Test
    void sameOrderAsTheComparatorSortInBothModes() {
        ModulesListRenderer renderer = new ModulesListRenderer(null);
        for (long seed = 1; seed <= 200; seed++) {
            for (ModulesListView.SortMode mode : ModulesListView.SortMode.values()) {
                View view = random(seed, 1 + (int) (seed % 40));
                view.mode = mode;
                List<Integer> expected = oracle(view);
                int count = renderer.arrange(view, 0);
                assertEquals(expected.size(), count, "seed " + seed + " " + mode);
                for (int row = 0; row < count; row++) {
                    assertEquals(expected.get(row), renderer.order()[row], "seed " + seed + " " + mode + " row " + row);
                    assertEquals(HudKit.boldWidth(15, view.name(expected.get(row))), renderer.widths()[row], 0.0f);
                }
            }
        }
    }

    @Test
    void aFrameOfThirtyLinesMakesNoGarbageWhereTheComparatorSortMadeSome() {
        ModulesListRenderer renderer = new ModulesListRenderer(null);
        View view = random(7, 30);
        for (int i = 0; i < 20_000; i++) {
            renderer.arrange(view, 0);
            oracle(view);
        }
        int frames = 3_000;
        long before = allocated();
        for (int i = 0; i < frames; i++) {
            renderer.arrange(view, 0);
        }
        long now = (allocated() - before) / frames;
        before = allocated();
        for (int i = 0; i < frames; i++) {
            oracle(view);
        }
        long then = (allocated() - before) / frames;
        assertTrue(now <= 64, "arrange: " + now + " B per frame");
        assertTrue(then > 10 * Math.max(now, 1), "comparator sort: " + then + " B per frame");
    }

    private static long allocated() {
        return THREADS.getThreadAllocatedBytes(Thread.currentThread().threadId());
    }
}
