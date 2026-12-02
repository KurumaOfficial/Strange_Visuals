package dev.kuruma.gradle

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ModuleCatalogTest {

    private fun catalog(vararg modules: String) =
        ModuleCatalog.parse("""{ "schemaVersion": 1, "modules": [${modules.joinToString()}] }""")

    private fun module(name: String, kind: String) = """{ "name": "$name", "kind": "$kind" }"""

    private fun assertRejected(json: String, fragment: String) {
        val failure = assertThrows(IllegalArgumentException::class.java) { ModuleCatalog.parse(json) }
        assertTrue(failure.message.orEmpty().contains(fragment)) { "expected '$fragment' in: ${failure.message}" }
    }

    @Test
    fun `everything about a module is derived from its name`() {
        val spec = catalog(module("api", "api"), module("features-hud", "features")).byName("features-hud")!!

        assertEquals(":modules:features-hud", spec.projectPath)
        assertEquals("kuruma_features_hud", spec.modId)
        assertEquals("dev.kuruma.features.hud", spec.packageRoot)
        assertEquals("kuruma-features-hud-0.1.0.jar", spec.jarFileName("0.1.0"))
        assertEquals(ModuleKind.FEATURES, spec.kind)
    }

    @Test
    fun `owner lookup respects package boundaries`() {
        val catalog = catalog(module("api", "api"), module("core", "core"))

        assertEquals("api", catalog.ownerOf("dev.kuruma.api.setting.Settings")?.name)
        assertEquals("core", catalog.ownerOf("dev.kuruma.core")?.name)
        assertNull(catalog.ownerOf("dev.kuruma.apiextras.Thing"))
        assertNull(catalog.ownerOf("java.util.List"))
    }

    @Test
    fun `malformed documents are rejected with the reason`() {
        assertRejected("[]", "must be a JSON object")
        assertRejected("""{ "schemaVersion": 2, "modules": [] }""", "schemaVersion must be 1")
        assertRejected("""{ "schemaVersion": 1 }""", "'modules' array")
        assertRejected("""{ "schemaVersion": 1, "modules": [], "extra": true }""", "unknown keys: extra")
        assertRejected("""{ "schemaVersion": 1, "modules": [ { "name": "api", "kind": "api", "required": true } ] }""", "unknown keys: required")
        assertRejected("""{ "schemaVersion": 1, "modules": [ { "name": "api" } ] }""", "needs a string 'kind'")
        assertRejected("not json {", "not valid JSON")
    }

    @Test
    fun `names must map to legal unique non-nested packages`() {
        assertRejected("""{ "schemaVersion": 1, "modules": [${module("Api", "api")}] }""", "lowercase words")
        assertRejected("""{ "schemaVersion": 1, "modules": [${module("gui-1", "gui-style")}] }""", "lowercase words")
        assertRejected("""{ "schemaVersion": 1, "modules": [${module("features-new", "features")}] }""", "legal Java package")
        assertRejected("""{ "schemaVersion": 1, "modules": [${module("api", "api")}, ${module("api", "core")}] }""", "duplicate module names")
        assertRejected(
            """{ "schemaVersion": 1, "modules": [${module("features", "features")}, ${module("features-hud", "features")}] }""",
            "is nested in package",
        )
        assertRejected("""{ "schemaVersion": 1, "modules": [${module("api", "library")}] }""", "unknown module kind 'library'")
    }

    @Test
    fun `infrastructure kinds are singletons and content kinds are not`() {
        assertRejected(
            """{ "schemaVersion": 1, "modules": [${module("core", "core")}, ${module("kernel", "core")}] }""",
            "kind 'core' allows one module",
        )
        assertEquals(2, catalog(module("features-hud", "features"), module("features-world", "features")).modules.size)
    }

    @Test
    fun `selection keeps required modules and rejects unknown names`() {
        val catalog = catalog(module("api", "api"), module("core", "core"), module("features-hud", "features"))

        assertEquals(listOf("api", "core", "features-hud"), catalog.select(null).map { it.name })
        assertEquals(listOf("api", "core", "features-hud"), catalog.select("  ").map { it.name })
        assertEquals(listOf("api", "core"), catalog.select("core, api").map { it.name })
        assertTrue(assertThrows(IllegalArgumentException::class.java) { catalog.select("api,features-hud") }
            .message.orEmpty().contains("cannot remove required modules: core"))
        assertTrue(assertThrows(IllegalArgumentException::class.java) { catalog.select("api,core,ghost") }
            .message.orEmpty().contains("unknown modules: ghost"))
    }

    @Test
    fun `dependency law follows the kind`() {
        assertTrue(ModuleKind.API.compileTargets.isEmpty())
        assertEquals(setOf(ModuleKind.API, ModuleKind.RENDER), ModuleKind.FEATURES.compileTargets)
        assertEquals(setOf(ModuleKind.CORE), ModuleKind.HUD_STYLE.runtimeOnlyTargets)
        assertTrue(ModuleKind.FEATURES.runtimeOnlyTargets.isEmpty())
        assertTrue(ModuleKind.CORE in ModuleKind.DEVTOOLS.compileTargets)
        assertTrue(ModuleKind.entries.none { ModuleKind.DEVTOOLS in it.compileTargets })
        assertTrue(ModuleKind.entries.filter { it.debugOnly } == listOf(ModuleKind.DEVTOOLS))
    }

    @Test
    fun `style modules list their styles and others do not`() {
        val styled = """{ "name": "gui-style6", "kind": "gui-style", "styles": ["style6", "style6_alt"] }"""
        assertEquals(listOf("style6", "style6_alt"), catalog(styled).byName("gui-style6")!!.styles)
        assertTrue(catalog(module("api", "api")).byName("api")!!.styles.isEmpty())

        assertRejected(
            """{ "schemaVersion": 1, "modules": [{ "name": "gui-style6", "kind": "gui-style" }] }""",
            "must list the ids of its 'styles'",
        )
        assertRejected(
            """{ "schemaVersion": 1, "modules": [{ "name": "api", "kind": "api", "styles": ["style6"] }] }""",
            "only style modules have 'styles'",
        )
        assertRejected(
            """{ "schemaVersion": 1, "modules": [{ "name": "gui-style6", "kind": "gui-style", "styles": ["Style6"] }] }""",
            "must look like style2 or style2_new",
        )
        assertRejected(
            """{ "schemaVersion": 1, "modules": [{ "name": "gui-style6", "kind": "gui-style", "styles": [] }] }""",
            "non-empty array",
        )
    }

    @Test
    fun `a style id belongs to one module of its surface`() {
        assertRejected(
            """{ "schemaVersion": 1, "modules": [
                { "name": "gui-style6", "kind": "gui-style", "styles": ["style6"] },
                { "name": "gui-style7", "kind": "gui-style", "styles": ["style6"] }] }""",
            "gui style 'style6' is registered by gui-style6, gui-style7",
        )
        // the same id on two surfaces is the normal case
        assertEquals(
            2,
            catalog(
                """{ "name": "gui-style6", "kind": "gui-style", "styles": ["style6"] }""",
                """{ "name": "hud-style1", "kind": "hud-style", "styles": ["style6"] }""",
            ).modules.size,
        )
    }
}
