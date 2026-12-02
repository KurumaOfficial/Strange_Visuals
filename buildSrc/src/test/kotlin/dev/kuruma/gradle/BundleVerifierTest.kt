package dev.kuruma.gradle

import java.io.ByteArrayOutputStream
import java.io.File
import java.nio.file.Path
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir

class BundleVerifierTest {

    @TempDir
    lateinit var directory: Path

    private val expectation = BundleExpectation(
        rootId = "kuruma",
        moduleIds = setOf("kuruma_api", "kuruma_core"),
        allowedExternalIds = setOf("fabricloader", "minecraft", "java"),
    )

    private fun zip(entries: Map<String, ByteArray>): ByteArray {
        val bytes = ByteArrayOutputStream()
        ZipOutputStream(bytes).use { out ->
            for ((name, content) in entries) {
                out.putNextEntry(ZipEntry(name))
                out.write(content)
                out.closeEntry()
            }
        }
        return bytes.toByteArray()
    }

    private fun modJson(id: String, depends: List<String> = emptyList(), extra: String = "") =
        """{ "id": "$id", "depends": { ${depends.joinToString { """"$it": "*"""" }} } $extra }""".toByteArray()

    private fun module(id: String, depends: List<String> = emptyList(), extra: String = "", files: Map<String, String> = emptyMap()) =
        zip(mapOf("fabric.mod.json" to modJson(id, depends, extra)) + files.mapValues { it.value.toByteArray() })

    private fun rootJson(
        jars: List<String> = listOf("META-INF/jars/api.jar", "META-INF/jars/core.jar"),
        depends: List<String> = listOf("minecraft", "kuruma_api", "kuruma_core"),
        id: String = "kuruma",
        environment: String = "client",
        license: String = "All-Rights-Reserved",
    ) = """{ "id": "$id", "environment": "$environment", "license": "$license",
        "depends": { ${depends.joinToString { """"$it": "*"""" }} },
        "jars": [ ${jars.joinToString { """{ "file": "$it" }""" }} ] }""".toByteArray()

    private fun bundle(root: ByteArray?, nested: Map<String, ByteArray>): File {
        val entries = linkedMapOf<String, ByteArray>()
        if (root != null) entries["fabric.mod.json"] = root
        nested.forEach { (name, bytes) -> entries["META-INF/jars/$name"] = bytes }
        return directory.resolve("bundle.jar").toFile().also { it.writeBytes(zip(entries)) }
    }

    private val api = module("kuruma_api", listOf("minecraft"), files = mapOf("dev/kuruma/api/A.class" to "a"))
    private val core = module("kuruma_core", listOf("minecraft", "kuruma_api"), files = mapOf("dev/kuruma/core/C.class" to "c"))

    private fun verify(root: ByteArray?, nested: Map<String, ByteArray>) =
        BundleVerifier.verify(bundle(root, nested), expectation)

    @Test
    fun `a sound bundle has no problems`() {
        assertEquals(emptyList<String>(), verify(rootJson(), mapOf("api.jar" to api, "core.jar" to core)))
    }

    @Test
    fun `root metadata is checked`() {
        assertEquals(listOf("bundle has no root fabric.mod.json"), verify(null, mapOf("api.jar" to api)))
        assertEquals(
            listOf(
                "root id is 'other', expected 'kuruma'",
                "root environment is '*', expected 'client'",
                "root license is 'MIT', expected 'All-Rights-Reserved'",
                "root depends does not list nested module 'kuruma_core'",
            ),
            verify(
                rootJson(id = "other", environment = "*", license = "MIT", depends = listOf("kuruma_api")),
                mapOf("api.jar" to api, "core.jar" to core),
            ),
        )
    }

    @Test
    fun `the jars list must match the nested jars exactly`() {
        assertEquals(
            listOf(
                "root jars lists 'META-INF/jars/api.jar' more than once",
                "root jars lists 'META-INF/jars/ghost.jar', which is not in the bundle",
                "bundle contains 'META-INF/jars/core.jar', which root jars does not list",
            ),
            verify(
                rootJson(jars = listOf("META-INF/jars/api.jar", "META-INF/jars/api.jar", "META-INF/jars/ghost.jar")),
                mapOf("api.jar" to api, "core.jar" to core),
            ),
        )
    }

    @Test
    fun `missing unexpected and duplicated modules are reported`() {
        val devtools = module("kuruma_devtools", listOf("kuruma_api"))
        assertEquals(
            listOf("expected module 'kuruma_core' is missing from the bundle", "bundle contains unexpected module 'kuruma_devtools'"),
            verify(
                rootJson(jars = listOf("META-INF/jars/api.jar", "META-INF/jars/devtools.jar")),
                mapOf("api.jar" to api, "devtools.jar" to devtools),
            ),
        )
        assertEquals(
            listOf("mod id 'kuruma_api' is provided by more than one nested jar", "expected module 'kuruma_core' is missing from the bundle"),
            verify(
                rootJson(jars = listOf("META-INF/jars/api.jar", "META-INF/jars/api2.jar")),
                mapOf("api.jar" to api, "api2.jar" to module("kuruma_api")),
            ),
        )
    }

    @Test
    fun `dependencies must resolve inside the bundle or be allowed externals`() {
        val needy = module("kuruma_core", listOf("kuruma_render", "sodium", "java"), files = mapOf("dev/kuruma/core/C.class" to "c"))

        assertEquals(
            listOf(
                "kuruma_core depends on 'kuruma_render', which the bundle does not provide",
                "kuruma_core has unexpected external dependency 'sodium'",
            ),
            verify(rootJson(), mapOf("api.jar" to api, "core.jar" to needy)),
        )
    }

    @Test
    fun `duplicate classes and resources across modules are reported`() {
        val clashing = module(
            "kuruma_core",
            listOf("kuruma_api"),
            files = mapOf("dev/kuruma/api/A.class" to "x", "assets/kuruma/lang/en_us.json" to "{}", "META-INF/MANIFEST.MF" to "m"),
        )
        val apiWithAssets = module(
            "kuruma_api",
            files = mapOf("dev/kuruma/api/A.class" to "a", "assets/kuruma/lang/en_us.json" to "{}", "META-INF/MANIFEST.MF" to "m"),
        )

        assertEquals(
            listOf(
                "duplicate class 'dev/kuruma/api/A.class' in META-INF/jars/api.jar, META-INF/jars/core.jar",
                "duplicate resource 'assets/kuruma/lang/en_us.json' in META-INF/jars/api.jar, META-INF/jars/core.jar",
            ),
            verify(rootJson(), mapOf("api.jar" to apiWithAssets, "core.jar" to clashing)),
        )
    }

    @Test
    fun `nested jars need metadata and their mixin configs`() {
        val bare = zip(mapOf("dev/kuruma/core/C.class" to "c".toByteArray()))
        val hooks = module(
            "kuruma_api",
            extra = """, "mixins": [ "kuruma_api.mixins.json", { "config": "kuruma_api.client.mixins.json" } ]""",
            files = mapOf("kuruma_api.mixins.json" to "{}"),
        )

        assertEquals(
            listOf(
                "META-INF/jars/api.jar references mixin config 'kuruma_api.client.mixins.json', which it does not contain",
                "META-INF/jars/core.jar has no fabric.mod.json",
                "expected module 'kuruma_core' is missing from the bundle",
            ),
            verify(rootJson(), mapOf("api.jar" to hooks, "core.jar" to bare)),
        )
    }

    // --- the style selection of a bundle (ADR-0366) --------------------------------------------

    private val onlyStyle6 = StyleSelection.fromProperties("style6", "style6", null, null, ModuleCatalog.load(File("../modules.json")))

    private fun styledRoot(hash: String?) = rootJson().toString(Charsets.UTF_8).let {
        if (hash == null) it else it.dropLast(1) + """, "custom": { "kuruma:styles": { "hash": "$hash" } } }"""
    }.toByteArray()

    private fun styledCore(resource: String?, extra: Map<String, String> = emptyMap()) = module(
        "kuruma_core", listOf("minecraft", "kuruma_api"),
        files = mapOf("dev/kuruma/core/C.class" to "c") + extra +
            (if (resource == null) emptyMap() else mapOf(StyleSelection.RESOURCE to resource)),
    )

    private fun verifyStyled(root: ByteArray, core: ByteArray, wanted: StyleSelection = onlyStyle6, absentPackages: Set<String> = emptySet()) =
        BundleVerifier.verify(
            bundle(root, mapOf("api.jar" to api, "core.jar" to core)),
            expectation.copy(styles = wanted, absentPackages = absentPackages),
        )

    @Test
    fun `a bundle whose root and core carry the requested selection is sound`() {
        assertEquals(emptyList<String>(), verifyStyled(styledRoot(onlyStyle6.hash()), styledCore(onlyStyle6.json())))
    }

    @Test
    fun `a missing or foreign style record is reported`() {
        val everything = StyleSelection.ALL
        assertEquals(
            listOf("root fabric.mod.json has no custom 'kuruma:styles' hash", "no nested jar holds ${StyleSelection.RESOURCE}"),
            verifyStyled(styledRoot(null), styledCore(null)),
        )
        assertEquals(
            listOf(
                "root style hash ${everything.hash()} is not the hash of the requested selection (${onlyStyle6})",
                "META-INF/jars/core.jar: ${StyleSelection.RESOURCE} offers (all styles) but the build asked for (${onlyStyle6})",
            ),
            verifyStyled(styledRoot(everything.hash()), styledCore(everything.json())),
        )
    }

    @Test
    fun `a hand edited resource is reported`() {
        val widened = onlyStyle6.json().replace("\"style6\"", "\"style6\", \"style3\"")
        val problems = verifyStyled(styledRoot(onlyStyle6.hash()), styledCore(widened))

        assertEquals(true, problems.any { it.contains("does not match its own hash") }) { problems.toString() }
    }

    @Test
    fun `files of a dropped style module are reported`() {
        val leaking = styledCore(onlyStyle6.json(), mapOf("dev/kuruma/gui/style3/Style3GuiProvider.class" to "x"))

        assertEquals(
            listOf("META-INF/jars/core.jar holds 'dev/kuruma/gui/style3/Style3GuiProvider.class' of a style module this build leaves out"),
            verifyStyled(styledRoot(onlyStyle6.hash()), leaking, absentPackages = setOf("dev/kuruma/gui/style3/")),
        )
    }
}
