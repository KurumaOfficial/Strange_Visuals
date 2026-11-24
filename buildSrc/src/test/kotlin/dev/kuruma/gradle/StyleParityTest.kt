package dev.kuruma.gradle

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class StyleParityTest {

    private val view = """
        package dev.kuruma.api.hud;

        public interface DemoView extends HudView {
            enum Mode { A, B }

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

    @Test
    fun `top-level methods are the view's, statics and hasContent are not`() {
        assertEquals(setOf("size", "label", "wide"), StyleParity.viewMethods(view))
    }

    @Test
    fun `a method counts only where the view is named, in the style or the shared module`() {
        val styles = mapOf(
            "hud-a" to listOf("class R { void draw(DemoView v) { v.size(); v.label(0); } }"),
            "hud-b" to listOf("class R { void draw(Other v) { v.size(); v.label(0); v.wide(); } }"),
        )
        val shared = listOf("class S { boolean wide(DemoView v) { return v.wide(); } }")
        val gaps = StyleParity.hudGaps(mapOf("DemoView" to view), styles, shared)
        assertEquals(listOf("hud-b DemoView.label", "hud-b DemoView.size"), gaps.map { it.toString() })
    }

    @Test
    fun `optional HUD renderers count only for styles that construct them`() {
        val styles = mapOf(
            "hud-a" to listOf("import dev.kuruma.render.hud.DemoRenderer;\nnew DemoRenderer(paint);"),
            "hud-b" to listOf("import dev.kuruma.render.hud.DemoRenderer;"),
            "hud-c" to listOf("new DemoRenderer(paint);"),
            "hud-d" to listOf("new dev.kuruma.render.hud.DemoRenderer(paint);"),
        )
        val renderer = "class DemoRenderer { void draw(DemoView v) { v.label(0); v.size(); v.wide(); } }"
        val gaps = StyleParity.hudGaps(mapOf("DemoView" to view), styles, emptyList(), mapOf("DemoRenderer" to renderer))
        assertEquals(listOf("hud-b", "hud-c").flatMap { module ->
            listOf("label", "size", "wide").map { method -> "$module DemoView.$method" }
        }, gaps.map { it.toString() })
    }

    @Test
    fun `gui styles name every setting class`() {
        val gaps = StyleParity.guiGaps(setOf("IntSetting", "ColorSetting"),
            mapOf("gui-a" to listOf("IntSetting x; ColorSetting y;"), "gui-b" to listOf("IntSettings z;")))
        assertEquals(listOf("gui-b ColorSetting.*", "gui-b IntSetting.*"), gaps.map { it.toString() })
    }

    @Test
    fun `shared setting rows count only for styles that build them`() {
        val styles = mapOf(
            "gui-a" to listOf("return SettingRows.of(feature.settings(), this);"),
            "gui-b" to listOf("import dev.kuruma.render.menu.SettingRows;"),
            "gui-c" to listOf("return new CatalogMenuScreen(context, paint, layout, prefix);"),
            "gui-d" to listOf("import dev.kuruma.render.menu.CatalogMenuScreen;"),
            "gui-e" to listOf("return new PanelMenuScreen(context, paint, prefix);"),
        )
        val gaps = StyleParity.guiGaps(setOf("ColorSetting"), styles, "case ColorSetting color -> row(color);")
        assertEquals(listOf("gui-b ColorSetting.*", "gui-d ColorSetting.*"), gaps.map { it.toString() })
    }

    @Test
    fun `the dock rows count only for styles that open the dock screen`() {
        val styles = mapOf(
            "gui-f" to listOf("return new DockMenuScreen(context, paint, prefix);"),
            "gui-g" to listOf("import dev.kuruma.render.menu.DockMenuScreen;"),
        )
        val gaps = StyleParity.guiGaps(setOf("ColorSetting", "IntSetting"), styles, "case IntSetting n -> row(n);",
            "case ColorSetting color -> swatch(color); case IntSetting n -> slider(n);")
        assertEquals(listOf("gui-g ColorSetting.*", "gui-g IntSetting.*"), gaps.map { it.toString() })
    }

    @Test
    fun `the Style7 rows count only for styles that open the Style7 screen`() {
        val styles = mapOf(
            "gui-r" to listOf("return new Style7MenuScreen(context, paint, prefix);"),
            "gui-s" to listOf("import dev.kuruma.render.menu.Style7MenuScreen;"),
        )
        val gaps = StyleParity.guiGaps(setOf("ColorSetting", "IntSetting"), styles, null, null,
            "case ColorSetting color -> swatch(color); case IntSetting n -> slider(n);")
        assertEquals(listOf("gui-s ColorSetting.*", "gui-s IntSetting.*"), gaps.map { it.toString() })
    }

    @Test
    fun `unlisted gaps and stale residuals both fail`() {
        val residuals = StyleParity.residuals("""
            # comment
            hud-a DemoView.wide the reference has no wide mode

            hud-a DemoView.gone it was read once
        """.trimIndent())
        val gaps = listOf(StyleParity.Gap("hud-a", "DemoView", "wide"), StyleParity.Gap("hud-a", "DemoView", "size"))
        assertEquals(
            listOf("not read and not a listed residual: hud-a DemoView.size",
                "listed residual is no longer a gap: hud-a DemoView.gone"),
            StyleParity.problems(gaps, residuals),
        )
    }

    @Test
    fun `a residual needs a reason`() {
        assertThrows(IllegalArgumentException::class.java) { StyleParity.residuals("hud-a DemoView.wide") }
    }
}
