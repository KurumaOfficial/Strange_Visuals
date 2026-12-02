package dev.kuruma.gradle

import java.io.ByteArrayInputStream
import java.io.File
import java.util.zip.ZipFile
import java.util.zip.ZipInputStream

/** What a bundle is expected to contain. */
data class BundleExpectation(
    val rootId: String,
    val moduleIds: Set<String>,
    val allowedExternalIds: Set<String>,
    /**
     * The style selection the bundle was built for; when set, the root metadata and the core's
     * `build_styles.json` must both carry its hash (ADR-0366).
     */
    val styles: StyleSelection? = null,
    /** Package paths (`dev/kuruma/gui/style3/`) of modules the selection dropped: no nested jar may hold a file there. */
    val absentPackages: Set<String> = emptySet(),
    /** Resource paths of dropped modules: no nested jar may hold them. */
    val absentResources: Set<String> = emptySet(),
)

/** Structural verification of a jar-in-jar bundle. Pure: no Gradle types, no side effects. */
object BundleVerifier {

    const val ROOT_ENVIRONMENT = "client"
    const val ROOT_LICENSE = "All-Rights-Reserved"
    private const val METADATA = "fabric.mod.json"
    private const val NESTED_PREFIX = "META-INF/jars/"

    private class NestedMod(
        val entryName: String,
        val metadata: FabricModMetadata?,
        val files: Set<String>,
        val stylesResource: ByteArray? = null,
    )

    /** @return human readable problems; empty when the bundle is sound */
    fun verify(bundle: File, expectation: BundleExpectation): List<String> {
        val problems = mutableListOf<String>()
        ZipFile(bundle).use { zip ->
            val rootEntry = zip.getEntry(METADATA)
            if (rootEntry == null) {
                return listOf("bundle has no root $METADATA")
            }
            val root = parse(zip.getInputStream(rootEntry).use { it.readBytes() }, "root", problems)
                ?: return problems
            checkRoot(root, expectation, problems)

            val actualJars = zip.entries().asSequence()
                .filter { !it.isDirectory && it.name.startsWith(NESTED_PREFIX) }
                .map { it.name }
                .toList()
            checkJarList(root.nestedJars, actualJars, problems)

            val nested = actualJars.map { name ->
                readNested(name, zip.getInputStream(zip.getEntry(name)).use { it.readBytes() }, problems)
            }
            checkModuleSet(nested, expectation, problems)
            checkDependencies(nested, expectation, problems)
            checkDuplicates(nested, problems)
            checkAbsent(nested, expectation, problems)
            if (expectation.styles != null) checkStyles(root, nested, expectation, expectation.styles, problems)
        }
        return problems
    }

    private fun checkRoot(root: FabricModMetadata, expectation: BundleExpectation, problems: MutableList<String>) {
        if (root.id != expectation.rootId) problems += "root id is '${root.id}', expected '${expectation.rootId}'"
        if (root.environment != ROOT_ENVIRONMENT) problems += "root environment is '${root.environment}', expected '$ROOT_ENVIRONMENT'"
        if (root.license != ROOT_LICENSE) problems += "root license is '${root.license}', expected '$ROOT_LICENSE'"
        for (moduleId in expectation.moduleIds - root.depends) {
            problems += "root depends does not list nested module '$moduleId'"
        }
    }

    private fun checkJarList(declared: List<String>, actual: List<String>, problems: MutableList<String>) {
        declared.groupBy { it }.filterValues { it.size > 1 }.keys.forEach { problems += "root jars lists '$it' more than once" }
        (declared.toSet() - actual.toSet()).forEach { problems += "root jars lists '$it', which is not in the bundle" }
        (actual.toSet() - declared.toSet()).forEach { problems += "bundle contains '$it', which root jars does not list" }
    }

    private fun readNested(entryName: String, bytes: ByteArray, problems: MutableList<String>): NestedMod {
        val files = linkedSetOf<String>()
        var metadataBytes: ByteArray? = null
        var stylesBytes: ByteArray? = null
        ZipInputStream(ByteArrayInputStream(bytes)).use { stream ->
            while (true) {
                val entry = stream.nextEntry ?: break
                if (entry.isDirectory) continue
                files += entry.name
                if (entry.name == METADATA) metadataBytes = stream.readBytes()
                if (entry.name == StyleSelection.RESOURCE) stylesBytes = stream.readBytes()
            }
        }
        val raw = metadataBytes
        if (raw == null) {
            problems += "$entryName has no $METADATA"
            return NestedMod(entryName, null, files, stylesBytes)
        }
        val metadata = parse(raw, entryName, problems)
        metadata?.mixinConfigs?.filterNot { it in files }?.forEach {
            problems += "$entryName references mixin config '$it', which it does not contain"
        }
        return NestedMod(entryName, metadata, files, stylesBytes)
    }

    private fun checkModuleSet(nested: List<NestedMod>, expectation: BundleExpectation, problems: MutableList<String>) {
        val ids = nested.mapNotNull { it.metadata?.id }
        ids.groupBy { it }.filterValues { it.size > 1 }.keys.forEach { problems += "mod id '$it' is provided by more than one nested jar" }
        (expectation.moduleIds - ids.toSet()).forEach { problems += "expected module '$it' is missing from the bundle" }
        (ids.toSet() - expectation.moduleIds).forEach { problems += "bundle contains unexpected module '$it'" }
    }

    private fun checkDependencies(nested: List<NestedMod>, expectation: BundleExpectation, problems: MutableList<String>) {
        val provided = nested.mapNotNull { it.metadata?.id }.toSet()
        for (mod in nested) {
            val metadata = mod.metadata ?: continue
            for (dependency in metadata.depends) {
                val internal = dependency == expectation.rootId || dependency.startsWith(expectation.rootId + "_")
                when {
                    internal && dependency !in provided ->
                        problems += "${metadata.id} depends on '$dependency', which the bundle does not provide"
                    !internal && dependency !in expectation.allowedExternalIds ->
                        problems += "${metadata.id} has unexpected external dependency '$dependency'"
                }
            }
        }
    }

    private fun checkDuplicates(nested: List<NestedMod>, problems: MutableList<String>) {
        val owners = mutableMapOf<String, MutableList<String>>()
        for (mod in nested) {
            for (file in mod.files) {
                if (file == METADATA || file.startsWith("META-INF/")) continue
                owners.getOrPut(file) { mutableListOf() } += mod.entryName
            }
        }
        for ((file, jars) in owners) {
            if (jars.size > 1) {
                val what = if (file.endsWith(".class")) "class" else "resource"
                problems += "duplicate $what '$file' in ${jars.joinToString()}"
            }
        }
    }

    private fun checkAbsent(nested: List<NestedMod>, expectation: BundleExpectation, problems: MutableList<String>) {
        for (mod in nested) {
            for (file in mod.files) {
                if (expectation.absentPackages.any { file.startsWith(it) }) {
                    problems += "${mod.entryName} holds '$file' of a style module this build leaves out"
                } else if (file in expectation.absentResources) {
                    problems += "${mod.entryName} holds the resource '$file' of a style module this build leaves out"
                }
            }
        }
    }

    /** The root metadata, the core's resource and the selection the build asked for tell one story. */
    private fun checkStyles(
        root: FabricModMetadata,
        nested: List<NestedMod>,
        expectation: BundleExpectation,
        wanted: StyleSelection,
        problems: MutableList<String>,
    ) {
        if (root.stylesHash == null) {
            problems += "root fabric.mod.json has no custom '${StyleSelection.METADATA_KEY}' hash"
        } else if (root.stylesHash != wanted.hash()) {
            problems += "root style hash ${root.stylesHash} is not the hash of the requested selection (${wanted})"
        }
        val core = nested.firstOrNull { mod -> mod.metadata?.id in expectation.moduleIds && mod.stylesResource != null }
        if (core == null) {
            problems += "no nested jar holds ${StyleSelection.RESOURCE}"
            return
        }
        val parsed = try {
            StyleSelection.parseJson(String(core.stylesResource!!, Charsets.UTF_8))
        } catch (e: IllegalArgumentException) {
            problems += "${core.entryName}: ${e.message}"
            return
        }
        if (!parsed.consistent) problems += "${core.entryName}: ${StyleSelection.RESOURCE} does not match its own hash"
        if (parsed.selection.hash() != wanted.hash()) {
            problems += "${core.entryName}: ${StyleSelection.RESOURCE} offers (${parsed.selection}) but the build asked for (${wanted})"
        }
        if (parsed.hash != root.stylesHash) problems += "${core.entryName}: the style hash of the core differs from the root's"
    }

    private fun parse(bytes: ByteArray, where: String, problems: MutableList<String>): FabricModMetadata? =
        try {
            FabricModMetadata.parse(String(bytes, Charsets.UTF_8))
        } catch (e: IllegalArgumentException) {
            problems += "$where: ${e.message}"
            null
        }
}
