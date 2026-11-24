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
        fun sources(module: String): List<String> =
            root.resolve("$module/src/main/java").walkTopDown().filter { it.isFile && it.extension == "java" }
                .sortedBy { it.path }.map { it.readText() }.toList()
        val api = root.resolve("api/src/main/java/dev/kuruma/api")
        val views = api.resolve("hud").listFiles { file -> file.name.endsWith("View.java") }.orEmpty()
            .associate { it.name.removeSuffix(".java") to it.readText() }
        val settings = api.resolve("setting").listFiles { file ->
            file.name.endsWith("Setting.java") && file.name != "Setting.java" && file.name != "AbstractSetting.java"
        }.orEmpty().map { it.name.removeSuffix(".java") }.toSet()
        val hud = catalog.modules.filter { it.kind == ModuleKind.HUD_STYLE }.associate { it.name to sources(it.name) }
        val gui = catalog.modules.filter { it.kind == ModuleKind.GUI_STYLE }.associate { it.name to sources(it.name) }
        val guiViews = api.resolve("gui").listFiles { file -> file.name.endsWith("View.java") }.orEmpty()
            .associate { it.name.removeSuffix(".java") to it.readText() }
        val renderers = root.resolve("render/src/main/java/dev/kuruma/render/hud")
            .listFiles { file -> file.name.endsWith("Renderer.java") }.orEmpty()
            .associate { it.nameWithoutExtension to it.readText() }
        val render = sources("render").filter { it !in renderers.values }
        val settingRows = root.resolve("render/src/main/java/dev/kuruma/render/menu/SettingRows.java")
            .takeIf { it.isFile }?.readText()
        val dockRows = root.resolve("render/src/main/java/dev/kuruma/render/menu/DockRows.java")
            .takeIf { it.isFile }?.readText()
        val style7Rows = root.resolve("render/src/main/java/dev/kuruma/render/menu/Style7Rows.java")
            .takeIf { it.isFile }?.readText()
        val gaps = StyleParity.hudGaps(views, hud, render, renderers) + StyleParity.hudGaps(guiViews, gui, render) +
            StyleParity.guiGaps(settings, gui, settingRows, dockRows, style7Rows)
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
