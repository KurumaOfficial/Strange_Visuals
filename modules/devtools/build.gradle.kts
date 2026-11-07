plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma DevTools")
    description.set("Development-only diagnostics and render smoke overlays for Kuruma.")
}

dependencies {
    implementation(project(mapOf("path" to ":modules:api", "configuration" to "namedElements")))
    implementation(project(mapOf("path" to ":modules:core", "configuration" to "namedElements")))
    implementation(project(mapOf("path" to ":modules:features-client", "configuration" to "namedElements")))
    implementation(project(mapOf("path" to ":modules:features-hud", "configuration" to "namedElements")))
    implementation(project(mapOf("path" to ":modules:hooks", "configuration" to "namedElements")))
    implementation(project(mapOf("path" to ":modules:render", "configuration" to "namedElements")))
    implementation(project(mapOf("path" to ":modules:themes-gui", "configuration" to "namedElements")))
    "modImplementation"("net.fabricmc.fabric-api:fabric-api:${property("fabric_api_version")}")
}
