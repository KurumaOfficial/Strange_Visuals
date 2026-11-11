plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Features Client")
    description.set("Client features: language, themes, style switcher, keybinds and fake player.")
}

dependencies {
    implementation(project(mapOf("path" to ":modules:api", "configuration" to "namedElements")))
    implementation(project(mapOf("path" to ":modules:render", "configuration" to "namedElements")))
    "modImplementation"("net.fabricmc.fabric-api:fabric-api:${property("fabric_api_version")}")
}
