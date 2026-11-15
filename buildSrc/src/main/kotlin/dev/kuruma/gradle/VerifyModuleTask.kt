package dev.kuruma.gradle

import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.provider.Property
import org.gradle.api.provider.SetProperty
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.InputFiles
import org.gradle.api.tasks.Internal
import org.gradle.api.tasks.PathSensitive
import org.gradle.api.tasks.PathSensitivity
import org.gradle.api.tasks.TaskAction

/** Runs [ModuleGate] for one module and fails the build with every violation it finds. */
abstract class VerifyModuleTask : DefaultTask() {

    @get:InputFile
    @get:PathSensitive(PathSensitivity.NONE)
    abstract val catalogFile: RegularFileProperty

    @get:Input
    abstract val moduleName: Property<String>

    @get:InputFiles
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val sources: ConfigurableFileCollection

    @get:Internal
    abstract val sourceRoot: DirectoryProperty

    @get:InputFile
    @get:PathSensitive(PathSensitivity.NONE)
    abstract val metadataFile: RegularFileProperty

    @get:Input
    abstract val compileDependencies: SetProperty<String>

    @get:Input
    abstract val runtimeDependencies: SetProperty<String>

    @TaskAction
    fun verify() {
        val catalog = ModuleCatalog.load(catalogFile.get().asFile)
        val module = catalog.byName(moduleName.get())
            ?: throw GradleException("module '${moduleName.get()}' is not in the catalog")
        val root = sourceRoot.get().asFile
        val problems = ModuleGate.check(
            module = module,
            catalog = catalog,
            compileDependencies = compileDependencies.get(),
            runtimeDependencies = runtimeDependencies.get(),
            metadata = FabricModMetadata.parse(metadataFile.get().asFile.readText(Charsets.UTF_8)),
            sources = sources.files.sortedBy { it.path }.map { it.relativeTo(root).invariantSeparatorsPath to it },
        )
        val sourcePaths = sources.files.map { it.relativeTo(root).invariantSeparatorsPath }.toSet()
        val mixinConfigs = metadataFile.get().asFile.parentFile
            .listFiles { file -> file.name.endsWith(".mixins.json") }.orEmpty()
            .sortedBy { it.name }
            .map { it.name to it.readText(Charsets.UTF_8) }
        val allProblems = problems + MixinConfigCheck.check(mixinConfigs, sourcePaths)
        if (allProblems.isNotEmpty()) {
            throw GradleException(
                "module '${module.name}' violates the module law:\n" + allProblems.joinToString("\n") { " - $it" }
            )
        }
    }
}
