import dev.kuruma.gradle.KurumaModuleExtension
import dev.kuruma.gradle.VerifyBundleTask
import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import org.gradle.api.GradleException
import org.gradle.api.plugins.BasePluginExtension
import org.gradle.api.tasks.bundling.Jar

plugins {
    base
}

group = property("maven_group") as String
version = property("mod_version") as String
val projectVersion = version.toString()

val minecraftVersion = property("minecraft_version") as String
val loaderVersion = property("loader_version") as String

val modulesFile = layout.projectDirectory.file("modules.json").asFile
val modulesConfig = JsonSlurper().parse(modulesFile) as Map<*, *>
val moduleEntries = (modulesConfig["modules"] as? List<*>)
    ?.map { it as Map<*, *> }
    ?: throw GradleException("modules.json must contain a 'modules' array")

val allModulePaths = moduleEntries.map {
    it["project"]?.toString() ?: throw GradleException("modules.json entry has no project")
}
val requiredModulePaths = moduleEntries
    .filter { it["required"] == true }
    .map { it["project"].toString() }
val defaultModulePaths = moduleEntries
    .filter { it["default"] != false }
    .map { it["project"].toString() }

val missingRequiredDefaults = requiredModulePaths.filter { it !in defaultModulePaths }
if (missingRequiredDefaults.isNotEmpty()) {
    throw GradleException("Required modules must be included by default: $missingRequiredDefaults")
}

val requestedModules = providers.gradleProperty("modules").orNull
val modulePaths = if (requestedModules.isNullOrBlank()) {
    defaultModulePaths
} else {
    requestedModules.split(',').map { it.trim() }.filter { it.isNotEmpty() }
}

val unknownModules = modulePaths.filter { it !in allModulePaths }
if (unknownModules.isNotEmpty()) {
    throw GradleException("Unknown modules in -Pmodules: $unknownModules")
}
val missingRequired = requiredModulePaths.filter { it !in modulePaths }
if (missingRequired.isNotEmpty()) {
    throw GradleException("Required modules cannot be excluded: $missingRequired")
}
for (modulePath in modulePaths) {
    if (findProject(modulePath) == null) {
        throw GradleException("Module $modulePath is not included in settings.gradle.kts")
    }
}

// Loom registers remapJar during subproject evaluation. Capture module metadata in afterEvaluate
// so task actions never touch Project at execution time (Gradle 10 compatibility).
val moduleInfos = linkedMapOf<String, Pair<String, String>>()
val moduleJars = files()

modulePaths.forEach { modulePath ->
    val moduleProject = project(modulePath)
    moduleProject.afterEvaluate {
        val moduleExtension = moduleProject.extensions.getByType(KurumaModuleExtension::class.java)
        val archiveName = moduleProject.extensions
            .getByType(BasePluginExtension::class.java)
            .archivesName
            .get()
        val jarName = "$archiveName-${moduleProject.version}.jar"
        moduleInfos[modulePath] = moduleExtension.id.get() to jarName
        moduleJars.from(moduleProject.layout.buildDirectory.file("libs/$jarName"))
    }
}

val generateBundleMetadata = tasks.register("generateBundleMetadata") {
    group = "build"
    description = "Generates the root fabric.mod.json for the Kuruma bundle."
    val outputDir = layout.buildDirectory.dir("generated/bundle")
    outputs.dir(outputDir)
    inputs.property("modulePaths", modulePaths)
    inputs.property("moduleInfos", providers.provider { moduleInfos.toMap() })
    inputs.property("version", projectVersion)

    doLast {
        val moduleIds = modulePaths.map { path ->
            moduleInfos[path]?.first ?: throw GradleException("Missing metadata for module $path")
        }
        val jarNames = modulePaths.map { path ->
            moduleInfos[path]?.second ?: throw GradleException("Missing archive name for module $path")
        }
        val depends = linkedMapOf<String, Any>(
            "fabricloader" to ">=$loaderVersion",
            "minecraft" to "~$minecraftVersion",
            "java" to ">=21"
        )
        moduleIds.forEach { id -> depends[id] = ">=$projectVersion" }

        val metadata = linkedMapOf<String, Any>(
            "schemaVersion" to 1,
            "id" to "kuruma",
            "version" to projectVersion,
            "name" to "Kuruma",
            "description" to "Kuruma modular client for Minecraft $minecraftVersion.",
            "environment" to "client",
            "license" to "All-Rights-Reserved",
            "depends" to depends,
            "jars" to jarNames.map { jarName -> linkedMapOf("file" to "META-INF/jars/$jarName") }
        )
        val metadataFile = outputDir.get().file("fabric.mod.json").asFile
        metadataFile.parentFile.mkdirs()
        metadataFile.writeText(JsonOutput.prettyPrint(JsonOutput.toJson(metadata)) + "\n")
    }
}

val bundleJar = tasks.register<Jar>("bundleJar") {
    group = "build"
    description = "Builds the single Kuruma release JAR with nested module JARs."
    archiveBaseName.set("kuruma")
    archiveVersion.set(projectVersion)
    destinationDirectory.set(layout.buildDirectory.dir("libs"))
    duplicatesStrategy = DuplicatesStrategy.FAIL

    dependsOn(modulePaths.map { "$it:remapJar" })
    from(moduleJars) {
        into("META-INF/jars")
    }
    from(generateBundleMetadata)
}

val verifyBundle = tasks.register<VerifyBundleTask>("verifyBundle") {
    group = "verification"
    description = "Validates the Kuruma bundle structure and metadata."
    dependsOn(bundleJar)
    bundleFile.set(bundleJar.flatMap { it.archiveFile })
}

tasks.named("assemble") {
    dependsOn(bundleJar)
}
tasks.named("check") {
    dependsOn(verifyBundle)
}
