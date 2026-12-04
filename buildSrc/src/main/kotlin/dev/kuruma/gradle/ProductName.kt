package dev.kuruma.gradle

import org.gradle.api.GradleException
import org.gradle.api.Project
import org.gradle.api.provider.Provider

/**
 * The name the player sees (ADR-0459). The code keeps its own name, Kuruma: mod ids, packages, keys and resources do
 * not change. Only what is shown changes: the display name in the mod list, for the bundle and for every module, and
 * the base of the bundle's file name.
 *
 * `product_name` (gradle.properties, or `-Pproduct_name=...`) is the display name. `product_jar` is the base of the
 * bundle file name; without it, the first word of the display name is used.
 */
object ProductName {

    const val NAME_PROPERTY = "product_name"
    const val JAR_PROPERTY = "product_jar"

    /** The code name that every module's `displayName` starts with in its build script. */
    const val CODE_NAME = "Kuruma"

    fun name(project: Project): Provider<String> = project.providers.gradleProperty(NAME_PROPERTY)
        .orElse(project.provider<String> { throw GradleException("gradle.properties must define '$NAME_PROPERTY'") })
        .map { value -> value.trim().ifEmpty { throw GradleException("$NAME_PROPERTY must not be empty") } }

    fun jarBase(project: Project): Provider<String> =
        name(project).map { jarBase(it, project.providers.gradleProperty(JAR_PROPERTY).orNull) }

    /** The bundle file base: [override] if given, otherwise the first word of [name]; only file-name safe characters. */
    fun jarBase(name: String, override: String?): String {
        val raw = override?.trim()?.takeIf { it.isNotEmpty() } ?: name.trim().split(Regex("\\s+")).first()
        val base = raw.replace(Regex("[^A-Za-z0-9._-]"), "")
        if (base.isEmpty()) {
            throw GradleException("cannot derive a jar file name from '$raw'; set -P$JAR_PROPERTY")
        }
        return base
    }

    /**
     * The display name of a module: its build script writes it with the code name in front ("Kuruma Core"); the
     * product name replaces that first word.
     */
    fun moduleDisplayName(product: String, displayName: String): String {
        val rest = displayName.removePrefix(CODE_NAME).trim()
        return if (rest.isEmpty()) product else "$product $rest"
    }
}
