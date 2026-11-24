package dev.kuruma.gradle

import java.io.File
import java.security.MessageDigest

/**
 * The provenance law (Docs/009 §2): no module file may be byte-identical to a file of the
 * forbidden branches `limbo` and `legacy`.
 *
 * Files are compared by their git blob id, computed here so that uncommitted changes are checked
 * too. Binary assets transferred from style 1 (images, fonts, sounds) are recorded in
 * `Docs/THIRD_PARTY_NOTICES.md` and reviewed there; every other file - code, shaders, metadata,
 * build scripts - must be original.
 */
object Provenance {

    private val ASSET = Regex("""/src/main/resources/assets/.+\.(png|ttf|otf|ogg)$""")

    /** The git blob id of [bytes]: SHA-1 of `blob <length>\0<bytes>`. */
    fun blobId(bytes: ByteArray): String {
        val digest = MessageDigest.getInstance("SHA-1")
        digest.update("blob ${bytes.size}\u0000".toByteArray(Charsets.US_ASCII))
        digest.update(bytes)
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    /** Whether the module-relative [path] is a transferred binary asset. */
    fun isTransferredAsset(path: String): Boolean = ASSET.containsMatchIn(path)

    /**
     * @param files repository-relative path and content of every module file
     * @param forbidden blob ids of every file of the forbidden branches
     * @return the paths that are copies, sorted
     */
    fun copies(files: Map<String, ByteArray>, forbidden: Set<String>): List<String> =
        files.filter { (path, bytes) -> !isTransferredAsset(path) && blobId(bytes) in forbidden }
            .keys.sorted()

    /** Every file under `modules/<name>/src` and each module's build script, keyed by repository path. */
    fun moduleFiles(root: File): Map<String, ByteArray> {
        val modules = root.resolve("modules")
        val result = sortedMapOf<String, ByteArray>()
        modules.listFiles().orEmpty().filter { it.isDirectory }.forEach { module ->
            val candidates = module.resolve("src").walkTopDown().filter { it.isFile } +
                sequenceOf(module.resolve("build.gradle.kts")).filter { it.isFile }
            candidates.forEach { result[it.relativeTo(root).invariantSeparatorsPath] = it.readBytes() }
        }
        return result
    }
}
