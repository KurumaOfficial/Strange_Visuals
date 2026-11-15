package dev.kuruma.gradle

import com.google.gson.GsonBuilder
import com.google.gson.JsonArray
import com.google.gson.JsonObject
import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.provider.ListProperty
import org.gradle.api.provider.MapProperty
import org.gradle.api.provider.Property
import org.gradle.api.provider.SetProperty
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.PathSensitive
import org.gradle.api.tasks.PathSensitivity
import org.gradle.api.tasks.TaskAction

/** Writes the root `fabric.mod.json` of a bundle from the selected module set. */
abstract class GenerateBundleMetadataTask : DefaultTask() {

    @get:Input
    abstract val modVersion: Property<String>

    @get:Input
    abstract val minecraftVersion: Property<String>

    @get:Input
    abstract val loaderVersion: Property<String>

    /** Nested mod id -> jar file name, in bundle order. */
    @get:Input
    abstract val nestedJars: MapProperty<String, String>

    @get:OutputFile
    abstract val outputFile: RegularFileProperty

    @TaskAction
    fun generate() {
        val depends = JsonObject().apply {
            addProperty("fabricloader", ">=${loaderVersion.get()}")
            addProperty("minecraft", minecraftVersion.get())
            addProperty("java", ">=${FabricModulePlugin.JAVA_VERSION}")
            nestedJars.get().keys.forEach { addProperty(it, modVersion.get()) }
        }
        val jars = JsonArray().apply {
            nestedJars.get().values.forEach { fileName ->
                add(JsonObject().apply { addProperty("file", BundlePlugin.NESTED_JAR_DIRECTORY + "/" + fileName) })
            }
        }
        val root = JsonObject().apply {
            addProperty("schemaVersion", 1)
            addProperty("id", BundlePlugin.ROOT_MOD_ID)
            addProperty("version", modVersion.get())
            addProperty("name", "Kuruma Visuals")
            addProperty("description", "Modular visual client. This jar only carries the Kuruma modules.")
            addProperty("environment", BundleVerifier.ROOT_ENVIRONMENT)
            addProperty("license", BundleVerifier.ROOT_LICENSE)
            add("depends", depends)
            add("jars", jars)
        }
        val gson = GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create()
        outputFile.get().asFile.writeText(gson.toJson(root) + "\n", Charsets.UTF_8)
    }
}

/** Runs [BundleVerifier] against a built bundle and fails the build with every problem it finds. */
abstract class VerifyBundleTask : DefaultTask() {

    @get:InputFile
    @get:PathSensitive(PathSensitivity.NONE)
    abstract val bundle: RegularFileProperty

    @get:Input
    abstract val expectedModuleIds: SetProperty<String>

    @get:Input
    abstract val allowedExternalIds: ListProperty<String>

    @TaskAction
    fun verify() {
        val file = bundle.get().asFile
        val problems = BundleVerifier.verify(
            file,
            BundleExpectation(
                rootId = BundlePlugin.ROOT_MOD_ID,
                moduleIds = expectedModuleIds.get(),
                allowedExternalIds = allowedExternalIds.get().toSet(),
            ),
        )
        if (problems.isNotEmpty()) {
            throw GradleException("${file.name} failed verification:\n" + problems.joinToString("\n") { " - $it" })
        }
        logger.lifecycle("{}: {} nested modules verified", file.name, expectedModuleIds.get().size)
    }
}
