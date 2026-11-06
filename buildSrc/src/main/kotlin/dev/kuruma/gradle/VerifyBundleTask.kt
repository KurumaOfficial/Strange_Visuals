package dev.kuruma.gradle

import groovy.json.JsonSlurper
import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.TaskAction
import java.io.ByteArrayInputStream
import java.util.zip.ZipFile
import java.util.zip.ZipInputStream

/**
 * Validates the release bundle before it is published.
 *
 * <p>The check is deliberately strict: duplicate classes, duplicate resources, unresolved module
 * dependencies and missing mixin configs must fail the build instead of producing a broken mod.</p>
 */
abstract class VerifyBundleTask : DefaultTask() {
    @get:InputFile
    abstract val bundleFile: RegularFileProperty

    @TaskAction
    fun verify() {
        val problems = mutableListOf<String>()
        val file = bundleFile.get().asFile
        var nestedJarCount = 0
        var moduleCount = 0
        val verifiedModuleIds = mutableListOf<String>()

        ZipFile(file).use { root ->
            val rootMetadata = readJson(root, "fabric.mod.json", problems) ?: return@use
            if (rootMetadata["id"]?.toString() != "kuruma") {
                problems += "Root mod id must be 'kuruma'"
            }
            if (rootMetadata["environment"]?.toString() != "client") {
                problems += "Root environment must be 'client'"
            }

            val nestedJars = root.entries().asSequence()
                .filter { !it.isDirectory && it.name.startsWith("META-INF/jars/") && it.name.endsWith(".jar") }
                .sortedBy { it.name }
                .toList()
            if (nestedJars.isEmpty()) {
                problems += "Bundle contains no META-INF/jars/*.jar entries"
            }
            nestedJarCount = nestedJars.size

            val declaredJars = (rootMetadata["jars"] as? List<*>)
                ?.mapNotNull { (it as? Map<*, *>)?.get("file")?.toString() }
                ?: emptyList()
            val actualJars = nestedJars.map { it.name }
            if (declaredJars.toSet() != actualJars.toSet()) {
                problems += "Root 'jars' list $declaredJars does not match actual entries $actualJars"
            }

            val ids = mutableMapOf<String, String>()
            val classOwners = mutableMapOf<String, String>()
            val resourceOwners = mutableMapOf<String, String>()
            val moduleMetadata = mutableListOf<Pair<String, Map<*, *>>>()

            for (entry in nestedJars) {
                val bytes = root.getInputStream(entry).use { it.readBytes() }
                val names = mutableListOf<String>()
                var metadataBytes: ByteArray? = null

                ZipInputStream(ByteArrayInputStream(bytes)).use { nestedZip ->
                    var nestedEntry = nestedZip.nextEntry
                    while (nestedEntry != null) {
                        if (!nestedEntry.isDirectory) {
                            val name = nestedEntry.name
                            names += name
                            when {
                                name == "fabric.mod.json" -> metadataBytes = nestedZip.readBytes()
                                name.endsWith(".class") -> {
                                    val previous = classOwners.putIfAbsent(name, entry.name)
                                    if (previous != null) {
                                        problems += "Duplicate class '$name' in '$previous' and '${entry.name}'"
                                    }
                                }
                                !name.startsWith("META-INF/") -> {
                                    val previous = resourceOwners.putIfAbsent(name, entry.name)
                                    if (previous != null) {
                                        problems += "Duplicate resource '$name' in '$previous' and '${entry.name}'"
                                    }
                                }
                            }
                        }
                        nestedZip.closeEntry()
                        nestedEntry = nestedZip.nextEntry
                    }
                }

                val metadata = metadataBytes?.let { parseJson(it, "${entry.name}:fabric.mod.json", problems) }
                if (metadata == null) {
                    problems += "Nested jar '${entry.name}' has no fabric.mod.json"
                    continue
                }

                val id = metadata["id"]?.toString()
                if (id.isNullOrBlank()) {
                    problems += "Nested jar '${entry.name}' has no mod id"
                    continue
                }
                val previousOwner = ids.putIfAbsent(id, entry.name)
                if (previousOwner != null) {
                    problems += "Duplicate mod id '$id' in '$previousOwner' and '${entry.name}'"
                }
                if (metadata["environment"]?.toString() != "client") {
                    problems += "Module '$id' environment must be 'client'"
                }
                moduleMetadata += id to metadata
                moduleCount++
                verifiedModuleIds += id

                for (mixinConfig in mixinConfigs(metadata)) {
                    if (mixinConfig !in names) {
                        problems += "Module '$id' references missing mixin config '$mixinConfig'"
                    }
                }
            }

            for ((id, metadata) in moduleMetadata) {
                val depends = metadata["depends"] as? Map<*, *> ?: emptyMap<Any, Any>()
                for (dependency in depends.keys) {
                    val dependencyId = dependency.toString()
                    if (dependencyId.startsWith("kuruma_") && dependencyId !in ids) {
                        problems += "Module '$id' depends on missing module '$dependencyId'"
                    }
                    if (dependencyId !in KNOWN_EXTERNAL_DEPENDENCIES &&
                        !dependencyId.startsWith("kuruma_") &&
                        !dependencyId.startsWith("fabric-")
                    ) {
                        problems += "Module '$id' has unexpected dependency '$dependencyId'"
                    }
                }
            }

            val rootDepends = rootMetadata["depends"] as? Map<*, *> ?: emptyMap<Any, Any>()
            for (dependency in rootDepends.keys) {
                val dependencyId = dependency.toString()
                if (dependencyId.startsWith("kuruma_") && dependencyId !in ids) {
                    problems += "Root depends on missing module '$dependencyId'"
                }
            }
        }

        if (problems.isNotEmpty()) {
            throw GradleException("Bundle validation failed:\n" + problems.joinToString("\n") { " - $it" })
        }
        logger.lifecycle(
            "Verified bundle: {} module(s), {} nested JAR(s): {}",
            moduleCount,
            nestedJarCount,
            verifiedModuleIds.joinToString(", ")
        )
    }

    private fun mixinConfigs(metadata: Map<*, *>): List<String> {
        return when (val mixins = metadata["mixins"]) {
            is String -> listOf(mixins)
            is List<*> -> mixins.mapNotNull { item ->
                when (item) {
                    is String -> item
                    is Map<*, *> -> item["config"]?.toString()
                    else -> null
                }
            }
            else -> emptyList()
        }
    }

    private fun readJson(zip: ZipFile, name: String, problems: MutableList<String>): Map<*, *>? {
        val entry = zip.getEntry(name)
        if (entry == null) {
            problems += "Missing '$name'"
            return null
        }
        return zip.getInputStream(entry).use { parseJson(it.readBytes(), name, problems) }
    }

    private fun parseJson(bytes: ByteArray, source: String, problems: MutableList<String>): Map<*, *>? {
        return try {
            val parsed = JsonSlurper().parseText(bytes.toString(Charsets.UTF_8))
            if (parsed is Map<*, *>) {
                parsed
            } else {
                problems += "'$source' is not a JSON object"
                null
            }
        } catch (exception: RuntimeException) {
            problems += "'$source' is invalid JSON: ${exception.message}"
            null
        }
    }

    private companion object {
        private val KNOWN_EXTERNAL_DEPENDENCIES = setOf(
            "fabricloader",
            "minecraft",
            "java",
            "fabric-api",
            "fabric"
        )
    }
}
