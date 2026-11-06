plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Hooks")
    description.set("Narrow Minecraft hooks that connect the client runtime to Kuruma features.")
}

dependencies {
    implementation(project(mapOf("path" to ":modules:core", "configuration" to "namedElements")))
    implementation(project(mapOf("path" to ":modules:api", "configuration" to "namedElements")))
}
