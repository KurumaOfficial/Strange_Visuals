plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Hooks")
    description.set("Vanilla hooks that forward the client tick and raw input to the runtime.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
}
