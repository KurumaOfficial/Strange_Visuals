package dev.kuruma.gradle

import net.fabricmc.loom.api.LoomGradleExtensionAPI
import org.gradle.api.GradleException
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.ProjectDependency
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.jvm.toolchain.JavaLanguageVersion

/**
 * `kuruma.devrun`: a development-only launcher for the whole client.
 *
 * <p>Every module is put on the runtime classpath, so a single `runClient` starts the client with
 * the complete stack: the composition root, the hooks with their mixins, the render module and the
 * bridge between them. The project ships nothing: it is not a module, not in `modules.json` and not
 * in the bundle.
 */
class DevRunPlugin : Plugin<Project> {

    override fun apply(project: Project) {
        val catalog = ModuleCatalog.load(project.rootProject.file(FabricModulePlugin.CATALOG_FILE))
        project.pluginManager.apply("net.fabricmc.fabric-loom-remap")
        project.pluginManager.apply("java-library")

        val minecraftVersion = project.requiredProperty("minecraft_version")
        val loaderVersion = project.requiredProperty("loader_version")
        project.version = project.requiredProperty("mod_version")
        project.group = project.requiredProperty("maven_group") + ".devrun"
        project.repositories.apply {
            maven {
                name = "Fabric"
                url = project.uri("https://maven.fabricmc.net/")
            }
            mavenCentral()
        }
        project.extensions.getByType(JavaPluginExtension::class.java).toolchain.languageVersion
            .set(JavaLanguageVersion.of(FabricModulePlugin.JAVA_VERSION))

        val loom = project.extensions.getByType(LoomGradleExtensionAPI::class.java)
        project.dependencies.apply {
            add("minecraft", "com.mojang:minecraft:$minecraftVersion")
            add("mappings", loom.officialMojangMappings())
            add("modImplementation", "net.fabricmc:fabric-loader:$loaderVersion")
            for (module in catalog.modules) {
                // The modules are already mapped; Fabric finds them on the classpath by their
                // fabric.mod.json. Remapping them through modImplementation would fail.
                add(
                    "implementation",
                    project.dependencies.project(mapOf("path" to module.projectPath, "configuration" to "namedElements"))
                )
            }
        }

        // `-PquickPlay=<world>` boots straight into a single-player world, for repeatable
        // measurement runs: no clicks, the same spot every time.
        val quickPlay = project.providers.gradleProperty("quickPlay").orNull
        if (quickPlay != null) {
            loom.runs.named("client") {
                programArgs("--quickPlaySingleplayer", quickPlay)
            }
        }

        // `-PquickPlayServer=host:port` does the same for a server, so a flat creative world can be
        // joined without touching the menus.
        val quickPlayServer = project.providers.gradleProperty("quickPlayServer").orNull
        if (quickPlayServer != null) {
            loom.runs.named("client") {
                programArgs("--quickPlayMultiplayer", quickPlayServer)
            }
        }

        // `-Pwindow=1280x720` pins the client window, so HUD layout and screenshots are compared
        // at one size instead of whatever the window remembered from the last run.
        val window = project.providers.gradleProperty("window").orNull
        if (window != null) {
            val parts = window.split('x')
            val width = parts.getOrNull(0)?.toIntOrNull()
            val height = parts.getOrNull(1)?.toIntOrNull()
            if (parts.size != 2 || width == null || height == null || width <= 0 || height <= 0) {
                throw GradleException("window must be <width>x<height>, got '$window'")
            }
            loom.runs.named("client") {
                programArgs("--width", width.toString(), "--height", height.toString())
            }
        }

        // `-Pqa=pause|wardrobe|wardrobe:<item>` has the client open that menu by itself once in the world
        // (dev.kuruma.hooks.gui.QaScreens), for screenshots of a window that never gets focus.
        val qa = project.providers.gradleProperty("qa").orNull
        if (qa != null) {
            loom.runs.named("client") {
                vmArg("-Dkuruma.qa.screen=$qa")
            }
        }

        // `-Pprofile` turns on the client's own timings (dev.kuruma.core.perf.Timings): every ten
        // seconds the log gets the time each part of the client took per frame.
        if (project.providers.gradleProperty("profile").isPresent) {
            loom.runs.named("client") {
                vmArg("-Dkuruma.profile=true")
            }
        }
    }

    private fun Project.requiredProperty(name: String): String =
        providers.gradleProperty(name).orNull
            ?: throw GradleException("gradle.properties must define '$name'")
}
