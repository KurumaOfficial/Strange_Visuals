package dev.kuruma.gradle

import net.fabricmc.loom.api.LoomGradleExtensionAPI
import net.fabricmc.loom.api.ModSettings
import org.gradle.api.Action
import org.gradle.api.NamedDomainObjectContainer
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.file.FileCopyDetails
import org.gradle.api.plugins.BasePluginExtension
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.tasks.SourceSetContainer
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.api.tasks.testing.Test
import org.gradle.jvm.toolchain.JavaLanguageVersion
import org.gradle.language.jvm.tasks.ProcessResources

/**
 * Shared build contract for every Kuruma Fabric module.
 *
 * <p>Each module is a standalone Fabric mod with its own {@code fabric.mod.json}, mixin configs
 * and resources. The plugin only centralises toolchain, mappings, metadata expansion and test
 * setup; it never adds gameplay code or cross-module dependencies.</p>
 */
class KurumaFabricModulePlugin : Plugin<Project> {
    override fun apply(project: Project) {
        project.pluginManager.apply("net.fabricmc.fabric-loom-remap")
        project.pluginManager.apply("java-library")

        val module = project.extensions.create("kurumaModule", KurumaModuleExtension::class.java)
        module.id.convention("kuruma_" + project.name.replace('-', '_'))
        module.displayName.convention("Kuruma " + project.name.replaceFirstChar { it.uppercase() })
        module.description.convention("Kuruma module ${project.name}")

        project.group = project.rootProject.group
        project.version = project.rootProject.version
        val moduleVersion = project.version.toString()

        project.extensions.configure(JavaPluginExtension::class.java, Action {
            toolchain.languageVersion.set(JavaLanguageVersion.of(21))
            withSourcesJar()
        })
        project.extensions.configure(BasePluginExtension::class.java, Action {
            archivesName.set("kuruma-${project.name}")
        })

        val loom = project.extensions.getByType(LoomGradleExtensionAPI::class.java)
        val sourceSets = project.extensions.getByType(SourceSetContainer::class.java)
        loom.mods(Action<NamedDomainObjectContainer<ModSettings>> {
            create(module.id.get(), Action {
                sourceSet(sourceSets.getByName("main"))
            })
        })

        project.repositories.mavenCentral()
        project.repositories.maven(Action {
            name = "Fabric"
            url = project.uri("https://maven.fabricmc.net/")
        })

        val minecraftVersion = project.property("minecraft_version").toString()
        val loaderVersion = project.property("loader_version").toString()

        project.dependencies.add("minecraft", "com.mojang:minecraft:$minecraftVersion")
        project.dependencies.add("mappings", loom.officialMojangMappings())
        project.dependencies.add("modImplementation", "net.fabricmc:fabric-loader:$loaderVersion")
        project.dependencies.add("testImplementation", "org.junit.jupiter:junit-jupiter:5.11.4")
        project.dependencies.add("testRuntimeOnly", "org.junit.platform:junit-platform-launcher:1.11.4")

        project.tasks.withType(JavaCompile::class.java).configureEach(Action {
            options.encoding = "UTF-8"
            options.release.set(21)
            // classfile lint is disabled: Minecraft/Gson ship annotations that are not on the
            // compile classpath, and those warnings are not actionable for Kuruma sources.
            options.compilerArgs.addAll(listOf("-Xlint:all", "-Xlint:-classfile"))
        })
        project.tasks.withType(Test::class.java).configureEach(Action {
            useJUnitPlatform()
        })

        project.tasks.named("processResources", ProcessResources::class.java).configure(Action {
            inputs.property("version", moduleVersion)
            inputs.property("moduleId", module.id)
            inputs.property("moduleName", module.displayName)
            inputs.property("moduleDescription", module.description)
            filesMatching("fabric.mod.json", Action<FileCopyDetails> {
                expand(
                    mapOf(
                        "version" to moduleVersion,
                        "module_id" to module.id.get(),
                        "module_name" to module.displayName.get(),
                        "module_description" to module.description.get(),
                        "minecraft_version" to minecraftVersion,
                        "loader_version" to loaderVersion
                    )
                )
            })
        })
    }
}
