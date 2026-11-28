package dev.kuruma.gradle

import java.io.File
import java.util.concurrent.TimeUnit
import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.provider.ListProperty
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Internal
import org.gradle.api.tasks.TaskAction
import org.gradle.work.DisableCachingByDefault

/**
 * Fails the build when a module file is code of a forbidden source (Docs/009 §2, ADR-0111):
 *
 * 1. a byte-for-byte copy of a file of a forbidden branch ([forbiddenBranches], Docs/Fix/007);
 * 2. code of a reference project the owner forbids copying, renamed or not ([CodeProvenance]), with
 *    the references, thresholds and exceptions of [rulesFile].
 *
 * The references are read from a directory ([referencesDirectory]: the `kuruma.references`
 * property, else `../refs` or `../Kuruma_References` beside the repository) or, without one, from
 * the first available git ref in [referencesRefs]; branches from the local git repository. Whatever cannot be found
 * is not checked: the task says so once and passes, rather than pretending the check ran.
 */
@DisableCachingByDefault(because = "reads the git object database and a references tree outside the build")
abstract class VerifyProvenanceTask : DefaultTask() {

    @get:Internal
    abstract val repositoryRoot: DirectoryProperty

    /** Refs to compare against, first match per branch wins: `origin/limbo`, then `limbo`. */
    @get:Input
    abstract val forbiddenBranches: ListProperty<String>

    @get:Internal
    abstract val rulesFile: RegularFileProperty

    /** Unset when no references tree is on this machine. */
    @get:Internal
    abstract val referencesDirectory: DirectoryProperty

    /** Reference branches, newest first, read when there is no [referencesDirectory]. */
    @get:Input
    abstract val referencesRefs: ListProperty<String>

    @TaskAction
    fun verify() {
        val root = repositoryRoot.get().asFile
        val files = Provenance.moduleFiles(root)
        val problems = ArrayList<String>()
        problems += blobCopies(root, files).map { " - $it is a copy of a file of a forbidden branch" }

        val rules = CodeProvenance.rules(rulesFile.get().asFile.readText())
        val code = files.filterKeys { it.substringAfterLast('.') in CodeProvenance.EXTENSIONS }
            .mapValues { (_, bytes) -> bytes.toString(Charsets.UTF_8) }
        val missing = ArrayList<String>()
        val sources = referenceSources(root, rules, missing)
        val findings = CodeProvenance.scan(code, sources.asSequence(), rules)
        val verdict = CodeProvenance.judge(findings, rules.exceptions)
        if (missing.isNotEmpty()) {
            logger.warn("verifyProvenance: references {} are not on this machine; code was not compared with them", missing)
        }
        verdict.debts.forEach { logger.warn("verifyProvenance: still to be rewritten (provenance.txt): {}", it) }
        problems += verdict.copies.map { " - $it" }
        if (missing.isEmpty()) {
            problems += verdict.stale.map { " - provenance.txt: no longer a match, remove the line: ${it.file} ${it.reference}" }
        }
        if (problems.isNotEmpty()) {
            throw GradleException(
                "Module code must be Kuruma's own (Docs/009 §2, ADR-0111):\n" + problems.joinToString("\n") +
                    "\nRewrite the code from the behaviour, or record a justified exception in provenance.txt."
            )
        }
    }

    private fun blobCopies(root: File, files: Map<String, ByteArray>): List<String> {
        val forbidden = mutableSetOf<String>()
        val missing = mutableListOf<String>()
        for (branch in forbiddenBranches.get()) {
            val ref = resolve(root, branch)
            if (ref == null) {
                missing += branch
                continue
            }
            git(root, "ls-tree", "-r", ref)?.lineSequence()
                ?.mapNotNull { line -> line.split('\t').firstOrNull()?.split(' ')?.getOrNull(2) }
                ?.forEach { forbidden += it }
        }
        if (missing.isNotEmpty()) {
            logger.warn("verifyProvenance: branches {} are not in this clone; they were not checked", missing)
        }
        return Provenance.copies(files, forbidden)
    }

    /** Every code file of every reference; the names of references that could not be read go to [missing]. */
    private fun referenceSources(root: File, rules: CodeProvenance.Rules, missing: MutableList<String>): List<CodeProvenance.Source> {
        val out = ArrayList<CodeProvenance.Source>()
        val directory = referencesDirectory.orNull?.asFile?.takeIf { it.isDirectory }
        val treeRef = if (directory == null) {
            referencesRefs.get().firstNotNullOfOrNull { resolve(root, it) }
        } else {
            null
        }
        (directory?.path ?: treeRef)?.let { logger.lifecycle("verifyProvenance: scanning references from {}", it) }
        for (reference in rules.references) {
            val (kind, place) = reference.location.split(':', limit = 2).let { it[0] to it.getOrElse(1) { "" } }
            val read = when (kind) {
                // `dir:a,b`: several snapshots of one project (one licence), counted as one project.
                "dir" -> when {
                    directory != null -> place.split(',').flatMap { part ->
                        directoryFiles(directory.resolve(part)).map { (path, text) ->
                            CodeProvenance.Source(reference.name, "$part/$path", text)
                        }
                    }
                    treeRef != null -> place.split(',').flatMap { part ->
                        gitFiles(root, treeRef, part).map { (path, text) -> CodeProvenance.Source(reference.name, path, text) }
                    }
                    else -> null
                }
                "git" -> resolve(root, place)?.let { ref ->
                    gitFiles(root, ref, "").map { (path, text) -> CodeProvenance.Source(reference.name, path, text) }
                }
                else -> throw GradleException("provenance.txt: unknown reference location ${reference.location}")
            }
            if (read.isNullOrEmpty()) missing += reference.name else out += read
        }
        return out
    }

    private fun directoryFiles(dir: File): List<Pair<String, String>> =
        if (!dir.isDirectory) emptyList() else dir.walkTopDown()
            .filter { it.isFile && it.extension in CodeProvenance.EXTENSIONS }
            .sortedBy { it.path }
            .map { it.relativeTo(dir).invariantSeparatorsPath to it.readBytes().toString(Charsets.UTF_8) }
            .toList()

    /** The code files under [prefix] of the tree of [ref], read with one `git cat-file --batch`. */
    private fun gitFiles(root: File, ref: String, prefix: String): List<Pair<String, String>> {
        val listing = git(root, "ls-tree", "-r", ref, "--", *(if (prefix.isEmpty()) emptyArray() else arrayOf(prefix)))
            ?: return emptyList()
        val entries = listing.lineSequence().mapNotNull { line ->
            val tab = line.indexOf('\t')
            if (tab < 0) return@mapNotNull null
            val path = line.substring(tab + 1)
            val id = line.substring(0, tab).split(' ').getOrNull(2) ?: return@mapNotNull null
            if (path.substringAfterLast('.') in CodeProvenance.EXTENSIONS) path to id else null
        }.toList()
        if (entries.isEmpty()) return emptyList()
        val process = ProcessBuilder("git", "cat-file", "--batch").directory(root).redirectErrorStream(false).start()
        val writer = Thread {
            process.outputStream.bufferedWriter().use { out -> entries.forEach { out.write(it.second); out.write("\n") } }
        }
        writer.start()
        val input = process.inputStream.buffered()
        val result = ArrayList<Pair<String, String>>(entries.size)
        for ((path, _) in entries) {
            val header = StringBuilder()
            while (true) {
                val c = input.read()
                if (c < 0 || c == '\n'.code) break
                header.append(c.toChar())
            }
            val size = header.split(' ').getOrNull(2)?.toIntOrNull() ?: continue
            val bytes = input.readNBytes(size)
            input.read()
            result += path to bytes.toString(Charsets.UTF_8)
        }
        writer.join()
        process.waitFor(60, TimeUnit.SECONDS)
        return result
    }

    private fun resolve(root: File, branch: String): String? =
        listOf("origin/$branch", branch).firstOrNull { git(root, "rev-parse", "--verify", "-q", it) != null }

    private fun git(root: File, vararg args: String): String? {
        val process = try {
            ProcessBuilder(listOf("git", *args)).directory(root).redirectErrorStream(false).start()
        } catch (e: java.io.IOException) {
            logger.warn("verifyProvenance: git is not available ({}); nothing was checked", e.message)
            return null
        }
        val error = Thread { process.errorStream.bufferedReader().readText() }
        error.start()
        val output = process.inputStream.bufferedReader().readText()
        error.join()
        if (!process.waitFor(60, TimeUnit.SECONDS) || process.exitValue() != 0) {
            return null
        }
        return output
    }
}
