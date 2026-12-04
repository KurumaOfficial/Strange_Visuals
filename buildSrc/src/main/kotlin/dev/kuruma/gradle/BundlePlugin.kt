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
import java.util.concurrent.Callable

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
        val styles = project.kurumaStyleSelection()
        val selected = try {
            catalog.select(project.providers.gradleProperty("modules").orNull).filter { styles.keeps(it) }
        } catch (e: IllegalArgumentException) {
            throw GradleException(e.message ?: "invalid -Pmodules selection", e)
        }
        if (styles.restricted) {
            project.logger.lifecycle("Kuruma bundle offers: {}; modules: {}", styles, selected.joinToString { it.name })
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
        val verifyStyleCatalog = project.tasks.register("verifyStyleCatalog", VerifyStyleCatalogTask::class.java) {
            group = "verification"
            description = "Fails when the styles modules.json lists for a module are not the ones its code registers (ADR-0367)."
            modulesDirectory.set(project.layout.projectDirectory.dir("modules"))
            sources.from(project.fileTree("modules") { include("*/src/main/java/**/*.java") })
            catalogFile.set(project.layout.projectDirectory.file(FabricModulePlugin.CATALOG_FILE))
        }
        project.tasks.named("check") { dependsOn(verifyStyleCatalog) }
        val verifyModNames = project.tasks.register("verifyModNames", VerifyModNamesTask::class.java) {
            group = "verification"
            description = "Fails when the code names another mod or client instead of a style number (ADR-0085)."
            repositoryRoot.set(project.layout.projectDirectory)
            files.from(project.fileTree("modules") { include("*/src/**", "*/build.gradle.kts") })
            files.from(project.files(FabricModulePlugin.CATALOG_FILE, "style-parity.txt", "gradle.properties", "build.gradle.kts"))
            rulesFile.set(project.layout.projectDirectory.file("mod-names.txt"))
        }
        project.tasks.named("check") { dependsOn(verifyModNames) }

        registerBundle(project, catalog, "bundle", classifier = null, modules = selected.filterNot { it.kind.debugOnly }, styles = styles)
        if (selected.any { it.kind.debugOnly }) {
            registerBundle(project, catalog, "debugBundle", classifier = "debug", modules = selected, styles = styles)
        }
        registerStyleSample(project, catalog)
    }

    /**
     * A second, small bundle built on every check from the same module jars: only style 6 (ADR-0367).
     * Only the core differs, by its `build_styles.json`. It proves the machinery on a real jar without a
     * second compilation: the dropped modules are not in it, none of their packages or resources are, and the
     * root metadata and the core agree on the selection.
     */
    private fun registerStyleSample(project: Project, catalog: ModuleCatalog) {
        val sample = StyleSelection.fromProperties(SAMPLE_STYLE, SAMPLE_STYLE, null, null, catalog)
        val modules = catalog.modules.filter { sample.keeps(it) && !it.kind.debugOnly }
        val core = catalog.modules.first { it.kind == ModuleKind.CORE }
        val version = project.version.toString()
        val directory = project.layout.buildDirectory.dir("generated/styleSample")

        val coreSource = project.configurations.create("styleSampleCore") {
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
        project.dependencies.add(coreSource.name, project.dependencies.project(mapOf("path" to core.projectPath)))

        val resource = project.tasks.register("styleSampleResource") {
            val target = directory.map { it.file("resource/" + StyleSelection.RESOURCE) }
            inputs.property("json", sample.json())
            outputs.file(target)
            doLast {
                val file = target.get().asFile
                file.parentFile.mkdirs()
                file.writeText(sample.json(), Charsets.UTF_8)
            }
        }
        val coreJar = project.tasks.register("styleSampleCoreJar", Jar::class.java) {
            description = "The core jar with the build_styles.json of the style sample."
            archiveFileName.set(core.jarFileName(version))
            destinationDirectory.set(directory.map { it.dir("core") })
            duplicatesStrategy = org.gradle.api.file.DuplicatesStrategy.EXCLUDE
            dependsOn(coreSource, resource)
            from(Callable { project.zipTree(coreSource.singleFile) }) {
                exclude(StyleSelection.RESOURCE, "META-INF/MANIFEST.MF")
            }
            from(resource.map { directory.get().dir("resource") })
        }
        registerBundle(
            project, catalog, "styleSample", classifier = "style-sample", modules = modules, styles = sample,
            coreJar = coreJar, outputDirectory = directory.map { it.dir("bundle") }, attachToAssemble = false,
        )
    }

    private fun registerBundle(
        project: Project,
        catalog: ModuleCatalog,
        name: String,
        classifier: String?,
        modules: List<ModuleSpec>,
        styles: StyleSelection,
        coreJar: org.gradle.api.tasks.TaskProvider<Jar>? = null,
        outputDirectory: org.gradle.api.provider.Provider<org.gradle.api.file.Directory>? = null,
        attachToAssemble: Boolean = true,
    ) {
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
        modules.filter { coreJar == null || it.kind != ModuleKind.CORE }
            .forEach { project.dependencies.add(nestedModules.name, project.dependencies.project(mapOf("path" to it.projectPath))) }
        val dropped = catalog.modules.filter { it !in modules }

        val metadata = project.tasks.register("${name}Metadata", GenerateBundleMetadataTask::class.java) {
            modVersion.set(version)
            productName.set(ProductName.name(project))
            minecraftVersion.set(project.providers.gradleProperty("minecraft_version"))
            loaderVersion.set(project.providers.gradleProperty("loader_version"))
            stylesHash.set(styles.hash())
            nestedJars.set(modules.associate { it.modId to it.jarFileName(version) })
            outputFile.set(project.layout.buildDirectory.file("generated/$name/${FabricModulePlugin.METADATA_FILE}"))
        }

        val jar = project.tasks.register("${name}Jar", Jar::class.java) {
            group = "build"
            description = "Assembles the $name jar with ${modules.size} nested modules."
            archiveBaseName.set(ProductName.jarBase(project))
            archiveVersion.set(version)
            if (classifier != null) archiveClassifier.set(classifier)
            destinationDirectory.set(outputDirectory ?: project.layout.buildDirectory.dir("libs"))
            from(metadata)
            into(NESTED_JAR_DIRECTORY) {
                from(nestedModules)
                if (coreJar != null) from(coreJar)
            }
        }

        val verify = project.tasks.register("verify${name.replaceFirstChar { it.uppercase() }}", VerifyBundleTask::class.java) {
            group = "verification"
            description = "Verifies the structure of the $name jar."
            bundle.set(jar.flatMap { it.archiveFile })
            expectedModuleIds.set(modules.map { it.modId })
            allowedExternalIds.set(ALLOWED_EXTERNAL_IDS)
            stylesJson.set(styles.json())
            absentPackages.set(dropped.map { it.packageRoot.replace('.', '/') + "/" })
            absentResourceRoots.from(dropped.map { project.file("modules/${it.name}/src/main/resources") })
        }

        if (!attachToAssemble) {
            project.tasks.named("check") { dependsOn(verify) }
            return
        }
        project.tasks.named("assemble") { dependsOn(jar) }
        project.tasks.named("check") { dependsOn(verify) }
    }

    companion object {
        const val ROOT_MOD_ID = "kuruma"
        const val NESTED_JAR_DIRECTORY = "META-INF/jars"
        /** The style the sample bundle of every check is limited to. */
        const val SAMPLE_STYLE = "style6"
        /** Mod ids outside the bundle that a nested module may depend on. Extending it needs an ADR. */
        val ALLOWED_EXTERNAL_IDS = listOf("fabricloader", "minecraft", "java")
    }
}
