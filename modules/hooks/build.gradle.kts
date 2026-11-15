plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Hooks")
    description.set("Vanilla hooks that forward the client tick, raw input, HUD and GUI render state.")
}

loom {
    accessWidenerPath.set(file("src/main/resources/kuruma_hooks.accesswidener"))
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}
