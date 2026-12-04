package dev.kuruma.gradle

import com.google.gson.GsonBuilder
import com.google.gson.JsonArray
import com.google.gson.JsonObject
import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.provider.ListProperty
import org.gradle.api.provider.MapProperty
import org.gradle.api.provider.Property
import org.gradle.api.provider.SetProperty
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.InputFiles
import org.gradle.api.tasks.Optional
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.PathSensitive
import org.gradle.api.tasks.PathSensitivity
import org.gradle.api.tasks.TaskAction

/** Writes the root `fabric.mod.json` of a bundle from the selected module set. */
abstract class GenerateBundleMetadataTask : DefaultTask() {

    @get:Input
    abstract val modVersion: Property<String>

    /** The display name of the bundle in the mod list (ADR-0459). */
    @get:Input
    abstract val productName: Property<String>

    @get:Input
    abstract val minecraftVersion: Property<String>

    @get:Input
    abstract val loaderVersion: Property<String>

    /** The hash of the style selection the bundle is built for (ADR-0366). */
    @get:Input
    abstract val stylesHash: Property<String>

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
            addProperty("name", productName.get())
            addProperty("description", "Modular visual client. This jar only carries the ${productName.get()} modules.")
            addProperty("environment", BundleVerifier.ROOT_ENVIRONMENT)
            addProperty("license", BundleVerifier.ROOT_LICENSE)
            add("depends", depends)
            add("jars", jars)
            add("custom", JsonObject().apply {
                add(StyleSelection.METADATA_KEY, JsonObject().apply { addProperty("hash", stylesHash.get()) })
            })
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

    /** The `build_styles.json` text of the selection the bundle was built for. */
    @get:Input
    abstract val stylesJson: Property<String>

    /** Package paths (`dev/kuruma/gui/style3/`) of the style modules the build leaves out. */
    @get:Input
    abstract val absentPackages: SetProperty<String>

    /** The resource folders of the style modules the build leaves out; none of their files may be in the bundle. */
    @get:InputFiles
    @get:Optional
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val absentResourceRoots: ConfigurableFileCollection

    @TaskAction
    fun verify() {
        val file = bundle.get().asFile
        val absentResources = absentResourceRoots.files.filter { it.isDirectory }.flatMap { root ->
            root.walkTopDown().filter { it.isFile }.map { it.relativeTo(root).invariantSeparatorsPath }.toList()
        }.filter { it != FabricModulePlugin.METADATA_FILE && !it.startsWith("META-INF/") }.toSet()
        val problems = BundleVerifier.verify(
            file,
            BundleExpectation(
                rootId = BundlePlugin.ROOT_MOD_ID,
                moduleIds = expectedModuleIds.get(),
                allowedExternalIds = allowedExternalIds.get().toSet(),
                styles = StyleSelection.parseJson(stylesJson.get()).selection,
                absentPackages = absentPackages.get(),
                absentResources = absentResources,
            ),
        )
        if (problems.isNotEmpty()) {
            throw GradleException("${file.name} failed verification:\n" + problems.joinToString("\n") { " - $it" })
        }
        logger.lifecycle(
            "{}: {} nested modules verified, styles: {}", file.name, expectedModuleIds.get().size,
            StyleSelection.parseJson(stylesJson.get()).selection,
        )
    }
}
