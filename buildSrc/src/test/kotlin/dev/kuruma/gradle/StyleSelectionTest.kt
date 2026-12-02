package dev.kuruma.gradle

import java.io.File
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class StyleSelectionTest {

    /** The real catalog of the repository: the tests below are about the modules that exist. */
    private val catalog = ModuleCatalog.load(File("../modules.json"))

    private fun select(gui: String? = null, hud: String? = null, start: String? = null, both: String? = null) =
        StyleSelection.fromProperties(gui, hud, start, both, catalog)

    private fun kept(selection: StyleSelection) = catalog.modules.filter { selection.keeps(it) }.map { it.name }

    @Test
    fun `no property offers everything and keeps every module`() {
        val selection = select()

        assertFalse(selection.restricted)
        assertEquals(catalog.modules.map { it.name }, kept(selection))
        assertTrue(selection.allows(StyleSurface.GUI, "style3"))
        assertTrue(selection.allows(StyleSurface.START, "anything"))
    }

    @Test
    fun `blank properties are the same as none`() {
        assertEquals(StyleSelection.ALL.hash(), select(gui = " ", hud = ",", start = "").hash())
    }

    @Test
    fun `one style on both surfaces keeps its modules and the shared ones, and the start screens follow the GUI`() {
        val selection = select(both = "style6")

        assertEquals(
            catalog.modules.map { it.name }.filterNot {
                it in setOf("gui-style1", "gui-style2", "gui-style3", "gui-style4", "gui-style5", "gui-style7", "gui-style9", "hud-style2", "hud-style4")
            },
            kept(selection),
        )
        assertEquals(listOf("style6"), selection.tokens(StyleSurface.START))
        assertTrue(selection.allows(StyleSurface.HUD, "style6"))
        assertFalse(selection.allows(StyleSurface.HUD, "style5"))
        assertFalse(selection.allows(StyleSurface.GUI, "style1"))
    }

    @Test
    fun `a module shared by several layouts stays while one of them is allowed`() {
        val selection = select(gui = "style1", hud = "style9")

        assertTrue("hud-style1" in kept(selection))
        assertFalse("hud-style2" in kept(selection))
        assertTrue(selection.allows(StyleSurface.HUD, "style9"))
        assertFalse(selection.allows(StyleSurface.HUD, "style1"))
    }

    @Test
    fun `a token covers the layouts of its style and a layout id covers only itself`() {
        val family = select(gui = "style2", hud = "style8")
        assertTrue(family.allows(StyleSurface.GUI, "style2"))
        assertTrue(family.allows(StyleSurface.GUI, "style2_new"))
        assertTrue(family.allows(StyleSurface.HUD, "style8_classic"))
        assertFalse(family.allows(StyleSurface.GUI, "style20"))
        assertFalse(family.allows(StyleSurface.GUI, "style5_panel"))

        val exact = select(gui = "style2_new")
        assertTrue(exact.allows(StyleSurface.GUI, "style2_new"))
        assertFalse(exact.allows(StyleSurface.GUI, "style2"))
        assertTrue("gui-style2" in kept(exact))
    }

    @Test
    fun `the start screens can be chosen apart from the GUI`() {
        val selection = select(gui = "style6", start = "style5,style8")

        assertEquals(listOf("style5", "style8"), selection.tokens(StyleSurface.START))
        assertTrue("menu-screens" in kept(selection))
        // a GUI list that no start screen belongs to leaves the start screens out, vanilla's remain
        val none = select(gui = "style1")
        assertFalse("menu-screens" in kept(none))
        assertEquals(listOf("style1"), none.tokens(StyleSurface.START))
    }

    @Test
    fun `an unknown id fails with the list of known ids`() {
        val failure = assertThrows(IllegalArgumentException::class.java) { select(gui = "style6,style42") }
        assertTrue(failure.message.orEmpty().contains("style42")) { failure.message.orEmpty() }
        assertTrue(failure.message.orEmpty().contains("style5_panel")) { failure.message.orEmpty() }
        assertThrows(IllegalArgumentException::class.java) { select(start = "style1") }
        assertThrows(IllegalArgumentException::class.java) { select(hud = "Style6") }
        assertThrows(IllegalArgumentException::class.java) { select(gui = "../style6") }
    }

    @Test
    fun `the order of the list is kept and the hash depends on it`() {
        assertEquals(listOf("style6", "style1"), select(gui = "style6, style1,style6").tokens(StyleSurface.GUI))
        assertTrue(select(gui = "style6,style1").hash() != select(gui = "style1,style6").hash())
    }

    @Test
    fun `the canonical text and its hash are fixed, the runtime computes the same`() {
        assertEquals("kuruma-styles/1\ngui=style6\nhud=style6\nstart=style6\n", select(both = "style6").canonical())
        assertEquals("c5a44a3ff7464fcebf9fe92790537e54f0072d042807c4bbb1797cc150ba2ed1", select(both = "style6").hash())
        assertEquals("b3d07e37c14f190bef397213291d899ab287066a36fd02df3e107ad83624888d", StyleSelection.ALL.hash())
        assertEquals(
            "f512a207b3bbbcc7664212a23f049bf301b95ba54933b95d2258efea36bf3f4b",
            select(gui = "style6,style1").hash(),
        )
    }

    @Test
    fun `the resource round trips and a hand edit shows`() {
        val selection = select(gui = "style6,style1", hud = "style6")
        val parsed = StyleSelection.parseJson(selection.json())

        assertTrue(parsed.consistent)
        assertEquals(selection.hash(), parsed.hash)
        assertEquals(selection.tokens(StyleSurface.GUI), parsed.selection.tokens(StyleSurface.GUI))
        assertEquals(listOf("style6"), parsed.selection.tokens(StyleSurface.HUD))

        val edited = StyleSelection.parseJson(selection.json().replace("\"style1\"", "\"style3\""))
        assertFalse(edited.consistent)
        val widened = StyleSelection.parseJson(selection.json().replace(Regex("\"gui\": \\[[^\\]]*\\],?"), ""))
        assertFalse(widened.consistent)
    }

    @Test
    fun `every style module of the repository names its styles`() {
        for (module in catalog.modules) {
            val isStyleModule = StyleSurface.of(module.kind) != null
            assertEquals(isStyleModule, module.styles.isNotEmpty(), module.name)
        }
    }
}
