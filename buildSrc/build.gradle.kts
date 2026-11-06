plugins {
    `kotlin-dsl`
}

repositories {
    mavenCentral()
    maven("https://maven.fabricmc.net/") {
        name = "Fabric"
    }
    gradlePluginPortal()
}

dependencies {
    implementation(gradleApi())
    implementation(gradleKotlinDsl())
    // Keep in sync with gradle.properties (ADR-0001).
    implementation("net.fabricmc:fabric-loom:1.15.5")
    implementation(localGroovy())
}

gradlePlugin {
    plugins {
        create("kurumaFabricModule") {
            id = "kuruma.fabric-module"
            implementationClass = "dev.kuruma.gradle.KurumaFabricModulePlugin"
        }
    }
}
