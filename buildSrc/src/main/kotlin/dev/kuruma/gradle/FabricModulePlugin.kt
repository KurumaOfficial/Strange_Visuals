package dev.kuruma.gradle

import net.fabricmc.loom.api.LoomGradleExtensionAPI
import org.gradle.api.GradleException
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.ProjectDependency
import org.gradle.api.plugins.BasePluginExtension
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.provider.Property
import org.gradle.api.tasks.SourceSetContainer
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.api.tasks.testing.Test
import org.gradle.jvm.toolchain.JavaLanguageVersion
import org.gradle.language.jvm.tasks.ProcessResources

/** Human readable metadata a module contributes to its `fabric.mod.json`. */
interface KurumaModuleExtension {
    val displayName: Property<String>
    val description: Property<String>
}

/**
 * Convention plugin `kuruma.fabric-module`: every module is a standalone Fabric mod built the same
 * way. Cross-module dependencies are never added here; each module declares its own.
 */
class FabricModulePlugin : Plugin<Project> {

    override fun apply(project: Project) {
        val catalog = ModuleCatalog.load(project.rootProject.file(CATALOG_FILE))
        val module = catalog.byProjectPath(project.path)
            ?: throw GradleException("${project.path} applies kuruma.fabric-module but is not declared in $CATALOG_FILE")

        project.pluginManager.apply("java-library")
        project.pluginManager.apply("net.fabricmc.fabric-loom-remap")
        val extension = project.extensions.create("kurumaModule", KurumaModuleExtension::class.java)

        val minecraftVersion = project.requiredProperty("minecraft_version")
        val loaderVersion = project.requiredProperty("loader_version")
        project.group = project.requiredProperty("maven_group")
        project.version = project.requiredProperty("mod_version")

        project.extensions.getByType(BasePluginExtension::class.java).archivesName.set(module.archiveBaseName)
        project.extensions.getByType(JavaPluginExtension::class.java).toolchain.languageVersion
            .set(JavaLanguageVersion.of(JAVA_VERSION))

        val loom = project.extensions.getByType(LoomGradleExtensionAPI::class.java)
        project.dependencies.apply {
            add("minecraft", "com.mojang:minecraft:$minecraftVersion")
            add("mappings", loom.officialMojangMappings())
            add("modImplementation", "net.fabricmc:fabric-loader:$loaderVersion")
            add("testImplementation", "org.junit.jupiter:junit-jupiter:$JUNIT_JUPITER_VERSION")
            add("testRuntimeOnly", "org.junit.platform:junit-platform-launcher:$JUNIT_LAUNCHER_VERSION")
        }

        project.tasks.withType(JavaCompile::class.java).configureEach {
            options.encoding = "UTF-8"
            options.release.set(JAVA_VERSION)
            options.compilerArgs.addAll(listOf("-Xlint:all", "-Xlint:-classfile", "-Werror"))
        }
        project.tasks.withType(Test::class.java).configureEach { useJUnitPlatform() }

        val processResources = project.tasks.named("processResources", ProcessResources::class.java) {
            val tokens = mapOf(
                "version" to project.version.toString(),
                "module_id" to module.modId,
                "minecraft_version" to minecraftVersion,
                "loader_version" to loaderVersion,
            )
            inputs.properties(tokens)
            val productName = ProductName.name(project)
            inputs.property("module_name", extension.displayName)
            inputs.property(ProductName.NAME_PROPERTY, productName)
            inputs.property("module_description", extension.description)
            filteringCharset = "UTF-8"
            filesMatching(METADATA_FILE) {
                expand(
                    tokens + mapOf(
                        "module_name" to ProductName.moduleDisplayName(productName.get(), extension.displayName.get()),
                        "module_description" to extension.description.get(),
                        "product_name" to productName.get(),
                    )
                )
            }
        }

        val verifyModule = project.tasks.register("verifyModule", VerifyModuleTask::class.java) {
            group = "verification"
            description = "Checks the dependency law, metadata agreement and forbidden source patterns."
            catalogFile.set(project.rootProject.file(CATALOG_FILE))
            moduleName.set(module.name)
            sources.from(project.extensions.getByType(SourceSetContainer::class.java).getByName("main").allJava)
            sourceRoot.set(project.layout.projectDirectory)
            metadataFile.fileProvider(processResources.map { it.destinationDir.resolve(METADATA_FILE) })
            compileDependencies.set(project.provider { project.declaredModuleDependencies(catalog, COMPILE_CONFIGURATIONS) })
            runtimeDependencies.set(project.provider { project.declaredModuleDependencies(catalog, RUNTIME_CONFIGURATIONS) })
        }
        project.tasks.named("check") { dependsOn(verifyModule) }
    }

    private fun Project.requiredProperty(name: String): String =
        providers.gradleProperty(name).orNull ?: throw GradleException("gradle.properties must define '$name'")

    private fun Project.declaredModuleDependencies(catalog: ModuleCatalog, configurationNames: List<String>): Set<String> =
        configurationNames
            .flatMap { name -> configurations.getByName(name).dependencies.withType(ProjectDependency::class.java) }
            .map { dependency ->
                catalog.byProjectPath(dependency.path)?.name
                    ?: throw GradleException("$path depends on ${dependency.path}, which is not in $CATALOG_FILE")
            }
            .toSet()

    companion object {
        const val CATALOG_FILE = "modules.json"
        const val METADATA_FILE = "fabric.mod.json"
        const val JAVA_VERSION = 21
        const val JUNIT_JUPITER_VERSION = "5.11.4"
        const val JUNIT_LAUNCHER_VERSION = "1.11.4"
        private val COMPILE_CONFIGURATIONS = listOf("api", "implementation", "compileOnly")
        private val RUNTIME_CONFIGURATIONS = listOf("runtimeOnly")
    }
}
