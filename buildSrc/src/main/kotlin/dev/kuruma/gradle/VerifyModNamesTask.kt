package dev.kuruma.gradle

import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.InputFiles
import org.gradle.api.tasks.Internal
import org.gradle.api.tasks.PathSensitive
import org.gradle.api.tasks.PathSensitivity
import org.gradle.api.tasks.TaskAction
import org.gradle.work.DisableCachingByDefault
import java.nio.charset.CharacterCodingException
import java.nio.charset.CodingErrorAction
import java.nio.charset.StandardCharsets
import java.nio.ByteBuffer

/**
 * Fails the build when the code names another mod or client instead of a style number (ADR-0085), or a lang
 * value shows the player such a name (ADR-0481).
 */
@DisableCachingByDefault(because = "a quick scan of sources")
abstract class VerifyModNamesTask : DefaultTask() {

    @get:Internal
    abstract val repositoryRoot: DirectoryProperty

    @get:InputFiles
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val files: ConfigurableFileCollection

    @get:InputFile
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val rulesFile: RegularFileProperty

    private companion object {
        const val LEGACY_TABLE = "core/src/main/resources/dev/kuruma/core/config/legacy-ids.json"
    }

    @TaskAction
    fun verify() {
        val root = repositoryRoot.get().asFile
        val rules = ModNames.parse(rulesFile.get().asFile.readText())
        val texts = files.files.filter { it.isFile }.sortedBy { it.path }.associate { file ->
            file.relativeTo(root).invariantSeparatorsPath to text(file.readBytes())
        }
        val findings = texts.flatMap { (path, text) -> ModNames.check(rules, path, text) }
        val stale = ModNames.unusedAllows(rules, texts)
        val staleKeeps = ModNames.unusedKeeps(rules, texts)
        val langKeys = texts.filterKeys { Regex("""/lang/[^/]+/en_us\.json$""").containsMatchIn(it) }.values
            .flatMap { com.google.gson.JsonParser.parseString(it!!).asJsonObject.keySet() }.toSet()
        val legacy = texts.entries.firstOrNull { it.key.endsWith(LEGACY_TABLE) }?.value
            ?.let { ModNames.legacyProblems(it, langKeys) }.orEmpty()
        if (findings.isNotEmpty() || stale.isNotEmpty() || staleKeeps.isNotEmpty() || legacy.isNotEmpty()) {
            throw GradleException(buildString {
                append("Names of other mods in the code or in lang values (ADR-0085, ADR-0481; rules in ")
                append(rulesFile.get().asFile.name).append("):\n")
                findings.forEach { append("   - ").append(it).append('\n') }
                stale.forEach { append("   - stale allow: ").append(it.identifier).append(' ').append(it.glob).append('\n') }
                staleKeeps.forEach { append("   - stale keep: ").append(it.key).append(' ').append(it.word).append('\n') }
                legacy.forEach { append("   - ").append(it).append('\n') }
            })
        }
    }

    /** The file as UTF-8 text, or null when it is binary. */
    private fun text(bytes: ByteArray): String? {
        if (bytes.contains(0)) {
            return null
        }
        return try {
            StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT)
                .onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(bytes)).toString()
        } catch (e: CharacterCodingException) {
            null
        }
    }
}
