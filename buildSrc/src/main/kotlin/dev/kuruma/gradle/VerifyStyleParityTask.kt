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

/** Fails the build when a GUI or HUD style leaves part of the feature pool out (ADR-0026). */
@DisableCachingByDefault(because = "a quick scan of sources")
abstract class VerifyStyleParityTask : DefaultTask() {

    /** The modules' root; only their Java sources ([sources]) are read. */
    @get:Internal
    abstract val modulesDirectory: DirectoryProperty

    @get:InputFiles
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val sources: ConfigurableFileCollection

    @get:InputFile
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val catalogFile: RegularFileProperty

    @get:InputFile
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val residualsFile: RegularFileProperty

    @TaskAction
    fun verify() {
        val root = modulesDirectory.get().asFile
        val catalog = ModuleCatalog.load(catalogFile.get().asFile)
        fun classes(module: String): Map<String, String> =
            root.resolve("$module/src/main/java").walkTopDown()
                .filter { it.isFile && it.extension == "java" && it.name != "package-info.java" }
                .sortedBy { it.path }.associate { it.nameWithoutExtension to it.readText() }
        val api = root.resolve("api/src/main/java/dev/kuruma/api")
        fun views(dir: String) = api.resolve(dir).listFiles { file -> file.name.endsWith("View.java") }.orEmpty()
            .associate { it.name.removeSuffix(".java") to it.readText() }
        val settings = api.resolve("setting").listFiles { file ->
            file.name.endsWith("Setting.java") && file.name != "Setting.java" && file.name != "AbstractSetting.java"
        }.orEmpty().map { it.name.removeSuffix(".java") }.toSet()
        val elements = StyleParity.elementTypes(api.resolve("hud/HudElements.java").readText())
        val hud = catalog.modules.filter { it.kind == ModuleKind.HUD_STYLE }.map { StyleParity.Module(it.name, classes(it.name)) }
        val gui = catalog.modules.filter { it.kind == ModuleKind.GUI_STYLE }.map { StyleParity.Module(it.name, classes(it.name)) }
        val render = classes("render")
        val gaps = StyleParity.hudGaps(views("hud"), elements, hud, render) +
            StyleParity.guiViewGaps(views("gui"), gui, render) + StyleParity.guiGaps(settings, gui, render)
        val problems = StyleParity.problems(gaps, StyleParity.residuals(residualsFile.get().asFile.readText()))
        if (problems.isNotEmpty()) {
            throw GradleException(
                "Style parity (ADR-0026): every style shows the whole pool of features and settings.\n" +
                    problems.joinToString("\n") { " - $it" } +
                    "\nRead the missing part in the style, or list it with its reason in " +
                    residualsFile.get().asFile.name + "."
            )
        }
    }
}
