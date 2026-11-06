plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Core")
    description.set("Feature lifecycle, registration and client runtime for Kuruma.")
}

dependencies {
    implementation(project(mapOf("path" to ":modules:api", "configuration" to "namedElements")))
    implementation(project(mapOf("path" to ":modules:render", "configuration" to "namedElements")))
}
