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

/** Runs [StyleCatalogCheck] over the style modules' sources. */
abstract class VerifyStyleCatalogTask : DefaultTask() {

    @get:Internal
    abstract val modulesDirectory: DirectoryProperty

    @get:InputFiles
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val sources: ConfigurableFileCollection

    @get:InputFile
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val catalogFile: RegularFileProperty

    @TaskAction
    fun verify() {
        val root = modulesDirectory.get().asFile
        val catalog = ModuleCatalog.load(catalogFile.get().asFile)
        val literals = catalog.modules.filter { StyleSurface.of(it.kind) != null }.associate { module ->
            module.name to root.resolve("${module.name}/src/main/java").walkTopDown()
                .filter { it.isFile && it.extension == "java" }
                .flatMap { StyleCatalogCheck.literals(it.readText()) }.toSet()
        }
        val problems = StyleCatalogCheck.problems(catalog, literals)
        if (problems.isNotEmpty()) {
            throw GradleException(
                "The styles in modules.json do not match the code (ADR-0365):\n" + problems.joinToString("\n") { " - $it" }
            )
        }
    }
}
