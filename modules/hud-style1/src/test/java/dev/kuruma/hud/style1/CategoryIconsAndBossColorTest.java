package dev.kuruma.hud.style1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.BossBarColorMode;
import dev.kuruma.api.hud.CategoryIconMode;
import java.io.InputStream;
import java.util.Locale;
import net.minecraft.world.BossEvent;
import org.junit.jupiter.api.Test;

/** The category icons of the lists (ADR-0356) and the boss bar colour (ADR-0355) in the layouts of this module. */
final class CategoryIconsAndBossColorTest {

    @Test
    void theseLayoutsHaveNoCategoryIconByThemselvesAndTheSettingAddsIt() {
        assertFalse(CategoryIcons.shown(CategoryIconMode.STYLE));
        assertFalse(CategoryIcons.shown(CategoryIconMode.OFF));
        assertTrue(CategoryIcons.shown(CategoryIconMode.ON));
        assertEquals(0f, CategoryIcons.lead(false));
        assertEquals(CategoryIcons.SIZE + CategoryIcons.GAP, CategoryIcons.lead(true));
    }

    @Test
    void everyCategoryHasItsOwnImageInThisModule() throws Exception {
        for (FeatureCategory category : FeatureCategory.values()) {
            String path = "/assets/kuruma/textures/hud/category/" + category.name().toLowerCase(Locale.ROOT) + ".png";
            try (InputStream in = CategoryIcons.class.getResourceAsStream(path)) {
                assertTrue(in != null && in.readAllBytes().length > 0, path);
            }
        }
    }

    @Test
    void theBossBarKeepsTheBossColourByItselfAndTakesTheAccentWhenAsked() {
        int accent = 0x336699;
        for (BossEvent.BossBarColor color : BossEvent.BossBarColor.values()) {
            assertEquals(BossBarsRenderer.color(color), BossBarsRenderer.color(BossBarColorMode.STYLE, color, accent));
            assertEquals(BossBarsRenderer.color(color), BossBarsRenderer.color(BossBarColorMode.BOSS, color, accent));
            assertEquals(0xFF000000 | accent, BossBarsRenderer.color(BossBarColorMode.THEME, color, accent));
        }
    }

    private static final class Lines implements dev.kuruma.api.hud.ModulesListView {
        CategoryIconMode mode = CategoryIconMode.STYLE;
        private final java.util.List<String> names = java.util.List.of("Fly", "Hands Shader");

        @Override public SortMode sortMode() { return SortMode.LENGTH; }
        @Override public boolean showBackground() { return true; }
        @Override public boolean gradientText() { return false; }
        @Override public boolean sideLine() { return false; }
        @Override public boolean gradientSideLine() { return false; }
        @Override public CategoryIconMode categoryIcons() { return mode; }
        @Override public int size() { return names.size(); }
        @Override public String key(int index) { return names.get(index); }
        @Override public String name(int index) { return names.get(index); }
        @Override public FeatureCategory category(int index) { return FeatureCategory.WORLD; }
        @Override public int settingCount(int index) { return 0; }
        @Override public float appear(int index, long nowMillis) { return 1; }
        @Override public java.util.List<String> candidates() { return names; }
        @Override public String placeholder() { return ""; }
    }

    @Test
    void theModulesListGrowsByTheIconAndItsGapOnlyWhenTheSettingIsOn() {
        ModulesListRenderer renderer = new ModulesListRenderer(null);
        Lines view = new Lines();
        dev.kuruma.api.hud.HudBox plain = new dev.kuruma.api.hud.HudBox();
        renderer.measure(view, plain);
        view.mode = CategoryIconMode.OFF;
        dev.kuruma.api.hud.HudBox off = new dev.kuruma.api.hud.HudBox();
        renderer.measure(view, off);
        view.mode = CategoryIconMode.ON;
        dev.kuruma.api.hud.HudBox on = new dev.kuruma.api.hud.HudBox();
        renderer.measure(view, on);
        assertEquals(plain.width(), off.width(), "off is the layout's own look");
        assertEquals(plain.width() + CategoryIcons.SIZE + CategoryIcons.GAP, on.width(), 1.0e-4f);
        assertEquals(plain.height(), on.height());
    }
}
