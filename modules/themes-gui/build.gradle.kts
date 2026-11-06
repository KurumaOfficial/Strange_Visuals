plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Themes GUI")
    description.set("Default GUI theme and menu shell for Kuruma.")
}

dependencies {
    implementation(project(mapOf("path" to ":modules:api", "configuration" to "namedElements")))
    implementation(project(mapOf("path" to ":modules:render", "configuration" to "namedElements")))
}
