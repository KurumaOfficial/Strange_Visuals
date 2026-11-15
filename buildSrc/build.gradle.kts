plugins {
    `kotlin-dsl`
}

repositories {
    maven("https://maven.fabricmc.net/") { name = "Fabric" }
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    // Loom is pinned here and nowhere else (ADR-0001). 1.19.x needs a Java 25 build JVM.
    implementation("net.fabricmc:fabric-loom:1.15.5")
    // Same Gson line Loom 1.15.5 resolves, declared because build logic uses it directly.
    implementation("com.google.code.gson:gson:2.10.1")

    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.11.4")
}

gradlePlugin {
    plugins {
        register("kurumaFabricModule") {
            id = "kuruma.fabric-module"
            implementationClass = "dev.kuruma.gradle.FabricModulePlugin"
        }
        register("kurumaBundle") {
            id = "kuruma.bundle"
            implementationClass = "dev.kuruma.gradle.BundlePlugin"
        }
        register("kurumaDevRun") {
            id = "kuruma.devrun"
            implementationClass = "dev.kuruma.gradle.DevRunPlugin"
        }
    }
}

tasks.test {
    useJUnitPlatform()
}
