package dev.kuruma.gradle

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class StyleParityTest {

    private val view = """
        package dev.kuruma.api.hud;

        public interface DemoView extends HudView {
            enum Mode {
                A, B;

                public boolean first() {
                    return this == A;
                }
            }

            static DemoView empty() { return null; }

            float size();

            String label(int index);

            @Override
            default boolean hasContent() {
                return size() > 0;
            }

            default boolean wide() {
                return size() > 2;
            }
        }
    """.trimIndent()

    private val views = mapOf("DemoView" to view)
    private val elements = listOf("DEMO")

    /** A one-layout HUD module: a table class and the given renderer sources. */
    private fun hud(name: String, vararg renderers: Pair<String, String>): StyleParity.Module {
        val table = "final class Table implements HudStyle { Table() { put(HudElements.DEMO, new DemoRenderer()); } }"
        return StyleParity.Module(name, mapOf("Table" to table) + renderers)
    }

    @Test
    fun `top-level methods are the view's, statics, nested types and hasContent are not`() {
        assertEquals(setOf("size", "label", "wide"), StyleParity.viewMethods(view))
    }

    @Test
    fun `the element types of HudElements`() {
        val source = """
            public final class HudElements {
                /** public static final HudElementType<Old> OLD = gone */
                public static final HudElementType<DemoView> DEMO =
                    new HudElementType<>("demo", DemoView.class, 0, 0);
                public static final List<HudElementType<DemoView>> SLOTS = List.of();
            }
        """.trimIndent()
        assertEquals(listOf("DEMO"), StyleParity.elementTypes(source))
    }

    @Test
    fun `comments and strings are emptied`() {
        assertEquals("a   b \"\" c '' \nd \"\"",
            StyleParity.strip("a /* x.size() */ b \"v.size()\" c 'x' // v.wide()\nd \"\"\"\nv.label(0)\n\"\"\""))
    }

    @Test
    fun `a method counts only when called on a variable of the view's type`() {
        val reads = StyleParity.reads(StyleParity.strip("""
            class R {
                private final DemoView source;
                void draw(DemoView view, Other other) {
                    other.wide();
                    view.size();
                    names.forEach(this.source::label);
                }
            }
        """.trimIndent()), "DemoView")
        assertEquals(setOf("size", "label"), reads)
    }

    @Test
    fun `a view named only in a comment and methods called on other objects count for nothing`() {
        val renderer = """
            // Draws the DemoView: v.size(), v.label(0), v.wide().
            class DemoRenderer { void draw(Other v) { v.size(); v.label(0); v.wide(); } }
        """.trimIndent()
        val gaps = StyleParity.hudGaps(views, elements, listOf(hud("hud-a", "DemoRenderer" to renderer)), emptyMap())
        assertEquals(listOf("hud-a:a DemoView.label", "hud-a:a DemoView.size", "hud-a:a DemoView.wide"),
            gaps.map { it.toString() })
    }

    @Test
    fun `a render class counts only for the layouts that reach it`() {
        val render = mapOf(
            "SharedDemo" to "public final class SharedDemo { void draw(DemoView v) { v.size(); v.label(0); v.wide(); } }",
            "Other" to "public final class Other { void draw(DemoView v) { v.size(); } }",
        )
        val user = "import dev.kuruma.render.SharedDemo;\nclass DemoRenderer { SharedDemo shared = new SharedDemo(); }"
        val stranger = "class DemoRenderer { void draw(DemoView v) { v.label(0); } }"
        val gaps = StyleParity.hudGaps(views, elements,
            listOf(hud("hud-a", "DemoRenderer" to user), hud("hud-b", "DemoRenderer" to stranger)), render)
        assertEquals(listOf("hud-b:b DemoView.size", "hud-b:b DemoView.wide"), gaps.map { it.toString() })
    }

    @Test
    fun `classes reach their helpers transitively, the table and the provider are not followed`() {
        val renderer = "class DemoRenderer { Helper helper = new Helper(); }"
        val helper = "class Helper { void draw(DemoView v) { v.size(); v.label(0); } }"
        val provider = "class Provider implements HudStyleProvider { void x(DemoView v) { v.wide(); } }"
        val gaps = StyleParity.hudGaps(views, elements,
            listOf(hud("hud-a", "DemoRenderer" to renderer, "Helper" to helper, "Provider" to provider)), emptyMap())
        assertEquals(listOf("hud-a:a DemoView.wide"), gaps.map { it.toString() })
    }

    @Test
    fun `every layout of a module is checked on its own switch arm`() {
        val table = """
            final class Table implements HudStyle {
                enum Layout {
                    ONE("one"), TWO("two");
                    final String id;
                    Layout(String id) { this.id = id; }
                }
                Table(Layout layout) {
                    put(HudElements.DEMO, new SharedRenderer());
                    switch (layout) {
                        case ONE -> put(HudElements.EXTRA, new OneRenderer());
                        case TWO -> {
                            if (true) { put(HudElements.EXTRA, new TwoRenderer()); }
                        }
                    }
                }
            }
        """.trimIndent()
        val module = StyleParity.Module("hud-a", mapOf(
            "Table" to table,
            "SharedRenderer" to "class SharedRenderer { void draw(DemoView v) { v.size(); } }",
            "OneRenderer" to "class OneRenderer { void draw(DemoView v) { v.label(0); v.wide(); } }",
            "TwoRenderer" to "class TwoRenderer { void draw(DemoView v) { v.label(0); } }",
        ))
        assertEquals(listOf("one", "two"), StyleParity.layouts(module).map { it.id })
        val gaps = StyleParity.hudGaps(views, listOf("DEMO", "EXTRA", "MISSING"), listOf(module), emptyMap())
        assertEquals(listOf("hud-a:one HudElements.MISSING", "hud-a:two HudElements.MISSING", "hud-a:two DemoView.wide"),
            gaps.map { it.toString() })
    }

    @Test
    fun `layouts without a switch share the whole table`() {
        val layouts = """
            enum DemoLayout {
                FIRST("first"),
                SECOND("second");
                DemoLayout(String id) { }
            }
        """.trimIndent()
        val module = hud("hud-a", "DemoLayout" to layouts,
            "DemoRenderer" to "class DemoRenderer { void draw(DemoView v) { v.size(); v.label(0); } }")
        assertEquals(listOf("hud-a:first DemoView.wide", "hud-a:second DemoView.wide"),
            StyleParity.hudGaps(views, elements, listOf(module), emptyMap()).map { it.toString() })
    }

    @Test
    fun `a HUD module needs one table class`() {
        assertThrows(IllegalArgumentException::class.java) {
            StyleParity.layouts(StyleParity.Module("hud-a", mapOf("R" to "class R { }")))
        }
    }

    @Test
    fun `gui styles name every setting class in the sources they reach, comments left out`() {
        val gaps = StyleParity.guiGaps(setOf("IntSetting", "ColorSetting"), listOf(
            StyleParity.Module("gui-a", mapOf("Rows" to "class Rows { IntSetting x; ColorSetting y; }")),
            StyleParity.Module("gui-b", mapOf("Rows" to "class Rows { IntSettings z; /* ColorSetting */ }")),
        ), emptyMap())
        assertEquals(listOf("gui-b ColorSetting.*", "gui-b IntSetting.*"), gaps.map { it.toString() })
    }

    @Test
    fun `shared rows count only for styles that reach them`() {
        val render = mapOf(
            "SettingRows" to "public final class SettingRows { void of(Setting s) { switch (s) { case ColorSetting c -> { } } } }",
            "CatalogMenuScreen" to "public final class CatalogMenuScreen { Object rows = SettingRows.of(null); }",
        )
        val gaps = StyleParity.guiGaps(setOf("ColorSetting"), listOf(
            StyleParity.Module("gui-a", mapOf("P" to "import dev.kuruma.render.menu.SettingRows;\nclass P { Object r = SettingRows.of(null); }")),
            StyleParity.Module("gui-b", mapOf("P" to "class P { }")),
            StyleParity.Module("gui-c", mapOf("P" to "import dev.kuruma.render.menu.CatalogMenuScreen;\nclass P { Object s = new CatalogMenuScreen(); }")),
            StyleParity.Module("gui-d", mapOf("P" to "class P { Object s = new dev.kuruma.render.menu.CatalogMenuScreen(); }")),
        ), render)
        assertEquals(listOf("gui-b ColorSetting.*"), gaps.map { it.toString() })
    }

    @Test
    fun `a module class shadows a render class of the same name unless imported`() {
        val render = mapOf("SettingRows" to "public final class SettingRows { ColorSetting c; }")
        val gaps = StyleParity.guiGaps(setOf("ColorSetting"), listOf(
            StyleParity.Module("gui-a", mapOf("SettingRows" to "class SettingRows { }", "P" to "class P { SettingRows r; }")),
        ), render)
        assertEquals(listOf("gui-a ColorSetting.*"), gaps.map { it.toString() })
    }

    @Test
    fun `unlisted gaps and stale residuals both fail`() {
        val residuals = StyleParity.residuals("""
            # comment
            hud-a:a DemoView.wide the reference has no wide mode

            hud-a:a DemoView.gone it was read once
        """.trimIndent())
        val gaps = listOf(StyleParity.Gap("hud-a:a", "DemoView", "wide"), StyleParity.Gap("hud-a:a", "DemoView", "size"))
        assertEquals(
            listOf("not read and not a listed residual: hud-a:a DemoView.size",
                "listed residual is no longer a gap: hud-a:a DemoView.gone"),
            StyleParity.problems(gaps, residuals),
        )
    }

    @Test
    fun `a residual needs a reason`() {
        assertThrows(IllegalArgumentException::class.java) { StyleParity.residuals("hud-a:a DemoView.wide") }
    }
}
