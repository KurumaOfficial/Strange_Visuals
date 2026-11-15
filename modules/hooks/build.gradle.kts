plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Hooks")
    description.set("Vanilla hooks that forward the client tick, raw input, the HUD and the GUI frame.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}
