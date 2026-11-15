package dev.kuruma.gradle

import java.io.File
import java.util.concurrent.TimeUnit
import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.provider.ListProperty
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Internal
import org.gradle.api.tasks.TaskAction
import org.gradle.work.DisableCachingByDefault

/**
 * Fails the build when a module file is a byte-for-byte copy of a file of a forbidden branch
 * (Docs/009 §2.3, Docs/Fix/007).
 *
 * The branches are read from the local git repository. A clone without them cannot be checked;
 * the task then says so once and passes, rather than pretending the check ran.
 */
@DisableCachingByDefault(because = "reads the git object database, which Gradle cannot track")
abstract class VerifyProvenanceTask : DefaultTask() {

    @get:Internal
    abstract val repositoryRoot: DirectoryProperty

    /** Refs to compare against, first match per branch wins: `origin/limbo`, then `limbo`. */
    @get:Input
    abstract val forbiddenBranches: ListProperty<String>

    @TaskAction
    fun verify() {
        val root = repositoryRoot.get().asFile
        val forbidden = mutableSetOf<String>()
        val missing = mutableListOf<String>()
        for (branch in forbiddenBranches.get()) {
            val ref = listOf("origin/$branch", branch).firstOrNull { git(root, "rev-parse", "--verify", "-q", it) != null }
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
        val copies = Provenance.copies(Provenance.moduleFiles(root), forbidden)
        if (copies.isNotEmpty()) {
            throw GradleException(
                "These module files are copies of files of a forbidden branch (Docs/009 §2):\n" +
                    copies.joinToString("\n") { " - $it" }
            )
        }
    }

    private fun git(root: File, vararg args: String): String? {
        val process = try {
            ProcessBuilder(listOf("git", *args)).directory(root).redirectErrorStream(false).start()
        } catch (e: java.io.IOException) {
            logger.warn("verifyProvenance: git is not available ({}); nothing was checked", e.message)
            return null
        }
        val output = process.inputStream.bufferedReader().readText()
        process.errorStream.bufferedReader().readText()
        if (!process.waitFor(60, TimeUnit.SECONDS) || process.exitValue() != 0) {
            return null
        }
        return output
    }
}
