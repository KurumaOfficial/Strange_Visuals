package dev.kuruma.gradle

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class StyleCatalogCheckTest {

    private val catalog = ModuleCatalog.parse(
        """{ "schemaVersion": 1, "modules": [
            { "name": "api", "kind": "api" },
            { "name": "gui-style6", "kind": "gui-style", "styles": ["style6"] },
            { "name": "gui-style2", "kind": "gui-style", "styles": ["style2", "style2_new"] }
        ] }"""
    )

    @Test
    fun `literals are the quoted ids`() {
        assertEquals(
            setOf("style2", "style2_new"),
            StyleCatalogCheck.literals("""return "style2"; x("style2_new"); y("style2_new"); z("styles"); w("Style3"); v("style")"""),
        )
    }

    @Test
    fun `matching lists have no problems`() {
        assertEquals(
            emptyList<String>(),
            StyleCatalogCheck.problems(catalog, mapOf("gui-style6" to setOf("style6"), "gui-style2" to setOf("style2", "style2_new"))),
        )
    }

    @Test
    fun `a style the code names but the catalog lacks, and the reverse, are reported`() {
        assertEquals(
            listOf(
                "gui-style6: the code names the style 'style6_extra', which modules.json does not list for it",
                "gui-style2: modules.json lists 'style2_new', but the module's code never names it",
            ),
            StyleCatalogCheck.problems(
                catalog, mapOf("gui-style6" to setOf("style6", "style6_extra"), "gui-style2" to setOf("style2")),
            ),
        )
    }
}
