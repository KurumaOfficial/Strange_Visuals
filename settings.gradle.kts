import groovy.json.JsonSlurper

pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/") { name = "Fabric" }
        mavenCentral()
        gradlePluginPortal()
    }
}

rootProject.name = "kuruma"

// modules.json is the single source of truth for the module set. Only the names are read here;
// the schema itself is validated by dev.kuruma.gradle.ModuleCatalog once buildSrc is on the classpath.
val catalog = JsonSlurper().parse(file("modules.json")) as Map<*, *>
(catalog["modules"] as List<*>).forEach { entry ->
    include(":modules:${(entry as Map<*, *>)["name"]}")
}

// Development-only launcher for the whole client: not a module, not in the bundle (B-15).
include(":devrun")
