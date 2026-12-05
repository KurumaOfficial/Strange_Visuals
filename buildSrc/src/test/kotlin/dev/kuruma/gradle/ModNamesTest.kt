package dev.kuruma.gradle

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class ModNamesTest {

    // Made-up names: the rule itself is what is under test, not the real list.
    private val rules = ModNames.parse(
        """
        # comment
        forbid acme
        forbid zork
        word zorkbow an ordinary word
        allow AcmeApi modules/api/** a foreign API
        skip modules/core/src/main/resources/table.json old ids on purpose
        """.trimIndent()
    )

    private fun words(path: String, text: String?) = ModNames.check(rules, path, text).map { it.identifier }

    @Test
    fun `a forbidden word is found inside any identifier and in any letter case`() {
        assertEquals(
            listOf("AcmeCard", "style7Zork", "acmemode", "ACME_RECT"),
            words("modules/x/src/A.java", "class AcmeCard { int style7Zork; String id = \"acmemode\"; int ACME_RECT; }")
        )
        assertEquals(listOf(4), ModNames.check(rules, "modules/x/src/A.java", "a\nb\nc\n// the Acme menu").map { it.line })
    }

    @Test
    fun `paths are checked, including those of binary files`() {
        assertEquals(listOf("acme"), words("modules/x/src/main/resources/assets/kuruma/textures/acme/a.png", null))
        assertEquals(listOf("zork"), words("modules/gui-zork/build.gradle.kts", ""))
    }

    @Test
    fun `ordinary words, allowed identifiers and skipped files pass`() {
        assertEquals(listOf<String>(), words("modules/x/src/A.java", "int zorkbowColor; // a zorkbow"))
        assertEquals(listOf<String>(), words("modules/api/src/A.java", "AcmeApi.call();"))
        assertEquals(listOf("AcmeApi"), words("modules/core/src/A.java", "AcmeApi.call();"))
        assertEquals(listOf<String>(), words("modules/core/src/main/resources/table.json", "{\"acme\": \"style1\"}"))
    }

    @Test
    fun `lang keys are checked like identifiers, values only for shown names`() {
        val lang = "{\n  \"style.gui.style1.name\": \"Acme\",\n  \"setting.x.acmemode.name\": \"Mode\"\n}\n"
        val findings = ModNames.check(rules, "modules/gui-style1/src/main/resources/assets/kuruma/lang/kuruma_gui_style1/en_us.json", lang)
        assertEquals(listOf("acmemode"), findings.map { it.identifier })
        assertEquals(listOf(3), findings.map { it.line })
    }

    private val shownRules = ModNames.parse(
        """
        forbid acme
        word zorkbow an ordinary word
        shown Acme
        shown Zork
        keep setting.weather.* Zork the ordinary word here
        """.trimIndent()
    )
    private val langPath = "modules/x/src/main/resources/assets/kuruma/lang/kuruma_x/en_us.json"

    @Test
    fun `a shown name in a lang value is found, letter case exact and at the start of a word`() {
        val lang = "{\n  \"a.one\": \"From Acme\",\n  \"a.two\": \"AcmeFriend\",\n  \"a.three\": \"acme, Acmes, MyAcme, a Zorkbow\"\n}\n"
        val findings = ModNames.check(shownRules, langPath, lang)
        assertEquals(listOf("a.one: Acme", "a.two: Acme"), findings.map { it.identifier })
        assertEquals(listOf(2, 3), findings.map { it.line })
    }

    @Test
    fun `a kept value passes and a keep that matches nothing is stale`() {
        val lang = "{\n  \"setting.weather.name\": \"Zork\",\n  \"setting.other.name\": \"Zork\"\n}\n"
        assertEquals(listOf("setting.other.name: Zork"), ModNames.check(shownRules, langPath, lang).map { it.identifier })
        assertTrue(ModNames.unusedKeeps(shownRules, mapOf(langPath to lang)).isEmpty())
        assertEquals(
            listOf("setting.weather.*"),
            ModNames.unusedKeeps(shownRules, mapOf(langPath to "{\"setting.weather.name\": \"Rain\"}")).map { it.key }
        )
        assertThrows<IllegalArgumentException> { ModNames.parse("forbid acme\nkeep a.b Acme not shown") }
    }

    @Test
    fun `an allow that matches nothing is stale`() {
        val stale = ModNames.unusedAllows(rules, mapOf("modules/api/src/A.java" to "nothing here"))
        assertEquals(listOf("AcmeApi"), stale.map { it.identifier })
        assertTrue(ModNames.unusedAllows(rules, mapOf("modules/api/src/A.java" to "AcmeApi.call()")).isEmpty())
    }

    @Test
    fun `a malformed rule fails`() {
        assertThrows<IllegalArgumentException> { ModNames.parse("forbid acme\nallow OnlyTwo parts") }
        assertThrows<IllegalArgumentException> { ModNames.parse("# nothing forbidden") }
    }

    @Test
    fun `globs cross directories only with a double star`() {
        assertTrue(ModNames.glob("modules/**").matches("modules/a/b/C.java"))
        assertTrue(ModNames.glob("modules/*/x.txt").matches("modules/a/x.txt"))
        assertTrue(!ModNames.glob("modules/*/x.txt").matches("modules/a/b/x.txt"))
        assertTrue(ModNames.glob("a/**/C*.java").matches("a/C1.java"))
    }

    @Test
    fun `the migration table must name current settings and values only`() {
        val table = """
            {"settingKeys": {"trails": {"acmemode": "style2mode", "acmegone": "style2gone"}},
             "settingValues": {"trails": {"variant": {"ACME": "STYLE2", "ZORK": "STYLE9"}},
                               "theme": {"clientname": {"acme_name": "alternate"}}}}
        """
        val lang = setOf(
            "setting.trails.style2mode.name", "setting.trails.acmegone.name",
            "setting.trails.variant.option.style2", "setting.trails.variant.option.zork"
        )
        assertEquals(
            listOf(
                "legacy-ids.json: trails.style2gone (was acmegone) is not a setting",
                "legacy-ids.json: trails.acmegone is still declared",
                "legacy-ids.json: trails.variant value STYLE9 (was ZORK) does not exist",
                "legacy-ids.json: trails.variant value ZORK still exists"
            ),
            ModNames.legacyProblems(table, lang)
        )
    }
}
