package dev.kuruma.gradle

import java.io.File
import java.nio.file.Path
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir

class ModuleGateTest {

    @TempDir
    lateinit var directory: Path

    private val catalog = ModuleCatalog.parse(
        """{ "schemaVersion": 1, "modules": [
            { "name": "api", "kind": "api" }, { "name": "render", "kind": "render" },
            { "name": "core", "kind": "core" }, { "name": "hooks", "kind": "hooks" },
            { "name": "features-hud", "kind": "features" }, { "name": "gui-style1", "kind": "gui-style", "styles": ["style1"] }
        ] }"""
    )

    private fun metadata(id: String, vararg kurumaDepends: String) = FabricModMetadata.parse(
        """{ "id": "$id", "depends": { "minecraft": "1.21.11"${kurumaDepends.joinToString("") { """, "$it": "*"""" }} } }"""
    )

    private fun source(name: String, text: String): Pair<String, File> {
        val file = directory.resolve(name).toFile()
        file.writeText(text)
        return name to file
    }

    private fun check(
        module: String,
        compile: Set<String>,
        metadata: FabricModMetadata,
        vararg sources: Pair<String, File>,
    ) = check(module, compile, emptySet(), metadata, *sources)

    private fun check(
        module: String,
        compile: Set<String>,
        runtime: Set<String>,
        metadata: FabricModMetadata,
        vararg sources: Pair<String, File>,
    ) = ModuleGate.check(catalog.byName(module)!!, catalog, compile, runtime, metadata, sources.toList())

    @Test
    fun `a module that follows the law is clean`() {
        val clean = source(
            "Clean.java",
            "package dev.kuruma.core.service;\nimport dev.kuruma.api.service.ServiceRegistry;\nimport java.util.Map;\nclass Clean {}\n",
        )

        assertEquals(emptyList<String>(), check("core", setOf("api"), metadata("kuruma_core", "kuruma_api"), clean))
    }

    @Test
    fun `compile dependencies outside the kind law are reported`() {
        val problems = check("features-hud", setOf("api", "core"), metadata("kuruma_features_hud", "kuruma_api", "kuruma_core"))

        assertEquals(listOf("kind 'features' must not compile against 'core' (kind 'core')"), problems)
    }

    @Test
    fun `gradle and fabric metadata must agree`() {
        assertEquals(
            listOf("Gradle dependency 'api' is missing from fabric.mod.json depends"),
            check("core", setOf("api"), metadata("kuruma_core")),
        )
        assertEquals(
            listOf("fabric.mod.json id is 'kuruma_kernel', expected 'kuruma_core'"),
            check("core", setOf("api"), metadata("kuruma_kernel", "kuruma_api")),
        )
        assertEquals(
            listOf("fabric.mod.json depends on unknown module id 'kuruma_ghost'"),
            check("core", setOf("api"), metadata("kuruma_core", "kuruma_api", "kuruma_ghost")),
        )
    }

    @Test
    fun `a runtime dependency is legal where the kind allows it and must be declared`() {
        assertEquals(
            emptyList<String>(),
            check("hooks", setOf("api"), setOf("core"), metadata("kuruma_hooks", "kuruma_api", "kuruma_core")),
        )
        assertEquals(
            listOf("Gradle dependency 'core' is missing from fabric.mod.json depends"),
            check("hooks", setOf("api"), setOf("core"), metadata("kuruma_hooks", "kuruma_api")),
        )
    }

    @Test
    fun `runtime dependencies outside the kind law are reported`() {
        val problems = check("core", setOf("api"), setOf("hooks"), metadata("kuruma_core", "kuruma_api", "kuruma_hooks"))

        assertEquals(
            listOf("kind 'core' must not depend on 'hooks' (kind 'hooks') at runtime only"),
            problems,
        )
    }

    @Test
    fun `metadata may not invent a runtime dependency`() {
        assertEquals(
            emptyList<String>(),
            check("hooks", setOf("api"), metadata("kuruma_hooks", "kuruma_api", "kuruma_core")),
        )
        val problems = check("features-hud", setOf("api"), metadata("kuruma_features_hud", "kuruma_api", "kuruma_core"))
        assertEquals(1, problems.size)
        assertTrue(problems.single().contains("may not depend on kind 'core' at runtime only"))
    }

    @Test
    fun `imports and packages must stay inside the declared modules`() {
        val leaking = source(
            "Leaking.java",
            "package dev.kuruma.gui.style1;\nimport dev.kuruma.core.service.DefaultServiceRegistry;\nimport static dev.kuruma.api.setting.MultiColor.SLOTS;\nclass Leaking {}\n",
        )
        val misplaced = source("Misplaced.java", "package dev.kuruma.api.setting;\nclass Misplaced {}\n")

        val problems = check("gui-style1", setOf("api"), metadata("kuruma_gui_style1", "kuruma_api"), leaking, misplaced)

        assertEquals(
            listOf(
                "Leaking.java:2: imports dev.kuruma.core.service.DefaultServiceRegistry from module 'core', which is not a declared dependency",
                "Misplaced.java:1: package dev.kuruma.api.setting is outside dev.kuruma.gui.style1",
            ),
            problems,
        )
    }

    @Test
    fun `a runtime dependency never makes a module importable`() {
        val leaking = source(
            "Leaking.java",
            "package dev.kuruma.hooks;\nimport dev.kuruma.core.service.DefaultServiceRegistry;\nclass Leaking {}\n",
        )

        val problems = check("hooks", setOf("api"), setOf("core"), metadata("kuruma_hooks", "kuruma_api", "kuruma_core"), leaking)

        assertEquals(
            listOf(
                "Leaking.java:2: imports dev.kuruma.core.service.DefaultServiceRegistry from module 'core', which is not a declared dependency",
            ),
            problems,
        )
    }

    @Test
    fun `forbidden source patterns are reported with their location`() {
        val dirty = source(
            "Dirty.java",
            listOf(
                "package dev.kuruma.api;",
                "import java.util.*;",
                "class Dirty {",
                "  void run() throws Exception {",
                "    Class.forName(\"x\");",
                "    try { run(); } catch (Exception ignored) { }",
                "    System.out.println(\"C:\\\\Users\\\\me\");",
                "    new Exception().printStackTrace(); // TODO remove",
                "  }",
                "}",
            ).joinToString("\n"),
        )

        val problems = check("api", emptySet(), metadata("kuruma_api"), dirty)

        assertEquals(
            listOf(
                "Dirty.java:2: wildcard import",
                "Dirty.java:5: reflection",
                "Dirty.java:6: ignored exception",
                "Dirty.java:7: System.out/err instead of the logger",
                "Dirty.java:7: hardcoded absolute path",
                "Dirty.java:8: printStackTrace instead of the logger",
                "Dirty.java:8: TODO/FIXME in runtime sources",
            ),
            problems,
        )
    }
}
