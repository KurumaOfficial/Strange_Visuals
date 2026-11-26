package dev.kuruma.gradle

import org.gradle.api.GradleException
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.attributes.Bundling
import org.gradle.api.attributes.Category
import org.gradle.api.attributes.LibraryElements
import org.gradle.api.attributes.Usage
import org.gradle.api.tasks.GradleBuild
import org.gradle.api.tasks.bundling.Jar

/**
 * Root plugin `kuruma.bundle`: packs the selected modules into one jar-in-jar artifact and verifies
 * it. The release bundle carries every selected non-debug module. The debug bundle is registered
 * only once a debug-only module exists, so the build never produces a debug artifact that is just a
 * copy of the release one.
 */
class BundlePlugin : Plugin<Project> {

    override fun apply(project: Project) {
        require(project == project.rootProject) { "kuruma.bundle belongs on the root project" }
        project.pluginManager.apply("java-base")

        val catalog = ModuleCatalog.load(project.file(FabricModulePlugin.CATALOG_FILE))
        val selected = try {
            catalog.select(project.providers.gradleProperty("modules").orNull)
        } catch (e: IllegalArgumentException) {
            throw GradleException(e.message ?: "invalid -Pmodules selection", e)
        }
        project.version = project.providers.gradleProperty("mod_version").get()

        // Gradle does not run buildSrc tests on its own. The gates are only as trustworthy as their
        // tests, so the project's check runs them through a nested build of the build logic.
        val buildLogicTest = project.tasks.register("buildLogicTest", GradleBuild::class.java) {
            group = "verification"
            description = "Runs the unit tests of the build logic in buildSrc."
            dir = project.file("buildSrc")
            buildName = "build-logic"
            tasks = listOf("test")
        }
        project.tasks.named("check") { dependsOn(buildLogicTest) }
        val verifyProvenance = project.tasks.register("verifyProvenance", VerifyProvenanceTask::class.java) {
            group = "verification"
            description = "Fails when module code is a copy of a forbidden branch or reference project (ADR-0111)."
            repositoryRoot.set(project.layout.projectDirectory)
            forbiddenBranches.set(listOf("limbo", "legacy"))
            rulesFile.set(project.layout.projectDirectory.file("provenance.txt"))
            val configured = project.providers.gradleProperty("kuruma.references").orNull
            val candidates = listOfNotNull(configured?.let { project.file(it) }) +
                listOf("../refs", "../Kuruma_References").map { project.file(it) }
            candidates.firstOrNull { it.isDirectory }?.let { referencesDirectory.set(it) }
            referencesRefs.set(listOf("codex/references-next", "codex/references"))
        }
        project.tasks.named("check") { dependsOn(verifyProvenance) }
        val verifyStyleParity = project.tasks.register("verifyStyleParity", VerifyStyleParityTask::class.java) {
            group = "verification"
            description = "Fails when a GUI or HUD style leaves part of the feature pool out (ADR-0026)."
            modulesDirectory.set(project.layout.projectDirectory.dir("modules"))
            sources.from(project.fileTree("modules") { include("*/src/main/java/**/*.java") })
            catalogFile.set(project.layout.projectDirectory.file(FabricModulePlugin.CATALOG_FILE))
            residualsFile.set(project.layout.projectDirectory.file("style-parity.txt"))
        }
        project.tasks.named("check") { dependsOn(verifyStyleParity) }
        val verifyModNames = project.tasks.register("verifyModNames", VerifyModNamesTask::class.java) {
            group = "verification"
            description = "Fails when the code names another mod or client instead of a style number (ADR-0085)."
            repositoryRoot.set(project.layout.projectDirectory)
            files.from(project.fileTree("modules") { include("*/src/**", "*/build.gradle.kts") })
            files.from(project.files(FabricModulePlugin.CATALOG_FILE, "style-parity.txt"))
            rulesFile.set(project.layout.projectDirectory.file("mod-names.txt"))
        }
        project.tasks.named("check") { dependsOn(verifyModNames) }

        registerBundle(project, "bundle", classifier = null, modules = selected.filterNot { it.kind.debugOnly })
        if (selected.any { it.kind.debugOnly }) {
            registerBundle(project, "debugBundle", classifier = "debug", modules = selected)
        }
    }

    private fun registerBundle(project: Project, name: String, classifier: String?, modules: List<ModuleSpec>) {
        val version = project.version.toString()
        val nestedModules = project.configurations.create("${name}Modules") {
            isCanBeConsumed = false
            isCanBeResolved = true
            isTransitive = false
            attributes {
                attribute(Usage.USAGE_ATTRIBUTE, project.objects.named(Usage::class.java, Usage.JAVA_RUNTIME))
                attribute(Category.CATEGORY_ATTRIBUTE, project.objects.named(Category::class.java, Category.LIBRARY))
                attribute(Bundling.BUNDLING_ATTRIBUTE, project.objects.named(Bundling::class.java, Bundling.EXTERNAL))
                attribute(
                    LibraryElements.LIBRARY_ELEMENTS_ATTRIBUTE,
                    project.objects.named(LibraryElements::class.java, LibraryElements.JAR),
                )
            }
        }
        modules.forEach { project.dependencies.add(nestedModules.name, project.dependencies.project(mapOf("path" to it.projectPath))) }

        val metadata = project.tasks.register("${name}Metadata", GenerateBundleMetadataTask::class.java) {
            modVersion.set(version)
            minecraftVersion.set(project.providers.gradleProperty("minecraft_version"))
            loaderVersion.set(project.providers.gradleProperty("loader_version"))
            nestedJars.set(modules.associate { it.modId to it.jarFileName(version) })
            outputFile.set(project.layout.buildDirectory.file("generated/$name/${FabricModulePlugin.METADATA_FILE}"))
        }

        val jar = project.tasks.register("${name}Jar", Jar::class.java) {
            group = "build"
            description = "Assembles the $name jar with ${modules.size} nested modules."
            archiveBaseName.set(ROOT_MOD_ID)
            archiveVersion.set(version)
            if (classifier != null) archiveClassifier.set(classifier)
            destinationDirectory.set(project.layout.buildDirectory.dir("libs"))
            from(metadata)
            into(NESTED_JAR_DIRECTORY) { from(nestedModules) }
        }

        val verify = project.tasks.register("verify${name.replaceFirstChar { it.uppercase() }}", VerifyBundleTask::class.java) {
            group = "verification"
            description = "Verifies the structure of the $name jar."
            bundle.set(jar.flatMap { it.archiveFile })
            expectedModuleIds.set(modules.map { it.modId })
            allowedExternalIds.set(ALLOWED_EXTERNAL_IDS)
        }

        project.tasks.named("assemble") { dependsOn(jar) }
        project.tasks.named("check") { dependsOn(verify) }
    }

    companion object {
        const val ROOT_MOD_ID = "kuruma"
        const val NESTED_JAR_DIRECTORY = "META-INF/jars"
        /** Mod ids outside the bundle that a nested module may depend on. Extending it needs an ADR. */
        val ALLOWED_EXTERNAL_IDS = listOf("fabricloader", "minecraft", "java")
    }
}
