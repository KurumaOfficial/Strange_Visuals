pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/") {
            name = "Fabric"
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

rootProject.name = "kuruma"

include(":modules:api")
include(":modules:core")
include(":modules:hooks")
include(":modules:render")
include(":modules:devtools")
include(":modules:features-client")
include(":modules:themes-gui")
